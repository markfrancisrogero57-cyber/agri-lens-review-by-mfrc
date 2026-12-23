package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.firebase.CloudSyncStatus
import com.example.data.model.AppLanguage
import com.example.data.model.Lesson
import com.example.data.model.QuizQuestion
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors
import com.example.ui.theme.ThemeContrastMode

@Composable
fun BookmarksScreen(
    favoriteLessons: List<Lesson>,
    bookmarkedQuestions: List<QuizQuestion>,
    language: AppLanguage,
    onBack: () -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onRemoveBookmarkQ: (String, String) -> Unit,
    onStartBookmarkedQuiz: () -> Unit
) {
    val extra = LocalAgriColors.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text("Saved Favorites & Bookmarks", style = MaterialTheme.typography.headlineSmall)
                }
            }

            if (bookmarkedQuestions.isNotEmpty()) {
                item {
                    Button(
                        onClick = onStartBookmarkedQuiz,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("start_bookmarked_quiz_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Quiz Bookmarked Questions (${bookmarkedQuestions.size})")
                    }
                }
            }

            item {
                SectionHeader("Favorite Lessons (${favoriteLessons.size})")
            }

            if (favoriteLessons.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "No favorite lessons saved yet. Tap the heart icon inside any lesson to keep it handy offline.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(favoriteLessons, key = { it.id }) { lesson ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenLesson(lesson.subjectId, lesson.id) }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.Favorite, contentDescription = null, tint = extra.wrong)
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(lesson.title(language), style = MaterialTheme.typography.titleMedium)
                                Text("${lesson.readMinutes} min read", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onRemoveFavorite(lesson.id) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Remove favorite")
                            }
                        }
                    }
                }
            }

            item {
                SectionHeader("Bookmarked Questions (${bookmarkedQuestions.size})")
            }

            if (bookmarkedQuestions.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "No difficult questions bookmarked yet. Tap the bookmark icon during any quiz to revisit tricky items here.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(bookmarkedQuestions, key = { it.id }) { q ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.Bookmark, contentDescription = null, tint = extra.gold)
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(q.question, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                                Spacer(Modifier.height(4.dp))
                                Text("Answer: ${q.choices.getOrElse(q.correctIndex) { "" }}", style = MaterialTheme.typography.bodySmall, color = extra.success)
                            }
                            IconButton(onClick = { onRemoveBookmarkQ(q.id, q.subjectId) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Remove bookmark")
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AccessibilitySettingsScreen(
    uiState: AgriUiState,
    onSetContrast: (ThemeContrastMode) -> Unit,
    onSetTextScale: (Float) -> Unit,
    onSetSpeechRate: (Float) -> Unit,
    onSetSpeechPitch: (Float) -> Unit,
    onSetAudioFeedback: (Boolean) -> Unit,
    onSetAutoProceed: (Int) -> Unit,
    onSetSimpleMode: (Boolean) -> Unit,
    onSetAutoRead: (Boolean) -> Unit,
    onSetLanguage: (AppLanguage) -> Unit,
    onToggleReminder: (enabled: Boolean) -> Unit,
    onTestSpeech: () -> Unit,
    onTriggerVoiceCommand: () -> Unit,
    onSyncNow: () -> Unit = {},
    onSignOut: () -> Unit = {},
    onBack: (() -> Unit)? = null
) {
    val prefs = uiState.prefs
    val extra = LocalAgriColors.current

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (onBack != null) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("a11y_back_button")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                    Column {
                        Text("PWD & Accessibility Hub", style = MaterialTheme.typography.headlineMedium)
                        Text("Inclusive tools for blind, low-vision, mobility & learning support", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            // Firebase Cloud Account & Sync Card
            item {
                val statusLabel = when (val status = uiState.cloudSyncStatus) {
                    CloudSyncStatus.Idle -> "Connected to Firebase"
                    CloudSyncStatus.Syncing -> "Syncing with Firebase…"
                    is CloudSyncStatus.Synced -> "Backed up at ${status.lastSyncedLabel}"
                    is CloudSyncStatus.Error -> "Sync paused: ${status.message}"
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CloudDone, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = uiState.signedInName.ifBlank { "Google Account" },
                                    style = MaterialTheme.typography.titleMedium
                                )
                                if (uiState.signedInEmail.isNotBlank()) {
                                    Text(
                                        text = uiState.signedInEmail,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        Text(
                            text = statusLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (uiState.cloudSyncStatus is CloudSyncStatus.Error) {
                                MaterialTheme.colorScheme.error
                            } else {
                                extra.success
                            }
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onSyncNow,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("cloud_sync_now_button")
                            ) {
                                Icon(Icons.Filled.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Sync Now")
                            }
                            OutlinedButton(
                                onClick = onSignOut,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("cloud_sign_out_button")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Sign Out")
                            }
                        }
                    }
                }
            }

            // Voice Commands Quick Action
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Mic, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(8.dp))
                            Text("Voice Commands (Hands-Free)", style = MaterialTheme.typography.titleMedium)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Say: “Open Soil Science”, “Start Mock Exam”, “Flashcards”, “Simple Mode”, “High Contrast”, or “Read Aloud”.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = onTriggerVoiceCommand,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 52.dp)
                                .testTag("voice_command_launch_button")
                        ) {
                            Icon(Icons.Filled.Mic, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("Start Voice Command")
                        }
                    }
                }
            }

            // Visual & Contrast Mode
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Contrast & Color Theme", style = MaterialTheme.typography.titleMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeContrastMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = prefs.contrastMode == mode,
                                    onClick = { onSetContrast(mode) },
                                    label = { Text(if (prefs.language == AppLanguage.FILIPINO) mode.tagalogName else mode.displayName) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("contrast_${mode.name.lowercase()}")
                                )
                            }
                        }

                        Spacer(Modifier.height(4.dp))
                        Text("Text Size (Zoom without breaking layout)", style = MaterialTheme.typography.titleMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(1.0f to "100%", 1.15f to "115%", 1.3f to "130%", 1.5f to "150%", 1.75f to "175%").forEach { (scale, lbl) ->
                                FilterChip(
                                    selected = prefs.textScaleFactor == scale,
                                    onClick = { onSetTextScale(scale) },
                                    label = { Text(lbl) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Text-to-Speech (TTS)
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(8.dp))
                            Text("Read-Aloud (TTS) Settings", style = MaterialTheme.typography.titleMedium)
                        }
                        Text("Speech Speed", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0.75f to "Slow", 1.0f to "Normal", 1.35f to "Fast").forEach { (rate, lbl) ->
                                FilterChip(
                                    selected = prefs.speechRate == rate,
                                    onClick = { onSetSpeechRate(rate) },
                                    label = { Text(lbl) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        Text("Voice Pitch", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0.8f to "Low", 1.0f to "Normal", 1.25f to "High").forEach { (pitch, lbl) ->
                                FilterChip(
                                    selected = prefs.speechPitch == pitch,
                                    onClick = { onSetSpeechPitch(pitch) },
                                    label = { Text(lbl) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        SettingSwitchRow(
                            title = "Auto-Read Lesson on Open",
                            subtitle = "Automatically read aloud when opening any lesson module",
                            checked = prefs.autoReadModule,
                            onCheckedChange = onSetAutoRead
                        )
                        SettingSwitchRow(
                            title = "Audio Tap Feedback",
                            subtitle = "Play subtle confirmation tones on selections and quiz answers",
                            checked = prefs.audioFeedbackEnabled,
                            onCheckedChange = onSetAudioFeedback
                        )
                        OutlinedButton(
                            onClick = onTestSpeech,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 50.dp)
                                .testTag("test_tts_button")
                        ) {
                            Text("Test Voice Read-Aloud")
                        }
                    }
                }
            }

            // Mobility & Learning Difficulty Support
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Mobility & Learning Support", style = MaterialTheme.typography.titleMedium)
                        SettingSwitchRow(
                            title = "Simple Mode (Easy Words)",
                            subtitle = "Default to simplified short sentences & step-by-step guides",
                            checked = prefs.simpleModeEnabled,
                            onCheckedChange = onSetSimpleMode
                        )
                        Text("Auto-Proceed Delay (Hands-Free / Switch Access)", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(0 to "Off", 3 to "3s", 5 to "5s", 8 to "8s", 12 to "12s").forEach { (sec, lbl) ->
                                FilterChip(
                                    selected = prefs.autoProceedSeconds == sec,
                                    onClick = { onSetAutoProceed(sec) },
                                    label = { Text(lbl) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Language & Study Reminder
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Language (Multi-Language)", style = MaterialTheme.typography.titleMedium)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AppLanguage.entries.forEach { lang ->
                                FilterChip(
                                    selected = prefs.language == lang,
                                    onClick = { onSetLanguage(lang) },
                                    label = { Text(lang.label) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        SettingSwitchRow(
                            title = "Daily Study Reminder (${String.format("%02d:%02d", prefs.reminderHour, prefs.reminderMinute)})",
                            subtitle = "Receive a gentle daily notification to keep your study streak going",
                            checked = prefs.reminderEnabled,
                            onCheckedChange = onToggleReminder
                        )
                    }
                }
            }

            // Screen Reader Note
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = extra.successContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "TalkBack & Switch Access Ready: Every control reserves a 48dp+ touch target, clear accessibility labels, logical focus order, and image/diagram descriptions.",
                        style = MaterialTheme.typography.bodySmall,
                        color = extra.onSuccessContainer,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .clickable { onCheckedChange(!checked) },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun MoreHubScreen(
    uiState: AgriUiState,
    onOpenFormulas: () -> Unit,
    onOpenMnemonics: () -> Unit,
    onOpenTrivia: () -> Unit,
    onOpenTos: () -> Unit,
    onOpenMoneyPlants: () -> Unit,
    onOpenBahayKubo: () -> Unit = {},
    onOpenVisualCards: () -> Unit = {},
    onOpenEssays: () -> Unit = {},
    onOpenMfrcValues: () -> Unit = {},
    onOpenSciNames: () -> Unit = {},
    onOpenTopProducers: () -> Unit = {},
    onOpenWeeds: () -> Unit = {},
    onOpenPlantDiag: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenAnimalRef: () -> Unit,
    onOpenPrayers: () -> Unit,
    onOpenExamTips: () -> Unit,
    onOpenAudioDiagrams: () -> Unit,
    onOpenCommunity: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenAuthorBio: () -> Unit,
    onOpenAccessibility: () -> Unit,
    onOpenGlossary: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("More Study Tools", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                Text("Formulas, Mnemonics, Trivia, TOS, Audio, Diagrams & PWD Tools", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item {
                HubRow(Icons.Filled.Search, "Search Everything in Agri Lens", "Find lessons, weeds, scientific names, regions, formulas & tips", onOpenSearch, "hub_global_search")
            }
            item {
                HubRow(Icons.Filled.Grass, "Weeds ID Guide (46 PH Weeds)", "Grass / Sedge / Broadleaf • Annual / Perennial • Upland / Lowland", onOpenWeeds, "hub_weeds_guide")
            }
            item {
                HubRow(Icons.Filled.Biotech, "Plant Diseases, Deficiencies & 17 Nutrients", "Visual charts: Fungi/Bacteria/Virus + N-P-K-Ca-Mg-Fe & functions", onOpenPlantDiag, "hub_plant_diag")
            }
            item {
                HubRow(Icons.Filled.Verified, "Vision, Mission & Core Values (MFRC)", "Agri Lens Review mission, vision & M-F-R-C principles", onOpenMfrcValues, "hub_mfrc_values")
            }
            item {
                HubRow(Icons.Filled.Eco, "Scientific Names (Local / Tagalog / English)", "All 6 subjects • crops, weeds, pests, diseases, soil & animals", onOpenSciNames, "hub_sci_names")
            }
            item {
                HubRow(Icons.Filled.LocationOn, "PH Top Producing Regions & Places", "Leading Luzon, Visayas & Mindanao provinces for crops & animals", onOpenTopProducers, "hub_top_producers")
            }
            item {
                HubRow(Icons.Filled.MenuBook, "Full Subject Essay Lectures", "Long-form narrative essays covering every TOS topic in all 6 subjects", onOpenEssays, "hub_essays")
            }
            item {
                HubRow(Icons.Filled.Eco, "Plants on Philippine Money", "Crop Science • Coins & polymer bills, scientific names & meanings", onOpenMoneyPlants, "hub_money_plants")
            }
            item {
                HubRow(Icons.Filled.Eco, "Bahay Kubo Plants & Song", "All 18 song plants • Tagalog, English & scientific names", onOpenBahayKubo, "hub_bahay_kubo")
            }
            item {
                HubRow(Icons.Filled.Style, "Visual ID Flashcards", "Pests & weeds, plant diseases, animal breeds, soil & fertilizers", onOpenVisualCards, "hub_visual_cards")
            }
            item {
                HubRow(Icons.Filled.Restaurant, "Meat Cuts & Gestation Periods", "Animal Science • Primal cuts map, livestock gestation & hatching", onOpenAnimalRef, "hub_animal_ref")
            }
            item {
                HubRow(Icons.Filled.Calculate, "Formula & Computation Lab", "Live calculators & equations for all 6 subjects", onOpenFormulas, "hub_formulas")
            }
            item {
                HubRow(Icons.Filled.Psychology, "Mnemonics & Memory Aids", "Acronyms & tricks (CLORPT, 3-3-3, W-R-G-B, AIETA…)", onOpenMnemonics, "hub_mnemonics")
            }
            item {
                HubRow(Icons.Filled.LocalFireDepartment, "Trending ALE Trivia", "Yearly recurring favorites • Animal Science Spotlight", onOpenTrivia, "hub_trivia")
            }
            item {
                HubRow(Icons.Filled.Verified, "PRC ALE TOS Guide", "Official equal 16.67% weights, Bloom's levels & competencies", onOpenTos, "hub_tos")
            }
            item {
                HubRow(Icons.Filled.Lightbulb, "Board Exam Tips & Tricks", "Smart answering strategies, shading rules & exam-day checklist", onOpenExamTips, "hub_exam_tips")
            }
            item {
                HubRow(Icons.Filled.Favorite, "Board Exam Prayers & Bible Verses", "Bilingual EN/FIL prayers & encouraging Scriptures for your journey", onOpenPrayers, "hub_prayers")
            }
            item {
                HubRow(Icons.Filled.Headphones, "Audio Lessons & Animated Diagrams", "Commute listening + 6 interactive visual cycles", onOpenAudioDiagrams, "hub_audio")
            }
            item {
                HubRow(Icons.Filled.MenuBook, "Agricultural Dictionary & Scientific Names", "Search terms, crops, animals, pests & diseases", onOpenGlossary, "hub_glossary")
            }
            item {
                HubRow(Icons.Filled.Forum, "Community, Q&A & Study Tips", "Offline study board, MFRC advice & motivation", onOpenCommunity, "hub_community")
            }
            item {
                HubRow(Icons.Filled.Bookmark, "Saved Favorites & Bookmarks", "${uiState.favoriteLessonIds.size} lessons • ${uiState.bookmarkedQuestionIds.size} questions", onOpenBookmarks, "hub_bookmarks")
            }
            item {
                HubRow(Icons.Filled.TrendingUp, "Score Tracker & Achievement Badges", "${uiState.badges.count { it.unlocked }}/${uiState.badges.size} badges earned", onOpenProgress, "hub_progress")
            }
            item {
                HubRow(Icons.Filled.AccessibilityNew, "PWD / Accessibility & Language", "Contrast, text zoom, TTS speed/pitch, voice commands, EN/FIL", onOpenAccessibility, "hub_a11y")
            }
            item {
                HubRow(Icons.Filled.Person, "Author Biography & Contact Channels", "Mark Francis Rogero Cosme, RAgr • MFRC Creator Studio", onOpenAuthorBio, "hub_author")
            }
            item {
                val acctLabel = if (uiState.signedInEmail.isNotBlank()) uiState.signedInEmail else uiState.signedInName.ifBlank { "Google Account" }
                HubRow(Icons.Filled.CloudDone, "Firebase Cloud Backup & Account", "Signed in as $acctLabel • Tap to sync or sign out", onOpenAccessibility, "hub_cloud_sync")
            }
        }
    }
}

@Composable
private fun HubRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            PillTag("Open", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}
