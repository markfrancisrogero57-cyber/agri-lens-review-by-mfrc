package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BahayKuboPlant
import com.example.data.seed.BahayKuboAndVisualsData
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BahayKuboScreen(
    plants: List<BahayKuboPlant>,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onOpenVisualFlashcards: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val cropAccent = extra.subjectColors["crop_science"] ?: MaterialTheme.colorScheme.primary
    val cropTint = extra.subjectTints["crop_science"] ?: MaterialTheme.colorScheme.primaryContainer

    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var showLyrics by remember { mutableStateOf(true) }
    var useScientificLyrics by remember { mutableStateOf(true) }

    val categories = remember(plants) {
        listOf("All") + plants.map { it.category }.distinct()
    }
    val filtered = remember(plants, query, selectedCategory) {
        val q = query.trim().lowercase()
        plants.filter { plant ->
            val catOk = selectedCategory == "All" || plant.category == selectedCategory
            val qOk = q.isEmpty() ||
                plant.tagalogName.lowercase().contains(q) ||
                plant.englishName.lowercase().contains(q) ||
                plant.scientificName.lowercase().contains(q) ||
                plant.family.lowercase().contains(q) ||
                plant.ediblePart.lowercase().contains(q)
            catOk && qOk
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("bahay_kubo_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bahay Kubo Plants & Song",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "All 18 plants • Tagalog, English & scientific names",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Hero Artwork
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, cropAccent.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = R.drawable.img_visual_bahay_kubo),
                            contentDescription = "Philippine Bahay Kubo garden surrounded by traditional vegetables",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "18 Iconic Philippine Crops",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "6 Fabaceae • 4 Cucurbits • 2 Solanaceae • 2 Brassicaceae • 2 Alliums • Zingiberaceae • Pedaliaceae",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(
                                onClick = onOpenVisualFlashcards,
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("bahay_kubo_visual_cards_btn")
                            ) {
                                Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Visual Quiz")
                            }
                        }
                    }
                }
            }

            // Song Lyrics Card
            item {
                val activeLyrics = if (useScientificLyrics) {
                    BahayKuboAndVisualsData.BAHAY_KUBO_SCIENTIFIC_LYRICS
                } else {
                    BahayKuboAndVisualsData.BAHAY_KUBO_LYRICS
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = cropTint,
                    border = BorderStroke(1.dp, cropAccent.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.MusicNote, contentDescription = null, tint = cropAccent)
                                Text(
                                    text = if (useScientificLyrics) "Scientific-Name Song Lyrics" else "Traditional Tagalog Lyrics",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = "Read",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else onReadText(
                                            activeLyrics,
                                            if (useScientificLyrics) "Bahay Kubo Scientific Song" else "Bahay Kubo Song"
                                        )
                                    }
                                )
                                IconButton(onClick = { showLyrics = !showLyrics }) {
                                    Icon(
                                        imageVector = if (showLyrics) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                        contentDescription = if (showLyrics) "Collapse lyrics" else "Expand lyrics"
                                    )
                                }
                            }
                        }
                        AnimatedVisibility(visible = showLyrics) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FilterChip(
                                        selected = useScientificLyrics,
                                        onClick = { useScientificLyrics = true },
                                        label = { Text("Scientific Names") },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("bahay_kubo_lyrics_scientific")
                                    )
                                    FilterChip(
                                        selected = !useScientificLyrics,
                                        onClick = { useScientificLyrics = false },
                                        label = { Text("Tagalog Original") },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("bahay_kubo_lyrics_tagalog")
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = activeLyrics,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontStyle = FontStyle.Italic,
                                            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.18f
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Search + Category Filter
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search Tagalog, English, scientific name or family...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search plants") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bahay_kubo_search_input")
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories, key = { it }) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }

            item {
                SectionHeader(
                    title = "Plant Directory (${filtered.size} / ${plants.size})",
                    subtitle = "Tap Listen to practice pronouncing every scientific name aloud"
                )
            }

            items(filtered, key = { it.id }) { plant ->
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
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
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(cropTint),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${plant.order}",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = cropAccent
                                    )
                                }
                                Column {
                                    Text(
                                        text = plant.tagalogName,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = plant.englishName,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Listen",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else onReadText(
                                        "${plant.tagalogName}. English name: ${plant.englishName}. Scientific name: ${plant.scientificName}. Family: ${plant.family}. Edible part: ${plant.ediblePart}. Board exam tip: ${plant.aleFact}",
                                        plant.tagalogName
                                    )
                                }
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = cropTint,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.Eco, contentDescription = null, tint = cropAccent, modifier = Modifier.size(18.dp))
                                Text(
                                    text = plant.scientificName,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontStyle = FontStyle.Italic,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = cropAccent
                                )
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            PillTag(plant.family, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                            PillTag(plant.category, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        Text(
                            text = "Edible part: ${plant.ediblePart}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = extra.goldContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    Icons.Filled.Lightbulb,
                                    contentDescription = "ALE note",
                                    tint = extra.onGoldContainer,
                                    modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                )
                                Text(
                                    text = plant.aleFact,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onGoldContainer
                                )
                            }
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = onOpenVisualFlashcards,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp)
                ) {
                    Icon(Icons.Filled.Style, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Practice Visual ID Flashcards")
                }
            }
        }
    }
}
