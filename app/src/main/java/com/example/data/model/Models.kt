package com.example.data.model

import androidx.compose.runtime.Immutable
import com.example.ui.theme.ThemeContrastMode

enum class AppLanguage(val code: String, val label: String) {
    ENGLISH("en", "English"),
    FILIPINO("fil", "Filipino / Tagalog")
}

enum class DifficultyFilter(val code: String, val label: String) {
    ALL("ALL", "All Levels"),
    EASY("Easy", "Easy"),
    MODERATE("Moderate", "Moderate"),
    HARD("Hard", "Hard")
}

enum class BloomFilter(val code: String, val label: String, val shortDesc: String) {
    ALL("ALL", "All Bloom's", "All 6 cognitive levels"),
    REMEMBERING("Remembering", "Remembering", "Recall facts, terms & names"),
    UNDERSTANDING("Understanding", "Understanding", "Explain concepts & processes"),
    APPLYING("Applying", "Applying", "Compute & apply formulas/rules"),
    ANALYZING("Analyzing", "Analyzing", "Compare, diagnose & break down"),
    EVALUATING("Evaluating", "Evaluating", "Judge, choose best policy/action"),
    CREATING("Creating", "Creating", "Design plans, rations & programs")
}

@Immutable
data class Subject(
    val id: String,
    val titleEn: String,
    val titleFil: String,
    val shortTitle: String,
    val weightPercent: Int,
    val descriptionEn: String,
    val descriptionFil: String,
    val iconName: String,
    val diagramId: String,
    val badgeTitle: String,
    val weightLabel: String = "16.67%",
    val tosItems: Int = 100,
    val tosDomains: List<String> = emptyList()
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) titleFil else titleEn
    fun description(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) descriptionFil else descriptionEn
}

@Immutable
data class Lesson(
    val id: String,
    val subjectId: String,
    val order: Int,
    val titleEn: String,
    val titleFil: String,
    val readMinutes: Int,
    val shortNotesEn: String,
    val shortNotesFil: String,
    val simpleNotesEn: String,
    val simpleNotesFil: String,
    val detailedLecture: String,
    val stepByStepGuide: List<String>,
    val keyTerms: List<String>,
    val diagramCaption: String,
    val tosTopic: String = ""
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) titleFil else titleEn
    fun shortNotes(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) shortNotesFil else shortNotesEn
    fun simpleNotes(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) simpleNotesFil else simpleNotesEn
}

@Immutable
data class QuizQuestion(
    val id: String,
    val subjectId: String,
    val question: String,
    val choices: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val difficulty: String = "Core",
    val bloomLevel: String = "Remembering",
    val tosTopic: String = ""
)

@Immutable
data class FlashcardItem(
    val id: String,
    val subjectId: String,
    val front: String,
    val back: String,
    val category: String,
    val isCustom: Boolean = false,
    val customDbId: Long = 0L
)

@Immutable
data class GlossaryTerm(
    val id: String,
    val term: String,
    val definition: String,
    val definitionFil: String,
    val subjectId: String
)

@Immutable
data class ScientificNameEntry(
    val id: String,
    val commonName: String,
    val scientificName: String,
    val category: String, // Crop, Animal, Pest, Disease
    val familyOrGroup: String,
    val note: String
)

@Immutable
data class AudioLessonItem(
    val id: String,
    val subjectId: String,
    val title: String,
    val speaker: String,
    val durationLabel: String,
    val script: String,
    val isRecordedNote: Boolean = true
)

@Immutable
data class QaItem(
    val id: String,
    val question: String,
    val answer: String,
    val answeredBy: String,
    val subjectId: String,
    val dateLabel: String
)

@Immutable
data class StudyTip(
    val id: String,
    val title: String,
    val body: String,
    val isQuote: Boolean = false,
    val attribution: String = ""
)

@Immutable
data class BadgeItem(
    val id: String,
    val title: String,
    val titleFil: String,
    val description: String,
    val iconKey: String,
    val unlocked: Boolean
)

