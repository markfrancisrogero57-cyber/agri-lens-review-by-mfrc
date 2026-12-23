package com.example.util

sealed interface VoiceCommandAction {
    data class OpenSubject(val subjectId: String, val spokenLabel: String) : VoiceCommandAction
    data class StartQuiz(val subjectId: String, val spokenLabel: String) : VoiceCommandAction
    data class SearchGlossary(val query: String) : VoiceCommandAction
    data object OpenFlashcards : VoiceCommandAction
    data object OpenFormulas : VoiceCommandAction
    data object OpenMnemonics : VoiceCommandAction
    data object OpenTrivia : VoiceCommandAction
    data object OpenTos : VoiceCommandAction
    data object OpenMoneyPlants : VoiceCommandAction
    data object OpenBahayKubo : VoiceCommandAction
    data object OpenVisualCards : VoiceCommandAction
    data object OpenEssays : VoiceCommandAction
    data object OpenMfrcValues : VoiceCommandAction
    data object OpenSciNames : VoiceCommandAction
    data object OpenTopProducers : VoiceCommandAction
    data class OpenWeeds(val query: String = "") : VoiceCommandAction
    data class OpenPlantDiagnostics(val initialTab: Int = 0) : VoiceCommandAction
    data class OpenGlobalSearch(val query: String = "") : VoiceCommandAction
    data class OpenAnimalRef(val initialTab: Int) : VoiceCommandAction
    data class OpenPrayers(val initialTab: Int) : VoiceCommandAction
    data object OpenExamTips : VoiceCommandAction
    data object OpenAudioLessons : VoiceCommandAction
    data object OpenCommunity : VoiceCommandAction
    data object OpenAuthorBio : VoiceCommandAction
    data object OpenAccessibility : VoiceCommandAction
    data object OpenProgress : VoiceCommandAction
    data object OpenHome : VoiceCommandAction
    data object ToggleSimpleMode : VoiceCommandAction
    data object ToggleHighContrast : VoiceCommandAction
    data object ReadAloud : VoiceCommandAction
    data object StopReading : VoiceCommandAction
    data class Unknown(val raw: String) : VoiceCommandAction
}

