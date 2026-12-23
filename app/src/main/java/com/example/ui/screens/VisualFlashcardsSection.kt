package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.VisualFlashcardItem
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.theme.LocalAgriColors

@DrawableRes
private fun resolveVisualDrawable(key: String): Int = when (key) {
    "img_visual_pests_weeds" -> R.drawable.img_visual_pests_weeds
    "img_visual_plant_diseases" -> R.drawable.img_visual_plant_diseases
    "img_visual_animal_breeds" -> R.drawable.img_visual_animal_breeds
    "img_visual_soil_fertilizer" -> R.drawable.img_visual_soil_fertilizer
    "img_visual_bahay_kubo" -> R.drawable.img_visual_bahay_kubo
    else -> R.drawable.img_visual_pests_weeds
}

private fun subjectIdForCategory(category: String): String = when (category) {
    "Pests & Weeds" -> "crop_protection"
    "Plant Diseases" -> "crop_protection"
    "Animal Breeds" -> "animal_science"
    "Soil & Fertilizers" -> "soil_science"
    "Bahay Kubo" -> "crop_science"
    else -> "crop_science"
}

@Composable
fun VisualFlashcardsSection(
    visualCards: List<VisualFlashcardItem>,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit
) {
    val extra = LocalAgriColors.current
    var selectedCategory by remember { mutableStateOf("All") }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var index by remember { mutableIntStateOf(0) }
    var showBack by remember { mutableStateOf(false) }

    val categories = remember(visualCards) {
        listOf("All") + visualCards.map { it.category }.distinct()
    }
    val cards = remember(visualCards, selectedCategory, shuffleSeed) {
        val base = if (selectedCategory == "All") visualCards
        else visualCards.filter { it.category == selectedCategory }
        if (shuffleSeed > 0) base.shuffled() else base
    }
    val safeIndex = if (cards.isEmpty()) 0 else index.coerceIn(0, cards.lastIndex)
    val current = cards.getOrNull(safeIndex)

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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Visual ID Flashcards",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Study the panel indicator, then tap card to reveal • ${cards.size} cards",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = {
                            shuffleSeed++
                            index = 0
                            showBack = false
                        },
                        modifier = Modifier.testTag("shuffle_visual_cards_button")
                    ) {
                        Icon(
                            Icons.Filled.Shuffle,
                            contentDescription = "Shuffle visual flashcards",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Category Filter Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories, key = { it }) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = {
                                selectedCategory = cat
                                index = 0
                                showBack = false
                            },
                            label = { Text(cat) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }

            if (current != null) {
                item {
                    val subjId = subjectIdForCategory(current.category)
                    val accent = extra.subjectColors[subjId] ?: MaterialTheme.colorScheme.primary
                    val tint = extra.subjectTints[subjId] ?: MaterialTheme.colorScheme.primaryContainer
                    val isWidePlate = current.drawableKey == "img_visual_bahay_kubo"

                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = if (showBack) tint else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (showBack) 2.dp else extra.cardBorderWidth,
                            color = if (showBack) accent else extra.cardBorderColor
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showBack = !showBack }
                            .testTag("visual_flashcard_surface")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Top Badges
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                PillTag(current.category, tint, accent)
                                PillTag(
                                    text = current.panelBadge,
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }

                            // Crisp Scientific Plate Image
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                            ) {
                                Image(
                                    painter = painterResource(id = resolveVisualDrawable(current.drawableKey)),
                                    contentDescription = "${current.category} reference illustration — ${current.panelBadge}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(if (isWidePlate) 16f / 9f else 4f / 3f)
                                )
                            }

                            // Animated Front / Back Answer Section
                            AnimatedContent(
                                targetState = Pair(current.id, showBack),
                                label = "visual_card_flip"
                            ) { (_, backVisible) ->
                                if (!backVisible) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 6.dp, vertical = 6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "IDENTIFY THIS (${safeIndex + 1} / ${cards.size})",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = accent
                                        )
                                        Text(
                                            text = current.frontPrompt,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                Icons.Filled.SwapHoriz,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp),
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Spacer(Modifier.width(6.dp))
                                            Text(
                                                text = "Tap card to reveal name & traits",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                } else {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 6.dp, vertical = 4.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "ANSWER (${safeIndex + 1} / ${cards.size})",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = accent
                                        )
                                        Text(
                                            text = current.answerTitle,
                                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = current.scientificName,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontStyle = FontStyle.Italic,
                                                fontWeight = FontWeight.SemiBold
                                            ),
                                            color = accent
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = MaterialTheme.colorScheme.surface,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                current.keyTraits.forEach { trait ->
                                                    Row(
                                                        verticalAlignment = Alignment.Top,
                                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                    ) {
                                                        Icon(
                                                            Icons.Filled.CheckCircle,
                                                            contentDescription = null,
                                                            tint = extra.success,
                                                            modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                                        )
                                                        Text(
                                                            text = trait,
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = MaterialTheme.colorScheme.onSurface
                                                        )
                                                    }
                                                }
                                            }
                                        }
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
                                                    contentDescription = "ALE tip",
                                                    tint = extra.onGoldContainer,
                                                    modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                                )
                                                Text(
                                                    text = current.aleTip,
                                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                                    color = extra.onGoldContainer
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Navigation Controls
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                showBack = false
                                index = if (safeIndex > 0) safeIndex - 1 else cards.lastIndex
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("visual_prev_button")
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
                                else {
                                    val traitsText = current.keyTraits.joinToString(". ")
                                    onReadText(
                                        "${current.frontPrompt}. Answer: ${current.answerTitle}. Scientific name: ${current.scientificName}. Key traits: $traitsText. Tip: ${current.aleTip}",
                                        current.answerTitle
                                    )
                                }
                            }
                        )
                        Button(
                            onClick = {
                                showBack = false
                                index = if (safeIndex < cards.lastIndex) safeIndex + 1 else 0
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 52.dp)
                                .testTag("visual_next_button")
                        ) {
                            Text("Next")
                            Spacer(Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}