@Immutable
data class UserPreferences(
    val contrastMode: ThemeContrastMode = ThemeContrastMode.LIGHT,
    val textScaleFactor: Float = 1.0f,
    val speechRate: Float = 1.0f,
    val speechPitch: Float = 1.0f,
    val audioFeedbackEnabled: Boolean = true,
    val autoProceedSeconds: Int = 0, // 0 = Off
    val simpleModeEnabled: Boolean = false,
    val autoReadModule: Boolean = false,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 0,
    val examDateMillis: Long = 0L, // 0 means default ~120 days from install
    val usedAccessibilityFeature: Boolean = false,
    val usedVoiceCommand: Boolean = false,
    val audioLessonsListened: Int = 0,
    val customAppName: String = "Agri Lens Review",
    val customAppSubtitle: String = "By MFRC",
    val customAppTagline: String = "Move, Fight, Reach, Champion",
    val customMockExamName: String = "AgLE Mock Board Exam",
    val customCountdownName: String = "AgLE Examination Countdown",
    val customModulesName: String = "6 Licensure Exam Areas",
    val customFlashcardsName: String = "Flashcards",
    val customFormulasName: String = "Formulas & Calculators",
    val customMnemonicsName: String = "Mnemonics & Memory Aids"
)

@Immutable
data class SubjectProgressSummary(
    val subject: Subject,
    val totalLessons: Int,
    val completedLessons: Int,
    val totalAttempts: Int,
    val bestScorePercent: Int,
    val averageScorePercent: Int
)

@Immutable
data class FormulaItem(
    val id: String,
    val subjectId: String,
    val title: String,
    val equation: String,
    val variables: String,
    val workedExample: String,
    val examTip: String
)

@Immutable
data class MnemonicItem(
    val id: String,
    val subjectId: String,
    val acronym: String,
    val title: String,
    val breakdown: List<Pair<String, String>>,
    val memoryTip: String
)

@Immutable
data class TriviaItem(
    val id: String,
    val subjectId: String,
    val prompt: String,
    val answer: String,
    val explanation: String,
    val frequencyLabel: String, // "Trending Every Year", "Board Classic", "High-Yield"
    val isSpotlight: Boolean = false,
    val tosTopic: String = ""
)

@Immutable
data class TosTopicSpec(
    val title: String,
    val itemCount: Int,
    val coverage: String,
    val subBreakdown: String = ""
)

@Immutable
data class TosAreaSummary(
    val subjectId: String,
    val subjectTitle: String,
    val weightPercent: Double,
    val itemCount: Int,
    val bloomEasyHint: String,
    val bloomModerateHint: String,
    val bloomHardHint: String,
    val coreCompetencies: List<String>,
    val topics: List<TosTopicSpec> = emptyList(),
    val topReferences: List<String> = emptyList()
)

@Immutable
data class PhilippineMoneyPlant(
    val id: String,
    val denomination: String,
    val currencyType: String, // "NGC Coin", "Polymer Banknote", "NGC Banknote"
    val commonName: String,
    val localName: String,
    val scientificName: String,
    val family: String,
    val meaning: String,
    val botanicalNote: String,
    val pairedFaunaOrSite: String
)

@Immutable
data class GestationSpeciesInfo(
    val id: String,
    val species: String,
    val scientificName: String,
    val category: String, // "Livestock" or "Poultry"
    val averageDays: String,
    val rangeOrNote: String,
    val memoryTrick: String,
    val estrusOrLaying: String,
    val parturitionTerm: String,
    val meatTerm: String,
    val termsSummary: String,
    val dressingPercent: String
)

@Immutable
data class MeatCutDetail(
    val name: String,
    val localName: String,
    val zone: String,
    val tenderness: String,
    val bestCooking: String,
    val popularDish: String
)

@Immutable
data class MeatCutGroup(
    val speciesId: String,
    val speciesName: String,
    val meatTerm: String,
    val dressingBenchmark: String,
    val quickTip: String,
    val cuts: List<MeatCutDetail>
)

@Immutable
data class BoardExamPrayer(
    val id: String,
    val titleEn: String,
    val titleFil: String,
    val category: String,
    val bodyEn: String,
    val bodyFil: String
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) titleFil else titleEn
    fun body(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) bodyFil else bodyEn
}

@Immutable
data class BibleVerseItem(
    val id: String,
    val reference: String,
    val theme: String,
    val textEn: String,
    val textFil: String,
    val reflection: String
) {
    fun text(lang: AppLanguage): String = if (lang == AppLanguage.FILIPINO) textFil else textEn
}

@Immutable
data class ExamTipTrick(
    val id: String,
    val category: String, // "Before Exam", "Exam Morning", "Answering Tricks", "Time & Shading", "Mindset"
    val title: String,
    val detail: String,
    val exampleOrRule: String,
    val isHighImpact: Boolean = false
)

