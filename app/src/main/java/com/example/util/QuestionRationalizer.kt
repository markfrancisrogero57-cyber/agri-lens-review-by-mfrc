package com.example.util

import com.example.data.model.QuizQuestion

data class ChoiceRationalization(
    val letter: String,
    val choiceText: String,
    val isCorrect: Boolean,
    val isSelected: Boolean,
    val rationale: String
)

/**
 * Produces structured, exam-grade rationalizations explaining both:
 * - Why the correct answer is right
 * - Why each incorrect distractor does not fit the question stem
 */
object QuestionRationalizer {

    private val letters = listOf("A", "B", "C", "D")

    fun buildRationalization(
        question: QuizQuestion,
        selectedIndex: Int
    ): List<ChoiceRationalization> {
        val correctText = question.choices.getOrElse(question.correctIndex) { "" }
        val qLower = question.question.lowercase()
        val isExceptionQ = qLower.contains("except") || qLower.contains("not ") ||
            qLower.contains("least ") || qLower.contains("false") || qLower.contains("incorrect")

        val isNumericQ = question.choices.all { c ->
            Regex("""\d""").containsMatchIn(c)
        }
        val topicLabel = question.tosTopic.ifEmpty { "this ALE topic" }

        return question.choices.mapIndexed { idx, choiceText ->
            val letter = letters.getOrElse(idx) { "${idx + 1}" }
            val isCorrect = idx == question.correctIndex
            val isSelected = idx == selectedIndex

            val rationale = if (isCorrect) {
                question.explanation
            } else {
                explainWrongChoice(
                    choiceText = choiceText,
                    correctText = correctText,
                    isExceptionQ = isExceptionQ,
                    isNumericQ = isNumericQ,
                    topicLabel = topicLabel,
                    subjectId = question.subjectId,
                    bloomLevel = question.bloomLevel
                )
            }

            ChoiceRationalization(
                letter = letter,
                choiceText = choiceText,
                isCorrect = isCorrect,
                isSelected = isSelected,
                rationale = rationale
            )
        }
    }

    private fun explainWrongChoice(
        choiceText: String,
        correctText: String,
        isExceptionQ: Boolean,
        isNumericQ: Boolean,
        topicLabel: String,
        subjectId: String,
        bloomLevel: String
    ): String {
        val cLower = choiceText.lowercase()
        val subjectCue = when (subjectId) {
            "crop_science" -> "crop physiology, taxonomy, or agronomic management"
            "soil_science" -> "soil properties, nutrient chemistry, or taxonomy"
            "crop_protection" -> "entomology, plant pathology, weed science, or IPM"
            "animal_science" -> "livestock anatomy, nutrition, breeding, or species management"
            "agri_economics" -> "economic theory, pricing, marketing, or Philippine farm policy"
            "agri_extension" -> "extension philosophy, communication, or adoption principles"
            else -> "core agricultural science concepts"
        }

        return when {
            isExceptionQ ->
                "Incorrect here because \"$choiceText\" IS actually a true/valid example under $topicLabel—this item asks for the exception, which is \"$correctText\"."

            isNumericQ -> {
                val cNum = Regex("""-?\d+(\.\d+)?""").find(choiceText)?.value?.toDoubleOrNull()
                val kNum = Regex("""-?\d+(\.\d+)?""").find(correctText)?.value?.toDoubleOrNull()
                val direction = when {
                    cNum != null && kNum != null && cNum < kNum -> "too low (often caused by dividing instead of multiplying, or forgetting a conversion/adjustment factor)"
                    cNum != null && kNum != null && cNum > kNum -> "too high (often caused by using the wrong base/divisor or extra factor)"
                    else -> "does not match the required formula result"
                }
                "Value \"$choiceText\" is $direction. Re-check the exact equation and units—the correct answer is \"$correctText\"."
            }

            cLower.contains("all of the above") ->
                "Incorrect because at least one listed option does not fit the condition in the question; only \"$correctText\" satisfies $topicLabel."

            cLower.contains("none of the above") ->
                "Incorrect because a valid answer IS present in the choices (\"$correctText\")."

            bloomLevel.equals("Remembering", ignoreCase = true) ->
                "Incorrect term/fact match. \"$choiceText\" refers to a different concept in $subjectCue, whereas the question specifically defines or asks for \"$correctText\"."

            bloomLevel.equals("Evaluating", ignoreCase = true) ->
                "Less appropriate decision for this scenario. Under $topicLabel, \"$correctText\" better fulfills the goal or principle asked in the prompt."

            else ->
                "Not the best fit for $topicLabel. \"$choiceText\" describes a distinct concept, stage, or practice in $subjectCue; \"$correctText\" accurately answers what is asked."
        }
    }
}
