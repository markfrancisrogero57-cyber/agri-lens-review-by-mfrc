package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.BibleVerseItem
import com.example.data.model.BoardExamPrayer
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@Composable
fun PrayersAndVersesScreen(
    prayers: List<BoardExamPrayer>,
    verses: List<BibleVerseItem>,
    initialLanguage: AppLanguage,
    initialTab: Int = 0, // 0 = Prayers, 1 = Bible Verses
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val context = LocalContext.current

    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    var displayLang by remember(initialLanguage) { mutableStateOf(initialLanguage) }
    var prayerCategory by remember { mutableStateOf("All") }
    var verseTheme by remember { mutableStateOf("All") }
    var spotlightIndex by remember { mutableIntStateOf(0) }

    val shareText: (String, String) -> Unit = { title, body ->
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, "$title\n\n$body\n\n— Shared from Agri Lens Review By MFRC")
            type = "text/plain"
        }
        runCatching { context.startActivity(Intent.createChooser(sendIntent, "Share via")) }
    }

    val spotlightVerse = verses.getOrElse(spotlightIndex % verses.size.coerceAtLeast(1)) { verses.first() }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("prayers_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Column {
                    Text(
                        text = "Prayers & Bible Verses",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Strength, peace & faith for your board exam journey",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            FilterChip(
                selected = displayLang == AppLanguage.FILIPINO,
                onClick = {
                    displayLang = if (displayLang == AppLanguage.ENGLISH) AppLanguage.FILIPINO else AppLanguage.ENGLISH
                },
                label = { Text(if (displayLang == AppLanguage.FILIPINO) "FIL" else "EN") },
                modifier = Modifier
                    .padding(end = 8.dp)
                    .heightIn(min = 48.dp)
                    .testTag("prayers_lang_toggle")
            )
        }

        PrimaryTabRow(
            selectedTabIndex = activeTab,
            modifier = Modifier
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Prayers (${prayers.size})") },
                icon = { Icon(Icons.Filled.Favorite, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier.heightIn(min = 52.dp).testTag("tab_prayers")
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Bible Verses (${verses.size})") },
                icon = { Icon(Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier.heightIn(min = 52.dp).testTag("tab_bible_verses")
            )
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Verse of the Moment Spotlight
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = extra.goldContainer,
                        border = BorderStroke(1.2.dp, extra.gold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = extra.onGoldContainer, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "WORD OF ENCOURAGEMENT",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = extra.onGoldContainer
                                    )
                                }
                                OutlinedButton(
                                    onClick = { spotlightIndex = (spotlightIndex + 1) % verses.size },
                                    modifier = Modifier.heightIn(min = 48.dp).testTag("next_verse_button")
                                ) {
                                    Icon(Icons.Filled.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Another")
                                }
                            }
                            Text(
                                text = "“${spotlightVerse.text(displayLang)}”",
                                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                                color = extra.onGoldContainer
                            )
                            Text(
                                text = "— ${spotlightVerse.reference}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = extra.onGoldContainer
                            )
                        }
                    }
                }

                if (activeTab == 0) {
                    val categories = listOf("All") + prayers.map { it.category }.distinct()
                    val filteredPrayers = if (prayerCategory == "All") prayers else prayers.filter { it.category == prayerCategory }

                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories, key = { it }) { cat ->
                                FilterChip(
                                    selected = prayerCategory == cat,
                                    onClick = { prayerCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }

                    items(filteredPrayers, key = { it.id }) { prayer ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    PillTag(
                                        text = prayer.category,
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    IconButton(
                                        onClick = { shareText(prayer.title(displayLang), prayer.body(displayLang)) },
                                        modifier = Modifier.testTag("share_prayer_${prayer.id}")
                                    ) {
                                        Icon(Icons.Filled.Share, contentDescription = "Share prayer", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Text(
                                    text = prayer.title(displayLang),
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = prayer.body(displayLang),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = if (displayLang == AppLanguage.FILIPINO) "Pakinggan ang Dasal" else "Read Prayer Aloud",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else onReadText("${prayer.title(displayLang)}. ${prayer.body(displayLang)}", prayer.title(displayLang))
                                    }
                                )
                            }
                        }
                    }
                } else {
                    val themes = listOf("All") + verses.map { it.theme }.distinct()
                    val filteredVerses = if (verseTheme == "All") verses else verses.filter { it.theme == verseTheme }

                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(themes, key = { it }) { theme ->
                                FilterChip(
                                    selected = verseTheme == theme,
                                    onClick = { verseTheme = theme },
                                    label = { Text(theme) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }

                    items(filteredVerses, key = { it.id }) { verse ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    PillTag(
                                        text = verse.theme,
                                        containerColor = extra.successContainer,
                                        contentColor = extra.onSuccessContainer
                                    )
                                    IconButton(
                                        onClick = { shareText(verse.reference, "“${verse.text(displayLang)}”\n\n${verse.reflection}") },
                                        modifier = Modifier.testTag("share_verse_${verse.id}")
                                    ) {
                                        Icon(Icons.Filled.Share, contentDescription = "Share Bible verse", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                Text(
                                    text = "“${verse.text(displayLang)}”",
                                    style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "— ${verse.reference}",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = verse.reflection,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = if (displayLang == AppLanguage.FILIPINO) "Basahin ang Talata" else "Read Verse Aloud",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else onReadText("${verse.reference}. ${verse.text(displayLang)}. ${verse.reflection}", verse.reference)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
