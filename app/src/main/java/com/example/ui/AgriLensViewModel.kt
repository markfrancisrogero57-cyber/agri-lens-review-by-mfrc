package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AgriRepository
import com.example.data.local.AgriDatabase
import com.example.data.local.CommunityPostEntity
import com.example.data.local.CommunityReplyEntity
import com.example.data.local.CustomFlashcardEntity
import com.example.data.local.DownloadedPdfEntity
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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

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
    val isExportingPdfSubjectId: String? = null
)

class AgriLensViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AgriDatabase.getInstance(application)
    private val prefsRepo = PreferencesRepository(application)
    val repository = AgriRepository(database.agriDao(), prefsRepo)

    val ttsManager = TtsManager(application)
    val audioFeedback = AudioFeedbackHelper(application)

    private val _exportingPdfId = MutableStateFlow<String?>(null)
    private val _snackMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackMessages: SharedFlow<String> = _snackMessages.asSharedFlow()

    private val _glossaryPresearch = MutableStateFlow("")
    val glossaryPresearch: StateFlow<String> = _glossaryPresearch.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureStarterCommunityPosts()
        }
        viewModelScope.launch {
            repository.preferences.collect { prefs ->
                ttsManager.updateSettings(prefs.speechRate, prefs.speechPitch)
            }
        }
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
        _exportingPdfId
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
            isExportingPdfSubjectId = exportingId
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AgriUiState(subjects = repository.subjects)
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
            emitToast(if (isFav) "Removed from favorites" else "Saved to favorites")
        }
    }

    fun toggleCompletedLesson(lesson: Lesson) {
        playTap()
        viewModelScope.launch {
            val isDone = lesson.id in uiState.value.completedLessonIds
            repository.toggleLessonCompleted(lesson.id, lesson.subjectId, isDone)
            emitToast(if (isDone) "Marked as unread" else "Lesson completed!")
        }
    }

    fun toggleBookmarkQuestion(questionId: String, subjectId: String) {
        playTap()
        viewModelScope.launch {
            val isBm = questionId in uiState.value.bookmarkedQuestionIds
            repository.toggleBookmarkQuestion(questionId, subjectId, isBm)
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
        }
    }

    fun addCustomFlashcard(subjectId: String, front: String, back: String, category: String) {
        if (front.isBlank() || back.isBlank()) return
        playTap()
        viewModelScope.launch {
            repository.addCustomFlashcard(subjectId, front, back, category)
            emitToast("Custom flashcard saved offline")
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
            val result = PdfExporter.exportSubjectPdf(getApplication(), subject, lessons)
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
            PdfExporter.sharePdf(getApplication(), entity.filePath, subject.titleEn)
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
        viewModelScope.launch { repository.setContrastMode(mode) }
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
        viewModelScope.launch { repository.setTextScale(scale) }
    }

    fun setSpeechRate(rate: Float) {
        playTap()
        viewModelScope.launch { repository.setSpeechRate(rate) }
    }

    fun setSpeechPitch(pitch: Float) {
        playTap()
        viewModelScope.launch { repository.setSpeechPitch(pitch) }
    }

    fun setAudioFeedback(enabled: Boolean) {
        viewModelScope.launch {
            repository.setAudioFeedback(enabled)
            if (enabled) audioFeedback.playTap(true)
        }
    }

    fun setAutoProceedSeconds(seconds: Int) {
        playTap()
        viewModelScope.launch { repository.setAutoProceedSeconds(seconds) }
    }

    fun setSimpleMode(enabled: Boolean) {
        playTap()
        viewModelScope.launch {
            repository.setSimpleMode(enabled)
            emitToast(if (enabled) "Simple Mode enabled" else "Standard notes restored")
        }
    }

    fun setAutoReadModule(enabled: Boolean) {
        playTap()
        viewModelScope.launch { repository.setAutoReadModule(enabled) }
    }

    fun setLanguage(language: AppLanguage) {
        playTap()
        viewModelScope.launch {
            repository.setLanguage(language)
            emitToast("Language: ${language.label}")
        }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        playTap()
        viewModelScope.launch {
            repository.setReminder(enabled, hour, minute)
            if (enabled) {
                StudyReminderScheduler.scheduleDaily(getApplication(), hour, minute)
                emitToast(String.format("Daily reminder set for %02d:%02d", hour, minute))
            } else {
                StudyReminderScheduler.cancel(getApplication())
                emitToast("Daily reminder turned off")
            }
        }
    }

    fun setExamDateMillis(millis: Long) {
        playTap()
        viewModelScope.launch {
            repository.setExamDateMillis(millis)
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
            emitToast("App & features renamed successfully!")
        }
    }

    fun resetCustomNames() {
        playTap()
        viewModelScope.launch {
            repository.resetCustomNames()
            emitToast("Reset all names to default!")
        }
    }

    override fun onCleared() {
        ttsManager.shutdown()
        audioFeedback.release()
        super.onCleared()
    }
}