object VoiceCommandParser {
    fun parse(input: String): VoiceCommandAction {
        val text = input.lowercase().trim()
        return when {
            text.contains("stop") || text.contains("quiet") || text.contains("tigil") ->
                VoiceCommandAction.StopReading
            text.contains("read") || text.contains("basa") || text.contains("speak") ->
                VoiceCommandAction.ReadAloud
            text.contains("high contrast") || text.contains("yellow") || text.contains("dilaw") ->
                VoiceCommandAction.ToggleHighContrast
            text.contains("deficienc") || text.contains("chlorosis") || text.contains("blossom end") || text.contains("purple leaf") ->
                VoiceCommandAction.OpenPlantDiagnostics(1)
            text.contains("essential nutrient") || text.contains("nutrient function") || text.contains("macronutrient") || text.contains("micronutrient") || text.contains("nutrient") ->
                VoiceCommandAction.OpenPlantDiagnostics(2)
            text.contains("fungi") || text.contains("fungus") || text.contains("bacteria") || text.contains("ooze") || text.contains("nematode") || text.contains("symptom") || text.contains("plant disease") || text.contains("oomycete") ->
                VoiceCommandAction.OpenPlantDiagnostics(0)
            text.contains("weed") || text.contains("sedge") || text.contains("broadleaf") || text.contains("grass") || text.contains("damo") || text.contains("mutha") || text.contains("kogon") || text.contains("perennial") || text.contains("upland") || text.contains("lowland") ->
                VoiceCommandAction.OpenWeeds("")
            text.contains("vision") || text.contains("mission") || text.contains("core value") ->
                VoiceCommandAction.OpenMfrcValues
            text.contains("local name") || text.contains("tagalog name") || text.contains("scientific name") || text.contains("weed name") || text.contains("pest name") ->
                VoiceCommandAction.OpenSciNames
            text.contains("top producer") || text.contains("region") || text.contains("province") || text.contains("granary") ->
                VoiceCommandAction.OpenTopProducers
            text.contains("essay") || text.contains("full lecture") || text.contains("long lesson") || text.contains("detailed lesson") ->
                VoiceCommandAction.OpenEssays
            text.contains("bahay kubo") || text.contains("singkamas") || text.contains("talong") || text.contains("sitaw") || text.contains("vegetable song") ->
                VoiceCommandAction.OpenBahayKubo
            text.contains("visual card") || text.contains("visual flashcard") || text.contains("visual id") ->
                VoiceCommandAction.OpenVisualCards
            text.contains("money") || text.contains("peso") || text.contains("coin") || text.contains("pera") || text.contains("sampaguita") || text.contains("waling") ->
                VoiceCommandAction.OpenMoneyPlants
            text.contains("meat cut") || text.contains("primal") || text.contains("liempo") || text.contains("karne") ->
                VoiceCommandAction.OpenAnimalRef(1)
            text.contains("gestation") || text.contains("incubation") || text.contains("hatch") || text.contains("buntis") ->
                VoiceCommandAction.OpenAnimalRef(0)
            text.contains("formula") || text.contains("calculat") || text.contains("comput") ->
                VoiceCommandAction.OpenFormulas
            text.contains("mnemonic") || text.contains("acronym") || text.contains("memory") ->
                VoiceCommandAction.OpenMnemonics
            text.contains("trivia") || text.contains("trending") ->
                VoiceCommandAction.OpenTrivia
            text.contains("tos") || text.contains("specification") || text.contains("passing") ->
                VoiceCommandAction.OpenTos
            text.contains("simple") || text.contains("easy mode") || text.contains("madali") ->
                VoiceCommandAction.ToggleSimpleMode
            text.contains("mock") || text.contains("board exam") ->
                VoiceCommandAction.StartQuiz("mock_exam", "Starting Randomized Mock Board Exam")
            text.contains("quiz") && text.contains("crop") && !text.contains("protect") ->
                VoiceCommandAction.StartQuiz("crop_science", "Opening Crop Science Quiz")
            text.contains("quiz") && text.contains("soil") ->
                VoiceCommandAction.StartQuiz("soil_science", "Opening Soil Science Quiz")
            text.contains("quiz") && (text.contains("protect") || text.contains("pest")) ->
                VoiceCommandAction.StartQuiz("crop_protection", "Opening Crop Protection Quiz")
            text.contains("quiz") && text.contains("animal") ->
                VoiceCommandAction.StartQuiz("animal_science", "Opening Animal Science Quiz")
            text.contains("quiz") && text.contains("econ") ->
                VoiceCommandAction.StartQuiz("agri_economics", "Opening Agricultural Economics Quiz")
            text.contains("quiz") && text.contains("exten") ->
                VoiceCommandAction.StartQuiz("agri_extension", "Opening Agricultural Extension Quiz")
            text.contains("crop protection") || text.contains("pest") || text.contains("entom") || text.contains("disease") ->
                VoiceCommandAction.OpenSubject("crop_protection", "Opening Crop Protection")
            text.contains("crop") || text.contains("pananim") ->
                VoiceCommandAction.OpenSubject("crop_science", "Opening Crop Science")
            text.contains("soil") || text.contains("lupa") ->
                VoiceCommandAction.OpenSubject("soil_science", "Opening Soil Science")
            text.contains("animal") || text.contains("hayop") || text.contains("livestock") ->
                VoiceCommandAction.OpenSubject("animal_science", "Opening Animal Science")
            text.contains("econ") || text.contains("market") ->
                VoiceCommandAction.OpenSubject("agri_economics", "Opening Agricultural Economics")
            text.contains("exten") || text.contains("communicat") ->
                VoiceCommandAction.OpenSubject("agri_extension", "Opening Agricultural Extension")
            text.contains("flashcard") || text.contains("card") ->
                VoiceCommandAction.OpenFlashcards
            text.contains("audio") || text.contains("listen") || text.contains("makinig") ->
                VoiceCommandAction.OpenAudioLessons
            text.contains("author") || text.contains("bio") || text.contains("mark francis") || text.contains("mfrc") ->
                VoiceCommandAction.OpenAuthorBio
            text.contains("access") || text.contains("pwd") || text.contains("setting") ->
                VoiceCommandAction.OpenAccessibility
            text.contains("progress") || text.contains("badge") || text.contains("score") ->
                VoiceCommandAction.OpenProgress
            text.contains("bible") || text.contains("verse") || text.contains("scripture") || text.contains("salita ng diyos") || text.contains("talata") ->
                VoiceCommandAction.OpenPrayers(1)
            text.contains("prayer") || text.contains("pray") || text.contains("dasal") || text.contains("panalangin") ->
                VoiceCommandAction.OpenPrayers(0)
            text.contains("exam tip") || text.contains("tip") || text.contains("trick") || text.contains("checklist") || text.contains("diskarte") || text.contains("shading") ->
                VoiceCommandAction.OpenExamTips
            text.contains("community") || text.contains("forum") ->
                VoiceCommandAction.OpenCommunity
            text.contains("home") || text.contains("bahay") ->
                VoiceCommandAction.OpenHome
            text.startsWith("search ") || text.startsWith("hanap ") -> {
                val query = text.removePrefix("search ").removePrefix("hanap ").trim()
                VoiceCommandAction.OpenGlobalSearch(query)
            }
            text == "search" || text == "find" || text == "hanapin" ->
                VoiceCommandAction.OpenGlobalSearch("")
            text.contains("glossary") || text.contains("dictionary") || text.contains("scientific") ->
                VoiceCommandAction.SearchGlossary("")
            else -> VoiceCommandAction.Unknown(input)
        }
    }
}
