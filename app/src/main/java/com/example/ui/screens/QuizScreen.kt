package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.QuizQuestion
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizScreen(
    title: String,
    subjectId: String,
    questions: List<QuizQuestion>,
    isTimedMode: Boolean,
    uiState: AgriUiState,
    isSpeaking: Boolean,
    onBack: () -> Unit,
    onToggleBookmark: (questionId: String, subjId: String) -> Unit,
    onPlayFeedbackSound: (Boolean) -> Unit,
    onFinishQuiz: (score: Int, total: Int, elapsedSeconds: Int) -> Unit,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit
) {
    val extra = LocalAgriColors.current
    var currentIndex by remember(questions) { mutableIntStateOf(0) }
    var selectedChoice by remember(currentIndex) { mutableStateOf<Int?>(null) }
    var score by remember(questions) { mutableIntStateOf(0) }
    var answeredCorrectByIndex by remember(questions) { mutableStateOf(mapOf<Int, Boolean>()) }
    var showResults by remember(questions) { mutableStateOf(false) }

    val totalAllowedSeconds = questions.size * 45
    var elapsedSeconds by remember(questions) { mutableIntStateOf(0) }

    LaunchedEffect(showResults) {
        if (!showResults) {
            while (true) {
                delay(1000L)
                elapsedSeconds++
                if (isTimedMode && elapsedSeconds >= totalAllowedSeconds) {
                    showResults = true
                    onFinishQuiz(score, questions.size, elapsedSeconds)
                    break
                }
            }
        }
    }

    // Auto-proceed after answering if enabled in accessibility prefs
    val autoSec = uiState.prefs.autoProceedSeconds
    LaunchedEffect(selectedChoice, autoSec, showResults) {
        if (selectedChoice != null && autoSec > 0 && !showResults) {
            delay(autoSec * 1000L)
            if (currentIndex < questions.lastIndex) {
                currentIndex++
            } else {
                showResults = true
                onFinishQuiz(score, questions.size, elapsedSeconds)
            }
        }
    }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Text("No quiz items found.", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))
                Button(onClick = onBack) { Text("Go Back") }
            }
        }
        return
    }

    if (showResults) {
        val percent = (score * 100) / questions.size
        val passed = percent >= 75
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Surface(
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.surface,
                border = SubjectCardBorder(),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = if (passed) extra.gold else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = if (passed) "Excellent Work!" else "Keep Reviewing!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "$score / ${questions.size} ($percent%)",
                        style = MaterialTheme.typography.displayMedium,
                        color = if (passed) extra.success else MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Time taken: ${elapsedSeconds / 60}m ${elapsedSeconds % 60}s",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = if (passed) "Passing threshold reached (75%+). You're getting board-exam ready!"
                        else "Review your explanations and bookmarked questions to boost your score.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(14.dp))
                    val bloomOrder = listOf("Remembering", "Understanding", "Applying", "Analyzing", "Evaluating", "Creating")
                    val bloomSummary = bloomOrder.mapNotNull { lvl ->
                        val idxs = questions.mapIndexedNotNull { i, q -> if (q.bloomLevel.equals(lvl, true)) i else null }
                        if (idxs.isEmpty()) null else Triple(lvl, idxs.count { answeredCorrectByIndex[it] == true }, idxs.size)
                    }
                    if (bloomSummary.isNotEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Bloom's Taxonomy Breakdown",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                bloomSummary.forEach { (lvl, correctCnt, totalCnt) ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(lvl, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                        Text(
                                            text = "$correctCnt / $totalCnt",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (correctCnt * 100 >= totalCnt * 75) extra.success else MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = {
                                currentIndex = 0
                                selectedChoice = null
                                score = 0
                                answeredCorrectByIndex = emptyMap()
                                elapsedSeconds = 0
                                showResults = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("quiz_retry_button")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Retry")
                        }
                        Button(
                            onClick = onBack,
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("quiz_done_button")
                        ) {
                            Text("Done")
                        }
                    }
                }
            }
        }
        return
    }

    val currentQ = questions[currentIndex]
    val isBookmarked = currentQ.id in uiState.bookmarkedQuestionIds
    val remainingSeconds = (totalAllowedSeconds - elapsedSeconds).coerceAtLeast(0)

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("quiz_back_button")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit quiz")
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1
                        )
                    }
                    if (isTimedMode) {
                        PillTag(
                            text = String.format("%02d:%02d", remainingSeconds / 60, remainingSeconds % 60),
                            containerColor = if (remainingSeconds < 60) extra.wrongContainer else extra.goldContainer,
                            contentColor = if (remainingSeconds < 60) extra.onWrongContainer else extra.onGoldContainer
                        )
                    }
                    IconButton(
                        onClick = { onToggleBookmark(currentQ.id, currentQ.subjectId) },
                        modifier = Modifier.testTag("bookmark_question_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark difficult question",
                            tint = if (isBookmarked) extra.gold else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of ${questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Score: $score",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape)
                )
            }

            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        val (diffBg, diffFg) = when (currentQ.difficulty.lowercase()) {
                            "easy" -> extra.successContainer to extra.onSuccessContainer
                            "hard" -> extra.wrongContainer to extra.onWrongContainer
                            else -> extra.goldContainer to extra.onGoldContainer
                        }
                        val (bloomBg, bloomFg) = when (currentQ.bloomLevel.lowercase()) {
                            "remembering" -> extra.successContainer to extra.onSuccessContainer
                            "understanding" -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
                            "applying" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                            "analyzing" -> extra.goldContainer to extra.onGoldContainer
                            "evaluating" -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
                            else -> extra.wrongContainer to extra.onWrongContainer // Creating
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            PillTag(
                                text = "Level: ${currentQ.difficulty}",
                                containerColor = diffBg,
                                contentColor = diffFg
                            )
                            PillTag(
                                text = "Bloom: ${currentQ.bloomLevel}",
                                containerColor = bloomBg,
                                contentColor = bloomFg
                            )
                            if (currentQ.tosTopic.isNotEmpty()) {
                                PillTag(
                                    text = "TOS: ${currentQ.tosTopic}",
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = currentQ.question,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(12.dp))
                        ReadAloudPill(
                            isSpeaking = isSpeaking,
                            label = "Read Question & Choices",
                            onClick = {
                                if (isSpeaking) onStopReading()
                                else {
                                    val letters = listOf("A", "B", "C", "D")
                                    val opts = currentQ.choices.mapIndexed { i, c -> "${letters.getOrElse(i) { "" }}: $c" }.joinToString(". ")
                                    onReadText("${currentQ.question}. Options: $opts", "Question ${currentIndex + 1}")
                                }
                            }
                        )
                    }
                }
            }

            // Large accessible answer buttons
            items(currentQ.choices.size) { choiceIdx ->
                val choiceText = currentQ.choices[choiceIdx]
                val letters = listOf("A", "B", "C", "D")
                val answered = selectedChoice != null
                val isSelected = selectedChoice == choiceIdx
                val isCorrectChoice = choiceIdx == currentQ.correctIndex

                val bg = when {
                    answered && isCorrectChoice -> extra.successContainer
                    answered && isSelected && !isCorrectChoice -> extra.wrongContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                val fg = when {
                    answered && isCorrectChoice -> extra.onSuccessContainer
                    answered && isSelected && !isCorrectChoice -> extra.onWrongContainer
                    else -> MaterialTheme.colorScheme.onSurface
                }
                val borderCol = when {
                    answered && isCorrectChoice -> extra.success
                    answered && isSelected && !isCorrectChoice -> extra.wrong
                    else -> extra.cardBorderColor
                }

                Surface(
                    onClick = {
                        if (!answered) {
                            selectedChoice = choiceIdx
                            val correct = choiceIdx == currentQ.correctIndex
                            if (correct) score++
                            answeredCorrectByIndex = answeredCorrectByIndex + (currentIndex to correct)
                            onPlayFeedbackSound(correct)
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    color = bg,
                    border = BorderStroke(if (answered && (isCorrectChoice || isSelected)) 2.dp else extra.cardBorderWidth, borderCol),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 58.dp)
                        .testTag("quiz_choice_$choiceIdx")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${letters.getOrElse(choiceIdx) { "" }}.",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = fg
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = choiceText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = fg,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrectChoice) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = "Correct answer", tint = extra.success)
                        } else if (answered && isSelected && !isCorrectChoice) {
                            Icon(Icons.Filled.Close, contentDescription = "Incorrect selection", tint = extra.wrong)
                        }
                    }
                }
            }

            // Instant Answer Key & Detailed Rationalization (Why Correct & Why Wrong)
            item {
                AnimatedVisibility(visible = selectedChoice != null) {
                    val selIdx = selectedChoice ?: return@AnimatedVisibility
                    val correct = selIdx == currentQ.correctIndex
                    val breakdown = remember(currentQ.id, selIdx) {
                        com.example.util.QuestionRationalizer.buildRationalization(currentQ, selIdx)
                    }
                    val correctItem = breakdown.firstOrNull { it.isCorrect }
                    val selectedWrongItem = breakdown.firstOrNull { it.isSelected && !it.isCorrect }
                    val otherWrongItems = breakdown.filter { !it.isCorrect && !it.isSelected }
                    var showAllDistractors by remember(currentQ.id) { mutableStateOf(true) }

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = if (correct) extra.successContainer else extra.wrongContainer,
                        border = BorderStroke(1.5.dp, if (correct) extra.success else extra.wrong),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (correct) "Correct Answer — Detailed Rationalization" else "Incorrect — Detailed Rationalization",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (correct) extra.onSuccessContainer else extra.onWrongContainer
                            )

                            if (correctItem != null) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = extra.successContainer.copy(alpha = 0.85f),
                                    border = BorderStroke(1.dp, extra.success.copy(alpha = 0.6f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Text(
                                            text = "✓ Why ${correctItem.letter} (${correctItem.choiceText}) is CORRECT:",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = extra.onSuccessContainer
                                        )
                                        Text(
                                            text = correctItem.rationale,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = extra.onSuccessContainer
                                        )
                                    }
                                }
                            }

                            if (selectedWrongItem != null) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                                    border = BorderStroke(1.dp, extra.wrong.copy(alpha = 0.6f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Text(
                                            text = "✗ Why your pick ${selectedWrongItem.letter} (${selectedWrongItem.choiceText}) is WRONG:",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = extra.wrong
                                        )
                                        Text(
                                            text = selectedWrongItem.rationale,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }

                            if (otherWrongItems.isNotEmpty()) {
                                OutlinedButton(
                                    onClick = { showAllDistractors = !showAllDistractors },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                        .testTag("toggle_wrong_rationalizations")
                                ) {
                                    Text(
                                        if (showAllDistractors) "Hide Why Other Choices Are Wrong"
                                        else "Show Why Other Choices Are Wrong (${otherWrongItems.size})"
                                    )
                                }
                                if (showAllDistractors) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Text(
                                                text = "Why other options are incorrect:",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            otherWrongItems.forEach { wrong ->
                                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text(
                                                        text = "✗ ${wrong.letter}. ${wrong.choiceText}",
                                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                    Text(
                                                        text = wrong.rationale,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Read Full Rationalization",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else {
                                        val parts = buildList {
                                            correctItem?.let {
                                                add("Correct answer is ${it.letter}, ${it.choiceText}. ${it.rationale}")
                                            }
                                            selectedWrongItem?.let {
                                                add("Your choice ${it.letter}, ${it.choiceText}, is incorrect because: ${it.rationale}")
                                            }
                                            otherWrongItems.forEach {
                                                add("Option ${it.letter}, ${it.choiceText}, is wrong because: ${it.rationale}")
                                            }
                                        }.joinToString(" ")
                                        onReadText(parts, "Detailed Rationalization")
                                    }
                                }
                            )
                        }
                    }
                }
            }

            item {
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = {
                        if (currentIndex < questions.lastIndex) {
                            currentIndex++
                        } else {
                            showResults = true
                            onFinishQuiz(score, questions.size, elapsedSeconds)
                        }
                    },
                    enabled = selectedChoice != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 54.dp)
                        .testTag("quiz_next_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(if (currentIndex < questions.lastIndex) "Next Question" else "See Results")
                    Spacer(Modifier.width(8.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
