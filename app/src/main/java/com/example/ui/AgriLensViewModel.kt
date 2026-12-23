package com.example.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AgriRepository
import com.example.data.firebase.CloudSyncStatus
import com.example.data.firebase.FirestoreSyncRepository
import com.example.data.local.AgriDatabase
import com.example.data.local.BookmarkedQuestionEntity
import com.example.data.local.CommunityPostEntity
import com.example.data.local.CommunityReplyEntity
import com.example.data.local.CompletedLessonEntity
import com.example.data.local.CustomFlashcardEntity
import com.example.data.local.DownloadedPdfEntity
import com.example.data.local.FavoriteLessonEntity
import com.example.data.local.PreferencesRepository
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.AppLanguage
import com.example.data.model.BadgeItem
import com.example.data.model.FlashcardItem
import com.example.data.model.Lesson
import com.example.data.model.Subject
import com.example.data.model.SubjectProgressSummary
import com.example.data.model.UserPreferences
import com.example.ui.theme.ThemeContrastMode
import com.example.util.AudioFeedbackHelper
import com.example.util.PdfExporter
import com.example.util.StudyReminderScheduler
import com.example.util.TtsManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class AgriUiState(
    val prefs: UserPreferences = UserPreferences(),
    val subjects: List<Subject> = emptyList(),
    val favoriteLessonIds: Set<String> = emptySet(),
    val completedLessonIds: Set<String> = emptySet(),
    val bookmarkedQuestionIds: Set<String> = emptySet(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val customFlashcards: List<CustomFlashcardEntity> = emptyList(),
    val downloadedPdfs: Map<String, DownloadedPdfEntity> = emptyMap(),
    val communityPosts: List<CommunityPostEntity> = emptyList(),
    val subjectSummaries: List<SubjectProgressSummary> = emptyList(),
    val badges: List<BadgeItem> = emptyList(),
    val isExportingPdfSubjectId: String? = null,
    val cloudSyncStatus: CloudSyncStatus = CloudSyncStatus.Idle,
    val signedInName: String = "",
    val signedInEmail: String = ""
)

class AgriLensViewModel(
    private val appContext: Context,
    private val database: AgriDatabase,
    private val prefsRepo: PreferencesRepository,
    private val firestoreRepo: FirestoreSyncRepository,
    val currentUserId: String,
    val signedInName: String,
    val signedInEmail: String
) : ViewModel() {

    private val dao = database.agriDao()
    val repository = AgriRepository(dao, prefsRepo)

    val ttsManager = TtsManager(appContext)
    val audioFeedback = AudioFeedbackHelper(appContext)

    private val _exportingPdfId = MutableStateFlow<String?>(null)
    private val _cloudSyncStatus = MutableStateFlow<CloudSyncStatus>(CloudSyncStatus.Idle)
    val cloudSyncStatus: StateFlow<CloudSyncStatus> = _cloudSyncStatus.asStateFlow()

    private val _snackMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackMessages: SharedFlow<String> = _snackMessages.asSharedFlow()

    private val _glossaryPresearch = MutableStateFlow("")
    val glossaryPresearch: StateFlow<String> = _glossaryPresearch.asStateFlow()

    private var cloudListenerJobs: List<Job> = emptyList()

    init {
        viewModelScope.launch {
            repository.ensureStarterCommunityPosts()
        }
        viewModelScope.launch {
            repository.preferences.collect { prefs ->
                ttsManager.updateSettings(prefs.speechRate, prefs.speechPitch)
            }
        }
        if (currentUserId.isNotBlank()) {
            startCloudSync()
        }
    }

    private fun startCloudSync() {
        stopCloudSync()
        Firebase.auth.currentUser?.let { user ->
            viewModelScope.launch {
                _cloudSyncStatus.value = CloudSyncStatus.Syncing
                val profileRes = firestoreRepo.ensureUserProfile(user)
                if (profileRes.isSuccess) {
                    _cloudSyncStatus.value = CloudSyncStatus.Synced(nowLabel())
                } else {
                    _cloudSyncStatus.value = CloudSyncStatus.Error(
                        profileRes.exceptionOrNull()?.localizedMessage ?: "Cloud profile sync paused"
                    )
                }
            }
        }

        val favJob = viewModelScope.launch {
            firestoreRepo.observeFavoriteLessons(currentUserId)
                .catch { error -> handleStreamError(error, "favorites") }
                .collect { cloudFavs ->
                    cloudFavs.forEach { item ->
                        if (item.id.isNotBlank()) {
                            dao.addFavoriteLesson(FavoriteLessonEntity(item.id))
                        }
                    }
                    _cloudSyncStatus.value = CloudSyncStatus.Synced(nowLabel())
                }
        }

        val doneJob = viewModelScope.launch {
            firestoreRepo.observeCompletedLessons(currentUserId)
                .catch { error -> handleStreamError(error, "completed lessons") }
                .collect { cloudDone ->
                    cloudDone.forEach { item ->
                        if (item.id.isNotBlank() && item.subjectId.isNotBlank()) {
                            dao.markLessonCompleted(CompletedLessonEntity(item.id, item.subjectId))
                        }
                    }
                }
        }

        val bmJob = viewModelScope.launch {
            firestoreRepo.observeBookmarkedQuestions(currentUserId)
                .catch { error -> handleStreamError(error, "bookmarks") }
                .collect { cloudBms ->
                    cloudBms.forEach { item ->
                        if (item.id.isNotBlank() && item.subjectId.isNotBlank()) {
                            dao.bookmarkQuestion(BookmarkedQuestionEntity(item.id, item.subjectId))
                        }
                    }
                }
        }

        val cardJob = viewModelScope.launch {
            firestoreRepo.observeCustomFlashcards(currentUserId)
                .catch { error -> handleStreamError(error, "flashcards") }
                .collect { cloudCards ->
                    val existingKeys = dao.observeCustomFlashcards().first()
                        .map { Triple(it.subjectId, it.front, it.back) }
                        .toHashSet()
                    cloudCards.forEach { card ->
                        val key = Triple(card.subjectId, card.front, card.back)
                        if (card.front.isNotBlank() && card.back.isNotBlank() && key !in existingKeys) {
                            dao.insertCustomFlashcard(
                                CustomFlashcardEntity(
                                    subjectId = card.subjectId,
                                    front = card.front,
                                    back = card.back,
                                    category = card.category
                                )
                            )
                            existingKeys.add(key)
                        }
                    }
                }
        }

        val settingsJob = viewModelScope.launch {
            firestoreRepo.observeStudySettings(currentUserId)
                .catch { error -> handleStreamError(error, "settings") }
                .collect { cloudSettings ->
                    if (cloudSettings != null) {
                        val mode = ThemeContrastMode.entries.firstOrNull { it.name == cloudSettings.contrastMode }
                            ?: ThemeContrastMode.LIGHT
                        val lang = AppLanguage.entries.firstOrNull { it.code == cloudSettings.languageCode }
                            ?: AppLanguage.ENGLISH
                        prefsRepo.applyCloudSettings(
                            contrastMode = mode,
                            textScaleFactor = cloudSettings.textScaleFactor.toFloat(),
                            speechRate = cloudSettings.speechRate.toFloat(),
                            speechPitch = cloudSettings.speechPitch.toFloat(),
                            audioFeedbackEnabled = cloudSettings.audioFeedbackEnabled,
                            autoProceedSeconds = cloudSettings.autoProceedSeconds.toInt(),
                            simpleModeEnabled = cloudSettings.simpleModeEnabled,
                            autoReadModule = cloudSettings.autoReadModule,
                            language = lang,
                            examDateMillis = cloudSettings.examDateMillis,
                            customAppName = cloudSettings.customAppName,
                            customAppSubtitle = cloudSettings.customAppSubtitle,
                            customAppTagline = cloudSettings.customAppTagline,
                            customMockExamName = cloudSettings.customMockExamName,
                            customCountdownName = cloudSettings.customCountdownName,
                            customModulesName = cloudSettings.customModulesName,
                            customFlashcardsName = cloudSettings.customFlashcardsName,
                            customFormulasName = cloudSettings.customFormulasName,
                            customMnemonicsName = cloudSettings.customMnemonicsName
                        )
                    }
                }
        }

        cloudListenerJobs = listOf(favJob, doneJob, bmJob, cardJob, settingsJob)
    }

    private fun handleStreamError(error: Throwable, label: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val rootError = firestoreError ?: error
        if (Firebase.auth.currentUser?.uid == currentUserId) {
            _cloudSyncStatus.value = CloudSyncStatus.Error(
                rootError.localizedMessage ?: "Failed to sync $label"
            )
        }
    }

    fun stopCloudSync() {
        cloudListenerJobs.forEach { it.cancel() }
        cloudListenerJobs = emptyList()
    }

    fun syncNow() {
        playTap()
        viewModelScope.launch {
            _cloudSyncStatus.value = CloudSyncStatus.Syncing
            val user = Firebase.auth.currentUser
            if (user == null) {
                _cloudSyncStatus.value = CloudSyncStatus.Error("Please sign in with Google first")
                return@launch
            }
            var hadError: String? = null
            firestoreRepo.ensureUserProfile(user).onFailure { hadError = it.localizedMessage }
            val state = uiState.value
            firestoreRepo.saveStudySettings(state.prefs).onFailure { hadError = it.localizedMessage }
            state.favoriteLessonIds.forEach { lessonId ->
                firestoreRepo.setFavoriteLesson(lessonId).onFailure { hadError = it.localizedMessage }
            }
            state.completedLessonIds.forEach { lessonId ->
                val subjId = repository.getLesson(lessonId)?.subjectId ?: "crop_science"
                firestoreRepo.setCompletedLesson(lessonId, subjId).onFailure { hadError = it.localizedMessage }
            }
            state.bookmarkedQuestionIds.forEach { qId ->
                val subjId = repository.allQuestions.firstOrNull { it.id == qId }?.subjectId ?: "crop_science"
                firestoreRepo.setBookmarkedQuestion(qId, subjId).onFailure { hadError = it.localizedMessage }
            }
            if (hadError == null) {
                _cloudSyncStatus.value = CloudSyncStatus.Synced(nowLabel())
                emitToast("All study progress backed up to Firebase!")
            } else {
                _cloudSyncStatus.value = CloudSyncStatus.Error(hadError ?: "Sync encountered an issue")
                emitToast("Sync paused: ${hadError ?: "check connection"}")
            }
        }
    }

    private fun pushSettingsToCloud() {
        viewModelScope.launch {
            val latestPrefs = repository.preferences.first()
            firestoreRepo.saveStudySettings(latestPrefs)
                .onSuccess { _cloudSyncStatus.value = CloudSyncStatus.Synced(nowLabel()) }
                .onFailure { _cloudSyncStatus.value = CloudSyncStatus.Error(it.localizedMessage ?: "Settings sync failed") }
        }
    }

    private fun nowLabel(): String {
        return SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
    }

    val uiState: StateFlow<AgriUiState> = combine(
        repository.preferences,
        repository.favoriteLessonIds,
        repository.completedLessonIds,
        repository.bookmarkedQuestionIds,
        repository.quizAttempts,
        repository.customFlashcards,
        repository.downloadedPdfs,
        repository.communityPosts,
        _exportingPdfId,
        _cloudSyncStatus
    ) { values: Array<Any?> ->
        val prefs = values[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        val favs = values[1] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val done = values[2] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val bookmarkedQ = values[3] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val attempts = values[4] as List<QuizAttemptEntity>
        @Suppress("UNCHECKED_CAST")
        val customCards = values[5] as List<CustomFlashcardEntity>
        @Suppress("UNCHECKED_CAST")
        val pdfList = values[6] as List<DownloadedPdfEntity>
        @Suppress("UNCHECKED_CAST")
        val posts = values[7] as List<CommunityPostEntity>
        val exportingId = values[8] as String?
        val syncStatus = values[9] as CloudSyncStatus

        val pdfMap = pdfList.associateBy { it.subjectId }
        val summaries = repository.buildSubjectSummaries(done, attempts)
        val badges = repository.computeBadges(done, attempts, customCards.size, pdfMap.size, prefs)

        AgriUiState(
            prefs = prefs,
            subjects = repository.subjects,
            favoriteLessonIds = favs,
            completedLessonIds = done,
            bookmarkedQuestionIds = bookmarkedQ,
            quizAttempts = attempts,
            customFlashcards = customCards,
            downloadedPdfs = pdfMap,
            communityPosts = posts,
            subjectSummaries = summaries,
            badges = badges,
            isExportingPdfSubjectId = exportingId,
            cloudSyncStatus = syncStatus,
            signedInName = signedInName,
            signedInEmail = signedInEmail
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AgriUiState(
            subjects = repository.subjects,
            signedInName = signedInName,
            signedInEmail = signedInEmail
        )
    )

    fun setGlossaryPresearch(query: String) {
        _glossaryPresearch.value = query
    }

    fun playTap() {
        audioFeedback.playTap(uiState.value.prefs.audioFeedbackEnabled)
    }

    fun playQuizSound(isCorrect: Boolean) {
        val enabled = uiState.value.prefs.audioFeedbackEnabled
        if (isCorrect) audioFeedback.playSuccess(enabled) else audioFeedback.playError(enabled)
    }

    fun speak(text: String, label: String = "Reading aloud", onDone: (() -> Unit)? = null) {
        ttsManager.speak(text, label, onDone)
    }

    fun speakModule(subject: Subject) {
        val lang = uiState.value.prefs.language
        val simple = uiState.value.prefs.simpleModeEnabled
        val lessons = repository.getLessonsForSubject(subject.id)
        val segments = mutableListOf(subject.title(lang) to subject.description(lang))
        lessons.forEach { lesson ->
            val body = if (simple) lesson.simpleNotes(lang) else lesson.shortNotes(lang)
            segments.add(lesson.title(lang) to body)
        }
        ttsManager.speakSequence(segments)
        emitToast("Reading ${subject.shortTitle} module aloud")
    }

    fun stopSpeaking() = ttsManager.stop()

    fun toggleFavoriteLesson(lessonId: String) {
        playTap()
        viewModelScope.launch {
            val isFav = lessonId in uiState.value.favoriteLessonIds
            repository.toggleFavoriteLesson(lessonId, isFav)
            if (isFav) firestoreRepo.removeFavoriteLesson(lessonId)
            else firestoreRepo.setFavoriteLesson(lessonId)
            emitToast(if (isFav) "Removed from favorites" else "Saved to favorites")
        }
    }

    fun toggleCompletedLesson(lesson: Lesson) {
        playTap()
        viewModelScope.launch {
            val isDone = lesson.id in uiState.value.completedLessonIds
            repository.toggleLessonCompleted(lesson.id, lesson.subjectId, isDone)
            if (isDone) firestoreRepo.removeCompletedLesson(lesson.id)
            else firestoreRepo.setCompletedLesson(lesson.id, lesson.subjectId)
            emitToast(if (isDone) "Marked as unread" else "Lesson completed!")
        }
    }

    fun toggleBookmarkQuestion(questionId: String, subjectId: String) {
        playTap()
        viewModelScope.launch {
            val isBm = questionId in uiState.value.bookmarkedQuestionIds
            repository.toggleBookmarkQuestion(questionId, subjectId, isBm)
            if (isBm) firestoreRepo.removeBookmarkedQuestion(questionId)
            else firestoreRepo.setBookmarkedQuestion(questionId, subjectId)
            emitToast(if (isBm) "Bookmark removed" else "Question bookmarked for review")
        }
    }

    fun recordQuizAttempt(
        subjectId: String,
        score: Int,
        total: Int,
        durationSeconds: Int,
        isTimedMode: Boolean
    ) {
        viewModelScope.launch {
            repository.recordQuizAttempt(subjectId, score, total, durationSeconds, isTimedMode)
            firestoreRepo.addQuizAttempt(subjectId, score, total, durationSeconds, isTimedMode)
        }
    }

    fun addCustomFlashcard(subjectId: String, front: String, back: String, category: String) {
        if (front.isBlank() || back.isBlank()) return
        playTap()
        viewModelScope.launch {
            repository.addCustomFlashcard(subjectId, front, back, category)
            firestoreRepo.addCustomFlashcard(subjectId, front, back, category)
            emitToast("Custom flashcard saved & synced")
        }
    }

    fun deleteCustomFlashcard(id: Long) {
        playTap()
        viewModelScope.launch {
            repository.deleteCustomFlashcard(id)
            emitToast("Flashcard deleted")
        }
    }

    fun allFlashcardsFor(subjectFilter: String?): List<FlashcardItem> {
        val custom = uiState.value.customFlashcards.map {
            FlashcardItem(
                id = "custom_${it.id}",
                subjectId = it.subjectId,
                front = it.front,
                back = it.back,
                category = it.category,
                isCustom = true,
                customDbId = it.id
            )
        }
        val combined = custom + repository.defaultFlashcards
        return if (subjectFilter == null || subjectFilter == "all") {
            combined
        } else {
            combined.filter { it.subjectId == subjectFilter }
        }
    }

    fun exportSubjectPdf(subject: Subject) {
        playTap()
        viewModelScope.launch {
            _exportingPdfId.value = subject.id
            val lessons = repository.getLessonsForSubject(subject.id)
            val result = PdfExporter.exportSubjectPdf(appContext, subject, lessons)
            _exportingPdfId.value = null
            result.onSuccess { info ->
                repository.saveDownloadedPdf(
                    DownloadedPdfEntity(
                        subjectId = subject.id,
                        fileName = info.fileName,
                        filePath = info.filePath,
                        fileSizeBytes = info.fileSizeBytes
                    )
                )
                emitToast("Offline PDF saved: ${info.fileName}")
            }.onFailure { err ->
                emitToast("Could not create PDF: ${err.message ?: "error"}")
            }
        }
    }

    fun shareSubjectPdf(subject: Subject) {
        val entity = uiState.value.downloadedPdfs[subject.id] ?: return
        playTap()
        runCatching {
            PdfExporter.sharePdf(appContext, entity.filePath, subject.titleEn)
        }.onFailure {
            emitToast("No PDF viewer/share app available")
        }
    }

    fun addCommunityPost(authorName: String, subjectId: String, title: String, message: String) {
        if (title.isBlank() || message.isBlank()) return
        playTap()
        viewModelScope.launch {
            repository.addCommunityPost(authorName, subjectId, title, message)
            emitToast("Post saved to offline study board")
        }
    }

    fun likePost(postId: Long) {
        playTap()
        viewModelScope.launch { repository.likeCommunityPost(postId) }
    }

    fun observeReplies(postId: Long): Flow<List<CommunityReplyEntity>> = repository.observeReplies(postId)

    fun addReply(postId: Long, authorName: String, message: String) {
        if (message.isBlank()) return
        playTap()
        viewModelScope.launch { repository.addCommunityReply(postId, authorName, message) }
    }

    // Accessibility & Settings
    fun setContrastMode(mode: ThemeContrastMode) {
        playTap()
        viewModelScope.launch {
            repository.setContrastMode(mode)
            pushSettingsToCloud()
        }
    }

    fun cycleHighContrast() {
        val current = uiState.value.prefs.contrastMode
        val next = when (current) {
            ThemeContrastMode.LIGHT -> ThemeContrastMode.YELLOW_ON_BLACK
            ThemeContrastMode.YELLOW_ON_BLACK -> ThemeContrastMode.WHITE_ON_BLACK
            ThemeContrastMode.WHITE_ON_BLACK -> ThemeContrastMode.DARK
            ThemeContrastMode.DARK -> ThemeContrastMode.LIGHT
        }
        setContrastMode(next)
        emitToast("Contrast: ${next.displayName}")
    }

    fun setTextScale(scale: Float) {
        playTap()
        viewModelScope.launch {
            repository.setTextScale(scale)
            pushSettingsToCloud()
        }
    }

    fun setSpeechRate(rate: Float) {
        playTap()
        viewModelScope.launch {
            repository.setSpeechRate(rate)
            pushSettingsToCloud()
        }
    }

    fun setSpeechPitch(pitch: Float) {
        playTap()
        viewModelScope.launch {
            repository.setSpeechPitch(pitch)
            pushSettingsToCloud()
        }
    }

    fun setAudioFeedback(enabled: Boolean) {
        viewModelScope.launch {
            repository.setAudioFeedback(enabled)
            if (enabled) audioFeedback.playTap(true)
            pushSettingsToCloud()
        }
    }

    fun setAutoProceedSeconds(seconds: Int) {
        playTap()
        viewModelScope.launch {
            repository.setAutoProceedSeconds(seconds)
            pushSettingsToCloud()
        }
    }

    fun setSimpleMode(enabled: Boolean) {
        playTap()
        viewModelScope.launch {
            repository.setSimpleMode(enabled)
            pushSettingsToCloud()
            emitToast(if (enabled) "Simple Mode enabled" else "Standard notes restored")
        }
    }

    fun setAutoReadModule(enabled: Boolean) {
        playTap()
        viewModelScope.launch {
            repository.setAutoReadModule(enabled)
            pushSettingsToCloud()
        }
    }

    fun setLanguage(language: AppLanguage) {
        playTap()
        viewModelScope.launch {
            repository.setLanguage(language)
            pushSettingsToCloud()
            emitToast("Language: ${language.label}")
        }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        playTap()
        viewModelScope.launch {
            repository.setReminder(enabled, hour, minute)
            if (enabled) {
                StudyReminderScheduler.scheduleDaily(appContext, hour, minute)
                emitToast(String.format("Daily reminder set for %02d:%02d", hour, minute))
            } else {
                StudyReminderScheduler.cancel(appContext)
                emitToast("Daily reminder turned off")
            }
        }
    }

    fun setExamDateMillis(millis: Long) {
        playTap()
        viewModelScope.launch {
            repository.setExamDateMillis(millis)
            pushSettingsToCloud()
            emitToast("Board exam countdown updated")
        }
    }

    fun markVoiceCommandUsed() {
        viewModelScope.launch { repository.markVoiceCommandUsed() }
    }

    fun incrementAudioListened() {
        viewModelScope.launch { repository.incrementAudioListened() }
    }

    fun emitToast(msg: String) {
        _snackMessages.tryEmit(msg)
    }

    fun updateCustomNames(
        appName: String,
        appSubtitle: String,
        appTagline: String,
        mockExamName: String,
        countdownName: String,
        modulesName: String,
        flashcardsName: String,
        formulasName: String,
        mnemonicsName: String
    ) {
        playTap()
        viewModelScope.launch {
            repository.updateCustomNames(
                appName, appSubtitle, appTagline, mockExamName, countdownName, modulesName, flashcardsName, formulasName, mnemonicsName
            )
            pushSettingsToCloud()
            emitToast("App & features renamed successfully!")
        }
    }

    fun resetCustomNames() {
        playTap()
        viewModelScope.launch {
            repository.resetCustomNames()
            pushSettingsToCloud()
            emitToast("Reset all names to default!")
        }
    }

    override fun onCleared() {
        stopCloudSync()
        ttsManager.shutdown()
        audioFeedback.release()
        super.onCleared()
    }
}
