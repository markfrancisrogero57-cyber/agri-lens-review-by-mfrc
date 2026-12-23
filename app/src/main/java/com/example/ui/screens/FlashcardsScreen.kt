package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.FlashcardItem
import com.example.data.model.Subject
import com.example.data.model.VisualFlashcardItem
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun FlashcardsScreen(
    subjects: List<Subject>,
    allCardsProvider: (String?) -> List<FlashcardItem>,
    visualCards: List<VisualFlashcardItem> = emptyList(),
    initialTab: Int = 0,
    uiState: AgriUiState,
    isSpeaking: Boolean,
    onAddCustomCard: (subjectId: String, front: String, back: String, category: String) -> Unit,
    onDeleteCustomCard: (Long) -> Unit,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: (() -> Unit)? = null
) {
    val extra = LocalAgriColors.current
    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    var selectedFilter by remember { mutableStateOf("all") }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var repeatMode by remember { mutableStateOf(true) }
    var showBack by remember { mutableStateOf(false) }
    var index by remember { mutableIntStateOf(0) }
    var showAddDialog by remember { mutableStateOf(false) }

    val cards = remember(selectedFilter, uiState.customFlashcards, shuffleSeed) {
        val base = allCardsProvider(selectedFilter)
        if (shuffleSeed > 0) base.shuffled() else base
    }
    val safeIndex = if (cards.isEmpty()) 0 else index.coerceIn(0, cards.lastIndex)
    val current = cards.getOrNull(safeIndex)

    Column(modifier = Modifier.fillMaxSize()) {
        PrimaryTabRow(
            selectedTabIndex = activeTab,
            modifier = Modifier.fillMaxWidth()
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Text Cards (${cards.size})") },
                modifier = Modifier.testTag("flashcards_tab_text")
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Visual ID (${visualCards.size})") },
                modifier = Modifier.testTag("flashcards_tab_visual")
            )
        }

        if (activeTab == 1) {
            VisualFlashcardsSection(
                visualCards = visualCards,
                isSpeaking = isSpeaking,
                onReadText = onReadText,
                onStopReading = onStopReading
            )
            return@Column
        }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (onBack != null) {
                            IconButton(onClick = onBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                            }
                        }
                        Column {
                            Text("Digital Flashcards", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                            Text("Tap card to flip • ${cards.size} cards ready", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Row {
                        IconButton(
                            onClick = {
                                shuffleSeed++
                                index = 0
                                showBack = false
                            },
                            modifier = Modifier.testTag("shuffle_flashcards_button")
                        ) {
                            Icon(Icons.Filled.Shuffle, contentDescription = "Shuffle flashcards", tint = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(
                            onClick = { repeatMode = !repeatMode },
                            modifier = Modifier.testTag("repeat_flashcards_button")
                        ) {
                            Icon(
                                Icons.Filled.Repeat,
                                contentDescription = if (repeatMode) "Repeat mode on" else "Repeat mode off",
                                tint = if (repeatMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Subject Filter Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedFilter == "all",
                            onClick = {
                                selectedFilter = "all"
                                index = 0
                                showBack = false
                            },
                            label = { Text("All Subjects") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    items(subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedFilter == subject.id,
                            onClick = {
                                selectedFilter = subject.id
                                index = 0
                                showBack = false
                            },
                            label = { Text(subject.shortTitle) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }

            if (current == null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("No flashcards here yet", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(6.dp))
                            Text("Tap + Create to make your own custom study flashcard.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            } else {
                item {
                    val accent = extra.subjectColors[current.subjectId] ?: MaterialTheme.colorScheme.primary
                    val tint = extra.subjectTints[current.subjectId] ?: MaterialTheme.colorScheme.primaryContainer

                    Surface(
                        shape = RoundedCornerShape(26.dp),
                        color = if (showBack) tint else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(if (showBack) 2.dp else extra.cardBorderWidth, if (showBack) accent else extra.cardBorderColor),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 260.dp)
                            .clickable { showBack = !showBack }
                            .testTag("flashcard_surface")
                    ) {
                        AnimatedContent(
                            targetState = Pair(current.id, showBack),
                            label = "flashcard_flip"
                        ) { (_, backVisible) ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    PillTag(
                                        text = if (current.isCustom) "Custom • ${current.category}" else current.category,
                                        containerColor = tint,
                                        contentColor = accent
                                    )
                                    Text(
                                        text = "${safeIndex + 1} / ${cards.size}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(Modifier.height(34.dp))
                                Text(
                                    text = if (backVisible) "ANSWER / DEFINITION" else "TERM / CONCEPT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = if (backVisible) current.back else current.front,
                                    style = if (backVisible) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(30.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = if (backVisible) "Tap to show front" else "Tap to reveal answer",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                // Controls
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                showBack = false
                                index = if (safeIndex > 0) safeIndex - 1 else if (repeatMode) cards.lastIndex else 0
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("prev_flashcard_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Prev")
                        }
                        ReadAloudPill(
                            isSpeaking = isSpeaking,
                            label = "Listen",
                            onClick = {
                                if (isSpeaking) onStopReading()
                                else onReadText(
                                    "${current.front}. ${current.back}",
                                    "Flashcard ${safeIndex + 1}"
                                )
                            }
                        )
                        Button(
                            onClick = {
                                showBack = false
                                index = if (safeIndex < cards.lastIndex) safeIndex + 1 else if (repeatMode) 0 else cards.lastIndex
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("next_flashcard_button")
                        ) {
                            Text("Next")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                if (current.isCustom) {
                    item {
                        OutlinedButton(
                            onClick = {
                                onDeleteCustomCard(current.customDbId)
                                index = 0
                                showBack = false
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Filled.Delete, contentDescription = null, tint = extra.wrong, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Delete Custom Flashcard", color = extra.wrong)
                        }
                    }
                }
            }

            // Custom Deck List Hint
            item {
                Text(
                    text = "Custom Flashcards Created: ${uiState.customFlashcards.size} • Saved offline on your device",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
                .testTag("add_flashcard_fab"),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Create custom flashcard")
        }
    }
    }

    if (showAddDialog) {
        var frontText by remember { mutableStateOf("") }
        var backText by remember { mutableStateOf("") }
        var categoryText by remember { mutableStateOf("Definition") }
        var chosenSubject by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "crop_science") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Create Custom Flashcard") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = frontText,
                        onValueChange = { frontText = it },
                        label = { Text("Front (Term / Question)") },
                        modifier = Modifier.fillMaxWidth().testTag("custom_card_front")
                    )
                    OutlinedTextField(
                        value = backText,
                        onValueChange = { backText = it },
                        label = { Text("Back (Definition / Formula)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("custom_card_back")
                    )
                    OutlinedTextField(
                        value = categoryText,
                        onValueChange = { categoryText = it },
                        label = { Text("Category (e.g., Formula, Name)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Subject", style = MaterialTheme.typography.labelMedium)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        subjects.forEach { subj ->
                            FilterChip(
                                selected = chosenSubject == subj.id,
                                onClick = { chosenSubject = subj.id },
                                label = { Text(subj.shortTitle) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (frontText.isNotBlank() && backText.isNotBlank()) {
                            onAddCustomCard(chosenSubject, frontText, backText, categoryText)
                            showAddDialog = false
                            index = 0
                            showBack = false
                        }
                    },
                    modifier = Modifier.testTag("save_custom_card_button")
                ) {
                    Text("Save Card")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            }
        )
    }
}
