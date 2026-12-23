package com.example.data

import com.example.data.local.AgriDao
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
import com.example.data.model.AudioLessonItem
import com.example.data.model.BadgeItem
import com.example.data.model.BahayKuboPlant
import com.example.data.model.BibleVerseItem
import com.example.data.model.BloomFilter
import com.example.data.model.BoardExamPrayer
import com.example.data.model.DifficultyFilter
import com.example.data.model.EssentialNutrientInfo
import com.example.data.model.ExamTipTrick
import com.example.data.model.ExtendedScientificName
import com.example.data.model.FlashcardItem
import com.example.data.model.FormulaItem
import com.example.data.model.GestationSpeciesInfo
import com.example.data.model.GlossaryTerm
import com.example.data.model.Lesson
import com.example.data.model.MeatCutGroup
import com.example.data.model.MnemonicItem
import com.example.data.model.PhilippineMoneyPlant
import com.example.data.model.PlantPathogenSignItem
import com.example.data.model.QaItem
import com.example.data.model.QuizQuestion
import com.example.data.model.RegionalTopProducer
import com.example.data.model.ScientificNameEntry
import com.example.data.model.StudyTip
import com.example.data.model.Subject
import com.example.data.model.SubjectFullEssay
import com.example.data.model.SubjectProgressSummary
import com.example.data.model.TosAreaSummary
import com.example.data.model.TriviaItem
import com.example.data.model.UserPreferences
import com.example.data.model.VisualFlashcardItem
import com.example.data.model.WeedEntry
import com.example.data.seed.BahayKuboAndVisualsData
import com.example.data.seed.CurriculumData
import com.example.data.seed.ExamTipsData
import com.example.data.seed.GlossaryAndCommunityData
import com.example.data.seed.MfrcAndRegionalData
import com.example.data.seed.PlantDiagnosticsAndNutrientsData
import com.example.data.seed.PrayersAndVersesData
import com.example.data.seed.QuestionDifficultyClassifier
import com.example.data.seed.QuizAndFlashcardsData
import com.example.data.seed.StudyToolsData
import com.example.data.seed.SubjectSpecialtiesData
import com.example.data.seed.WeedsData
import com.example.data.seed.essays.MasterEssaysData
import com.example.ui.theme.ThemeContrastMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AgriRepository(
    private val dao: AgriDao,
    private val prefsRepo: PreferencesRepository
) {
    // Seeded Curriculum & Resources
    val subjects: List<Subject> = CurriculumData.subjects
    val allLessons: List<Lesson> = CurriculumData.allLessons
    val allQuestions: List<QuizQuestion> = QuizAndFlashcardsData.quizQuestions
    val defaultFlashcards: List<FlashcardItem> = QuizAndFlashcardsData.defaultFlashcards
    val glossaryTerms: List<GlossaryTerm> = GlossaryAndCommunityData.glossaryTerms
    val scientificNames: List<ScientificNameEntry> = GlossaryAndCommunityData.scientificNames
    val audioLessons: List<AudioLessonItem> = GlossaryAndCommunityData.audioLessons
    val qaItems: List<QaItem> = GlossaryAndCommunityData.qaItems
    val studyTips: List<StudyTip> = GlossaryAndCommunityData.studyTips
    val formulas: List<FormulaItem> = StudyToolsData.formulas
    val mnemonics: List<MnemonicItem> = StudyToolsData.mnemonics
    val triviaItems: List<TriviaItem> = StudyToolsData.triviaItems.map(QuestionDifficultyClassifier::classifyTrivia)
    val tosAreas: List<TosAreaSummary> = StudyToolsData.tosAreas
    val philippineMoneyPlants: List<PhilippineMoneyPlant> = SubjectSpecialtiesData.philippineMoneyPlants
    val gestationSpecies: List<GestationSpeciesInfo> = SubjectSpecialtiesData.gestationSpecies
    val meatCutGroups: List<MeatCutGroup> = SubjectSpecialtiesData.meatCutGroups
    val prayers: List<BoardExamPrayer> = PrayersAndVersesData.prayers
    val bibleVerses: List<BibleVerseItem> = PrayersAndVersesData.bibleVerses
    val examTipsAndTricks: List<ExamTipTrick> = ExamTipsData.tipsAndTricks
    val examDayChecklist: List<String> = ExamTipsData.examDayChecklist
    val bahayKuboPlants: List<BahayKuboPlant> = BahayKuboAndVisualsData.bahayKuboPlants
    val visualFlashcards: List<VisualFlashcardItem> = BahayKuboAndVisualsData.visualFlashcards
    val allSubjectEssays: List<SubjectFullEssay> = MasterEssaysData.allEssays
    val subjectEssaysById: Map<String, SubjectFullEssay> = MasterEssaysData.bySubjectId
    val extendedScientificNames: List<ExtendedScientificName> = MfrcAndRegionalData.extendedScientificNames
    val topProducers: List<RegionalTopProducer> = MfrcAndRegionalData.topProducers
    val weeds: List<WeedEntry> = WeedsData.weeds
    val pathogenSigns: List<PlantPathogenSignItem> = PlantDiagnosticsAndNutrientsData.pathogenSigns
    val essentialNutrients: List<EssentialNutrientInfo> = PlantDiagnosticsAndNutrientsData.essentialNutrients

    fun getSubject(id: String): Subject? = subjects.firstOrNull { it.id == id }
    fun getLessonsForSubject(subjectId: String): List<Lesson> =
        allLessons.filter { it.subjectId == subjectId }.sortedBy { it.order }
    fun getLesson(id: String): Lesson? = allLessons.firstOrNull { it.id == id }

    fun countQuestionsByDifficulty(subjectId: String): Map<DifficultyFilter, Int> {
        val pool = if (subjectId == "mock_exam") allQuestions else allQuestions.filter { it.subjectId == subjectId }
        return mapOf(
            DifficultyFilter.ALL to pool.size,
            DifficultyFilter.EASY to pool.count { it.difficulty == DifficultyFilter.EASY.code },
            DifficultyFilter.MODERATE to pool.count { it.difficulty == DifficultyFilter.MODERATE.code },
            DifficultyFilter.HARD to pool.count { it.difficulty == DifficultyFilter.HARD.code }
        )
    }

    fun countQuestionsByBloom(subjectId: String): Map<BloomFilter, Int> {
        val pool = if (subjectId == "mock_exam") allQuestions else allQuestions.filter { it.subjectId == subjectId }
        return BloomFilter.entries.associateWith { filter ->
            if (filter == BloomFilter.ALL) pool.size
            else pool.count { it.bloomLevel.equals(filter.code, ignoreCase = true) }
        }
    }

    fun countQuestionsMatching(
        subjectId: String,
        difficulty: DifficultyFilter,
        bloomLevel: BloomFilter
    ): Int {
        val pool = if (subjectId == "mock_exam") allQuestions else allQuestions.filter { it.subjectId == subjectId }
        return pool.count { q ->
            val diffOk = difficulty == DifficultyFilter.ALL || q.difficulty.equals(difficulty.code, ignoreCase = true)
            val bloomOk = bloomLevel == BloomFilter.ALL || q.bloomLevel.equals(bloomLevel.code, ignoreCase = true)
            diffOk && bloomOk
        }
    }

    fun getQuestionsForSubject(
        subjectId: String,
        limit: Int = 100,
        difficulty: DifficultyFilter = DifficultyFilter.ALL,
        bloomLevel: BloomFilter = BloomFilter.ALL
    ): List<QuizQuestion> {
        fun filterPool(list: List<QuizQuestion>): List<QuizQuestion> = list.filter { q ->
            val diffOk = difficulty == DifficultyFilter.ALL || q.difficulty.equals(difficulty.code, ignoreCase = true)
            val bloomOk = bloomLevel == BloomFilter.ALL || q.bloomLevel.equals(bloomLevel.code, ignoreCase = true)
            diffOk && bloomOk
        }

        return if (subjectId == "mock_exam") {
            // Equal-weight Mock Board Exam aligned to official PRC ALE TOS (16.67% / 100 items each)
            val perSubjectBase = (limit / subjects.size).coerceAtLeast(1)
            val remainder = (limit % subjects.size).coerceAtLeast(0)
            val mix = subjects.flatMapIndexed { index, subj ->
                val quota = perSubjectBase + if (index < remainder) 1 else 0
                filterPool(allQuestions.filter { it.subjectId == subj.id })
                    .shuffled()
                    .take(quota)
            }.shuffled()
            if (mix.size < limit) {
                val chosenIds = mix.mapTo(HashSet()) { it.id }
                val extras = filterPool(allQuestions)
                    .filter { it.id !in chosenIds }
                    .shuffled()
                    .take(limit - mix.size)
                (mix + extras).shuffled()
            } else {
                mix.take(limit)
            }
        } else {
            filterPool(allQuestions.filter { it.subjectId == subjectId })
                .shuffled()
                .take(limit)
        }
    }

    // Reactive Persistence Flows
    val preferences: Flow<UserPreferences> = prefsRepo.preferencesFlow
    val favoriteLessonIds: Flow<Set<String>> = dao.observeFavoriteLessonIds().map { it.toSet() }
    val completedLessonIds: Flow<Set<String>> = dao.observeCompletedLessonIds().map { it.toSet() }
    val bookmarkedQuestionIds: Flow<Set<String>> = dao.observeBookmarkedQuestionIds().map { it.toSet() }
    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val customFlashcards: Flow<List<CustomFlashcardEntity>> = dao.observeCustomFlashcards()
    val downloadedPdfs: Flow<List<DownloadedPdfEntity>> = dao.observeDownloadedPdfs()
    val communityPosts: Flow<List<CommunityPostEntity>> = dao.observeCommunityPosts()

    fun observeReplies(postId: Long): Flow<List<CommunityReplyEntity>> = dao.observeRepliesForPost(postId)

    // Seed starter offline community board entries once
    suspend fun ensureStarterCommunityPosts() {
        if (dao.countCommunityPosts() == 0) {
            dao.insertCommunityPost(
                CommunityPostEntity(
                    authorName = "Mark Francis R. Cosme, RAgr",
                    subjectId = "agri_extension",
                    title = "Welcome Future Agriculturists!",
                    message = "Welcome to Agri Lens Review! Share your study notes, tricky questions, or motivation here. All posts stay saved offline on your device for distraction-free reviewing.",
                    likes = 12,
                    replyCount = 1
                )
            ).also { welcomeId ->
                dao.insertReply(
                    CommunityReplyEntity(
                        postId = welcomeId,
                        authorName = "Study Tip",
                        message = "Tap any post to add your own notes or practice explaining a difficult concept to reinforce memory!"
                    )
                )
            }
            dao.insertCommunityPost(
                CommunityPostEntity(
                    authorName = "Study Note • Soil Science",
                    subjectId = "soil_science",
                    title = "Quick reminder on CLORPT & Horizons",
                    message = "Never mix up Eluviation (E = Exit) and Illuviation (B = Bank). I always read the soil profile diagram aloud before taking the Soil Science quiz.",
                    likes = 7,
                    replyCount = 0
                )
            )
            dao.insertCommunityPost(
                CommunityPostEntity(
                    authorName = "Study Note • Animal Science",
                    subjectId = "animal_science",
                    title = "Swine 3-3-3 Gestation Trick",
                    message = "3 months + 3 weeks + 3 days = 114 days! Pair that with Chicken 21, Peking Duck 28, Muscovy 35 and you're ready for Animal Science numbers.",
                    likes = 9,
                    replyCount = 0
                )
            )
        }
    }

    // Mutators
    suspend fun toggleFavoriteLesson(lessonId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) dao.removeFavoriteLesson(lessonId)
        else dao.addFavoriteLesson(FavoriteLessonEntity(lessonId))
    }

    suspend fun toggleLessonCompleted(lessonId: String, subjectId: String, currentlyCompleted: Boolean) {
        if (currentlyCompleted) dao.unmarkLessonCompleted(lessonId)
        else dao.markLessonCompleted(CompletedLessonEntity(lessonId, subjectId))
    }

    suspend fun toggleBookmarkQuestion(questionId: String, subjectId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) dao.removeBookmarkedQuestion(questionId)
        else dao.bookmarkQuestion(BookmarkedQuestionEntity(questionId, subjectId))
    }

    suspend fun recordQuizAttempt(
        subjectId: String,
        score: Int,
        total: Int,
        durationSeconds: Int,
        isTimedMode: Boolean
    ) {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                subjectId = subjectId,
                score = score,
                total = total,
                durationSeconds = durationSeconds,
                isTimedMode = isTimedMode
            )
        )
    }

    suspend fun addCustomFlashcard(subjectId: String, front: String, back: String, category: String) {
        dao.insertCustomFlashcard(
            CustomFlashcardEntity(
                subjectId = subjectId,
                front = front.trim(),
                back = back.trim(),
                category = category.trim().ifEmpty { "Custom" }
            )
        )
    }

    suspend fun deleteCustomFlashcard(id: Long) = dao.deleteCustomFlashcard(id)

    suspend fun saveDownloadedPdf(entity: DownloadedPdfEntity) = dao.insertDownloadedPdf(entity)
    suspend fun removeDownloadedPdf(subjectId: String) = dao.deleteDownloadedPdf(subjectId)

    suspend fun addCommunityPost(authorName: String, subjectId: String, title: String, message: String) {
        dao.insertCommunityPost(
            CommunityPostEntity(
                authorName = authorName.trim().ifEmpty { "Future Agriculturist" },
                subjectId = subjectId,
                title = title.trim(),
                message = message.trim()
            )
        )
    }

    suspend fun likeCommunityPost(postId: Long) = dao.incrementPostLikes(postId)

    suspend fun addCommunityReply(postId: Long, authorName: String, message: String) {
        dao.insertReply(
            CommunityReplyEntity(
                postId = postId,
                authorName = authorName.trim().ifEmpty { "Future Agriculturist" },
                message = message.trim()
            )
        )
        dao.incrementReplyCount(postId)
    }

    // Preferences Delegates
    suspend fun setContrastMode(mode: ThemeContrastMode) = prefsRepo.setContrastMode(mode)
    suspend fun setTextScale(scale: Float) = prefsRepo.setTextScale(scale)
    suspend fun setSpeechRate(rate: Float) = prefsRepo.setSpeechRate(rate)
    suspend fun setSpeechPitch(pitch: Float) = prefsRepo.setSpeechPitch(pitch)
    suspend fun setAudioFeedback(enabled: Boolean) = prefsRepo.setAudioFeedback(enabled)
    suspend fun setAutoProceedSeconds(seconds: Int) = prefsRepo.setAutoProceedSeconds(seconds)
    suspend fun setSimpleMode(enabled: Boolean) = prefsRepo.setSimpleMode(enabled)
    suspend fun setAutoReadModule(enabled: Boolean) = prefsRepo.setAutoReadModule(enabled)
    suspend fun setLanguage(language: AppLanguage) = prefsRepo.setLanguage(language)
    suspend fun setReminder(enabled: Boolean, hour: Int, minute: Int) = prefsRepo.setReminder(enabled, hour, minute)
    suspend fun setExamDateMillis(millis: Long) = prefsRepo.setExamDateMillis(millis)
    suspend fun markVoiceCommandUsed() = prefsRepo.markVoiceCommandUsed()
    suspend fun incrementAudioListened() = prefsRepo.incrementAudioListened()

    // Analytics & Badge Computation
    fun buildSubjectSummaries(
        completedLessonIds: Set<String>,
        attempts: List<QuizAttemptEntity>
    ): List<SubjectProgressSummary> {
        return subjects.map { subject ->
            val lessons = getLessonsForSubject(subject.id)
            val completed = lessons.count { it.id in completedLessonIds }
            val subjectAttempts = attempts.filter { it.subjectId == subject.id && it.total > 0 }
            val percentages = subjectAttempts.map { (it.score * 100) / it.total }
            SubjectProgressSummary(
                subject = subject,
                totalLessons = lessons.size,
                completedLessons = completed,
                totalAttempts = subjectAttempts.size,
                bestScorePercent = percentages.maxOrNull() ?: 0,
                averageScorePercent = if (percentages.isEmpty()) 0 else percentages.average().toInt()
            )
        }
    }

    fun computeBadges(
        completedLessonIds: Set<String>,
        attempts: List<QuizAttemptEntity>,
        customFlashcardCount: Int,
        downloadedPdfCount: Int,
        prefs: UserPreferences
    ): List<BadgeItem> {
        fun subjectMastered(subjectId: String): Boolean {
            val best = attempts.filter { it.subjectId == subjectId && it.total > 0 }
                .maxOfOrNull { (it.score * 100) / it.total } ?: 0
            return best >= 75
        }

        val mockPassed = attempts.any { it.subjectId == "mock_exam" && it.total > 0 && (it.score * 100) / it.total >= 75 }

        return listOf(
            BadgeItem("b_crop", "Crop Expert", "Eksperto sa Pananim", "Score 75%+ in a Crop Science quiz", "eco", subjectMastered("crop_science")),
            BadgeItem("b_soil", "Soil Master", "Dalubhasa sa Lupa", "Score 75%+ in a Soil Science quiz", "terrain", subjectMastered("soil_science")),
            BadgeItem("b_prot", "Pest Defender", "Tagapagtanggol", "Score 75%+ in Crop Protection", "bug_report", subjectMastered("crop_protection")),
            BadgeItem("b_anim", "Animal Scientist", "Dalubhasa sa Hayop", "Score 75%+ in Animal Science", "pets", subjectMastered("animal_science")),
            BadgeItem("b_econ", "Agri Economist", "Ekonomista", "Score 75%+ in Agri Economics", "trending_up", subjectMastered("agri_economics")),
            BadgeItem("b_ext", "Extension Pro", "Propesyonal sa Ekstensyon", "Score 75%+ in Agri Extension", "campaign", subjectMastered("agri_extension")),
            BadgeItem("b_mock", "Mock Board Ready", "Handa sa Board Exam", "Score 75%+ on a Mock Board Exam", "emoji_events", mockPassed),
            BadgeItem("b_card", "Flashcard Maker", "Tagagawa ng Card", "Create at least 1 custom flashcard", "style", customFlashcardCount > 0),
            BadgeItem("b_off", "Offline Scholar", "Handa Offline", "Save a subject PDF for offline reading", "download", downloadedPdfCount > 0),
            BadgeItem("b_pwd", "Inclusive Learner", "Inklusibong Mag-aaral", "Try any PWD accessibility tool (TTS, Contrast, Size, Simple Mode)", "accessibility", prefs.usedAccessibilityFeature),
            BadgeItem("b_read", "Steady Reader", "Masipag na Mambabasa", "Complete at least 3 review lessons", "menu_book", completedLessonIds.size >= 3)
        )
    }

    suspend fun updateCustomNames(
        appName: String,
        appSubtitle: String,
        appTagline: String,
        mockExamName: String,
        countdownName: String,
        modulesName: String,
        flashcardsName: String,
        formulasName: String,
        mnemonicsName: String
    ) = prefsRepo.updateCustomNames(
        appName, appSubtitle, appTagline, mockExamName, countdownName, modulesName, flashcardsName, formulasName, mnemonicsName
    )

    suspend fun resetCustomNames() = prefsRepo.resetCustomNames()
}
