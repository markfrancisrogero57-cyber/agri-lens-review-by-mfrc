package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.Lesson
import com.example.data.model.Subject
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonReaderScreen(
    subject: Subject,
    lesson: Lesson,
    prevLessonId: String?,
    nextLessonId: String?,
    uiState: AgriUiState,
    isSpeaking: Boolean,
    onBack: () -> Unit,
    onNavigateLesson: (String) -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleComplete: () -> Unit,
    onToggleLanguage: () -> Unit,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit
) {
    val lang = uiState.prefs.language
    val extra = LocalAgriColors.current
    val isFav = lesson.id in uiState.favoriteLessonIds
    val isDone = lesson.id in uiState.completedLessonIds

    // Mode tabs: 0 = Short, 1 = Simple ("Very Simple"), 2 = Step-by-Step, 3 = Full Lecture
    var selectedTab by remember(lesson.id, uiState.prefs.simpleModeEnabled) {
        mutableIntStateOf(if (uiState.prefs.simpleModeEnabled) 1 else 0)
    }

    // Auto-read lesson on open when user enabled autoReadModule
    LaunchedEffect(lesson.id, uiState.prefs.autoReadModule) {
        if (uiState.prefs.autoReadModule) {
            val content = if (uiState.prefs.simpleModeEnabled) lesson.simpleNotes(lang) else lesson.shortNotes(lang)
            onReadText("${lesson.title(lang)}. $content", lesson.title(lang))
        }
    }

    // Auto-proceed timer for mobility accessibility
    val autoSec = uiState.prefs.autoProceedSeconds
    var autoProgress by remember(lesson.id, autoSec) { mutableFloatStateOf(0f) }
    LaunchedEffect(lesson.id, autoSec, nextLessonId) {
        if (autoSec > 0 && nextLessonId != null) {
            val totalMs = autoSec * 1000L
            val stepMs = 100L
            var elapsed = 0L
            while (elapsed < totalMs) {
                delay(stepMs)
                elapsed += stepMs
                autoProgress = elapsed.toFloat() / totalMs
            }
            onNavigateLesson(nextLessonId)
        }
    }

    fun currentReadableText(): String = when (selectedTab) {
        0 -> lesson.shortNotes(lang)
        1 -> lesson.simpleNotes(lang)
        2 -> lesson.stepByStepGuide.joinToString(". ")
        else -> lesson.detailedLecture
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar controls
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("lesson_back_button")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to subject")
                        }
                        PillTag(
                            text = subject.shortTitle,
                            containerColor = extra.subjectTints[subject.id] ?: MaterialTheme.colorScheme.primaryContainer,
                            contentColor = extra.subjectColors[subject.id] ?: MaterialTheme.colorScheme.primary
                        )
                    }
                    Row {
                        IconButton(onClick = onToggleLanguage, modifier = Modifier.testTag("lesson_lang_toggle")) {
                            Icon(Icons.Filled.Translate, contentDescription = "Switch English and Filipino")
                        }
                        IconButton(onClick = onToggleFavorite, modifier = Modifier.testTag("lesson_fav_button")) {
                            Icon(
                                imageVector = if (isFav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = if (isFav) "Remove favorite" else "Save favorite",
                                tint = if (isFav) extra.wrong else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                if (lesson.tosTopic.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    PillTag(
                        text = "TOS: ${lesson.tosTopic}",
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (autoSec > 0 && nextLessonId != null) {
                item {
                    Column {
                        Text(
                            text = "Auto-proceeding to next lesson in ${autoSec}s…",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { autoProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(CircleShape)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Lesson ${lesson.order} • ${lesson.readMinutes} min",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = lesson.title(lang),
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ReadAloudPill(
                        isSpeaking = isSpeaking,
                        label = if (lang == AppLanguage.FILIPINO) "Basahin" else "Read Aloud",
                        onClick = {
                            if (isSpeaking) onStopReading()
                            else onReadText("${lesson.title(lang)}. ${currentReadableText()}", lesson.title(lang))
                        }
                    )
                    OutlinedButton(
                        onClick = onToggleComplete,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("mark_lesson_done_button")
                    ) {
                        Icon(
                            Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = if (isDone) extra.success else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isDone) "Completed" else "Mark Done")
                    }
                }
            }

            // Reading Mode Selector
            item {
                val tabs = listOf("Short Notes", "Simple Mode", "Step-by-Step", "Full Lecture")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    tabs.forEachIndexed { idx, label ->
                        FilterChip(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            label = { Text(label) },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("lesson_tab_$idx")
                        )
                    }
                }
            }

            // Content Surface
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AnimatedContent(
                        targetState = selectedTab,
                        label = "lesson_content_tab"
                    ) { tab ->
                        Column(modifier = Modifier.padding(18.dp)) {
                            when (tab) {
                                0 -> {
                                    Text("Quick Summary", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.height(10.dp))
                                    Text(lesson.shortNotes(lang), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                                }
                                1 -> {
                                    PillTag(
                                        text = "Very Simple Mode • Basic Words",
                                        containerColor = extra.goldContainer,
                                        contentColor = extra.onGoldContainer
                                    )
                                    Spacer(Modifier.height(12.dp))
                                    Text(lesson.simpleNotes(lang), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                                }
                                2 -> {
                                    Text("Step-by-Step Guide", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.height(12.dp))
                                    lesson.stepByStepGuide.forEachIndexed { i, step ->
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                            border = BorderStroke(1.dp, extra.cardBorderColor),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 5.dp)
                                        ) {
                                            Text(
                                                text = step,
                                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.padding(14.dp)
                                            )
                                        }
                                    }
                                }
                                else -> {
                                    Text("Full Detailed Lecture", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.height(10.dp))
                                    Text(lesson.detailedLecture, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }
                    }
                }
            }

            // Key Terms
            item {
                Text("Key Terms to Remember", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    lesson.keyTerms.forEach { term ->
                        PillTag(
                            text = term,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Large Prev / Next navigation buttons
            item {
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { prevLessonId?.let(onNavigateLesson) },
                        enabled = prevLessonId != null,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("prev_lesson_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Previous")
                    }
                    Button(
                        onClick = { nextLessonId?.let(onNavigateLesson) ?: onBack() },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("next_lesson_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(if (nextLessonId != null) "Next Lesson" else "Finish Module")
                        Spacer(Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}