@Immutable
data class BahayKuboPlant(
    val id: String,
    val order: Int,
    val tagalogName: String,
    val englishName: String,
    val scientificName: String,
    val family: String,
    val category: String, // "Root / Tuber", "Legume / Pod", "Fruit Vegetable", "Leafy Vegetable", "Bulb / Spice", "Oilseed"
    val ediblePart: String,
    val aleFact: String
)

@Immutable
data class VisualFlashcardItem(
    val id: String,
    val category: String, // "Pests & Weeds", "Plant Diseases", "Animal Breeds", "Soil & Fertilizers", "Bahay Kubo"
    val drawableKey: String,
    val panelBadge: String,
    val frontPrompt: String,
    val answerTitle: String,
    val scientificName: String,
    val keyTraits: List<String>,
    val aleTip: String
)

@Immutable
data class SubjectEssaySection(
    val number: Int,
    val heading: String,
    val tosLabel: String,
    val paragraphs: List<String>,
    val examTakeaway: String
)

@Immutable
data class SubjectFullEssay(
    val subjectId: String,
    val title: String,
    val subtitle: String,
    val introduction: String,
    val sections: List<SubjectEssaySection>,
    val conclusion: String
) {
    val estimatedWordCount: Int
        get() {
            val allText = buildString {
                append(introduction).append(' ')
                sections.forEach { s ->
                    append(s.heading).append(' ')
                    s.paragraphs.forEach { append(it).append(' ') }
                    append(s.examTakeaway).append(' ')
                }
                append(conclusion)
            }
            return allText.trim().split(Regex("\\s+")).count { it.isNotEmpty() }
        }

    val readMinutes: Int
        get() = (estimatedWordCount / 180).coerceAtLeast(1)
}

@Immutable
data class CoreValueItem(
    val letter: String,
    val title: String,
    val description: String
)

@Immutable
data class ExtendedScientificName(
    val id: String,
    val subjectId: String,
    val category: String, // "Crop", "Weed", "Pest", "Disease", "Biocontrol", "Animal", "Soil Organism", "Key Term"
    val englishName: String,
    val tagalogName: String,
    val localName: String,
    val scientificName: String,
    val familyOrGroup: String,
    val note: String
)

@Immutable
data class RegionalTopProducer(
    val id: String,
    val commodity: String,
    val scientificName: String,
    val type: String, // "Crop" or "Animal"
    val islandGroup: String, // "Luzon", "Visayas", "Mindanao"
    val topRegions: String,
    val keyProvincesOrPlaces: String,
    val aleNote: String
)

@Immutable
data class WeedEntry(
    val id: String,
    val englishName: String,
    val tagalogName: String,
    val localName: String,
    val scientificName: String,
    val family: String,
    val morphology: String, // "Grass", "Sedge", "Broadleaf"
    val lifeCycle: String,  // "Annual", "Perennial", "Annual / Perennial"
    val habitat: String,    // "Upland", "Lowland", "Upland & Lowland"
    val propagation: String,
    val keyTraits: String,
    val cropsAffected: String,
    val managementTip: String
)

@Immutable
data class PlantPathogenSignItem(
    val id: String,
    val group: String,           // "Fungi", "Bacteria", "Virus", "Nematode", "Oomycete", "Abiotic"
    val title: String,
    val symptoms: String,        // Plant's reaction (e.g., wilt, necrosis, chlorosis, galls)
    val signs: String,           // Visible pathogen structure (e.g., mycelium, spores, ooze)
    val diagnosticCue: String,   // Field/lab test to confirm
    val classicExamples: String, // PH board exam crop examples
    val spreadMode: String,
    val managementTip: String
)

@Immutable
data class EssentialNutrientInfo(
    val id: String,
    val symbol: String,
    val name: String,
    val group: String,           // "Non-Mineral", "Primary Macro", "Secondary Macro", "Micro"
    val uptakeForms: String,
    val mobility: String,        // "Mobile", "Intermediate", "Immobile"
    val symptomLocation: String, // "Older / Lower Leaves", "Younger / Upper Leaves", "Terminal Bud / Fruit", "Structural (Air/Water)"
    val functions: String,
    val deficiencySymptoms: String,
    val excessOrLookAlike: String,
    val commonSource: String
)


