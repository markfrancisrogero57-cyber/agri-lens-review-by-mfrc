package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Verified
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BloomFilter
import com.example.data.model.Subject
import com.example.data.model.TosAreaSummary
import com.example.data.model.TriviaItem
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TriviaScreen(
    subjects: List<Subject>,
    triviaItems: List<TriviaItem>,
    initialSubjectId: String,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var selectedFilter by remember(initialSubjectId) { mutableStateOf(initialSubjectId) }
    var shuffleSeed by remember { mutableIntStateOf(0) }
    var revealedIds by remember { mutableStateOf(setOf<String>()) }

    val displayItems = remember(selectedFilter, triviaItems, shuffleSeed) {
        val base = when (selectedFilter) {
            "all" -> triviaItems
            "spotlight" -> triviaItems.filter { it.isSpotlight }
            else -> triviaItems.filter { it.subjectId == selectedFilter }
        }
        if (shuffleSeed == 0) base else base.shuffled()
    }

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
                        IconButton(onClick = onBack, modifier = Modifier.testTag("trivia_back_button")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                        Column {
                            Text(
                                text = "Trending ALE Trivia",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Yearly recurring board exam favorites • Tap to reveal",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    OutlinedButton(
                        onClick = { shuffleSeed++ },
                        modifier = Modifier.heightIn(min = 48.dp).testTag("trivia_shuffle_button")
                    ) {
                        Icon(Icons.Filled.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Mix")
                    }
                }
            }

            // Animal Science Spotlight Banner
            item {
                val asColor = extra.subjectColors["animal_science"] ?: MaterialTheme.colorScheme.primary
                val asTint = extra.subjectTints["animal_science"] ?: MaterialTheme.colorScheme.primaryContainer
                val asCount = triviaItems.count { it.subjectId == "animal_science" }
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = asTint,
                    border = BorderStroke(1.5.dp, asColor.copy(alpha = 0.65f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedFilter = "animal_science" }
                        .testTag("animal_science_spotlight_banner")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.surface),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Pets, contentDescription = null, tint = asColor, modifier = Modifier.size(28.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = asColor, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "ANIMAL SCIENCE SPOTLIGHT",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = asColor
                                )
                            }
                            Text(
                                text = "$asCount Trending Every-Year Trivia Items",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Breed nicknames, meat terms, gestation, parturition, earlobe egg rules, colostrum & ASF",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedFilter == "all",
                            onClick = { selectedFilter = "all" },
                            label = { Text("All (${triviaItems.size})") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedFilter == "animal_science",
                            onClick = { selectedFilter = "animal_science" },
                            label = { Text("Animals ★ (${triviaItems.count { it.subjectId == "animal_science" }})") },
                            modifier = Modifier.heightIn(min = 48.dp).testTag("trivia_chip_animal_science")
                        )
                    }
                    items(subjects.filter { it.id != "animal_science" }, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedFilter == subject.id,
                            onClick = { selectedFilter = subject.id },
                            label = { Text("${subject.shortTitle} (${triviaItems.count { it.subjectId == subject.id }})") },
                            modifier = Modifier.heightIn(min = 48.dp)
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
                        text = "${displayItems.size} items shown",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val allRevealed = displayItems.isNotEmpty() && displayItems.all { it.id in revealedIds }
                    OutlinedButton(
                        onClick = {
                            revealedIds = if (allRevealed) {
                                revealedIds - displayItems.map { it.id }.toSet()
                            } else {
                                revealedIds + displayItems.map { it.id }
                            }
                        },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text(if (allRevealed) "Hide All" else "Reveal All")
                    }
                }
            }

            items(displayItems, key = { it.id }) { item ->
                val revealed = item.id in revealedIds
                val accent = extra.subjectColors[item.subjectId] ?: MaterialTheme.colorScheme.primary
                val tint = extra.subjectTints[item.subjectId] ?: MaterialTheme.colorScheme.primaryContainer
                val subjectShort = subjects.firstOrNull { it.id == item.subjectId }?.shortTitle ?: ""

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = if (item.isSpotlight) BorderStroke(1.5.dp, accent.copy(alpha = 0.6f)) else SubjectCardBorder(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            revealedIds = if (revealed) revealedIds - item.id else revealedIds + item.id
                        }
                        .testTag("trivia_card_${item.id}")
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
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                PillTag(subjectShort, tint, accent)
                                PillTag(
                                    text = item.frequencyLabel,
                                    containerColor = extra.goldContainer,
                                    contentColor = extra.onGoldContainer
                                )
                                if (item.tosTopic.isNotEmpty()) {
                                    PillTag(
                                        text = "TOS: ${item.tosTopic}",
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Icon(
                                imageVector = if (revealed) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (revealed) "Hide answer" else "Reveal answer",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = item.prompt,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        AnimatedVisibility(visible = revealed) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = extra.successContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = item.answer,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = extra.onSuccessContainer
                                    )
                                    Text(
                                        text = item.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.onSuccessContainer
                                    )
                                }
                            }
                        }

                        if (!revealed) {
                            Text(
                                text = "Tap card to reveal answer & explanation",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        ReadAloudPill(
                            isSpeaking = isSpeaking,
                            label = if (revealed) "Read Q & A" else "Read Question",
                            onClick = {
                                if (isSpeaking) onStopReading()
                                else {
                                    val spoken = if (revealed) {
                                        "${item.prompt}. Answer: ${item.answer}. ${item.explanation}"
                                    } else {
                                        item.prompt
                                    }
                                    onReadText(spoken, "ALE Trivia")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TosAlignmentScreen(
    tosAreas: List<TosAreaSummary>,
    difficultyTotals: Triple<Int, Int, Int>, // Easy, Moderate, Hard across 600
    bloomTotals: Map<BloomFilter, Int> = emptyMap(),
    onOpenSubject: (String) -> Unit,
    onReadText: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val (easyCount, modCount, hardCount) = difficultyTotals
    val totalQ = (easyCount + modCount + hardCount).coerceAtLeast(1)

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("tos_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text(
                            text = "PRC ALE TOS Guide",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Board Resolution No. 04, s. 2024 • Official Structure",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Passing Criteria Banner
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.Verified, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "Official Passing Standard",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Text(
                            text = "• 6 Equal Subjects × 100 items = 600 Total Items (16.67% each)\n" +
                                "• General Weighted Average needed to pass: 75%\n" +
                                "• Minimum grade per subject: No score below 50%",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        ReadAloudPill(
                            isSpeaking = false,
                            label = "Read TOS Summary",
                            onClick = {
                                onReadText(
                                    "Official Philippine Agriculturists Licensure Examination Table of Specifications. All six subjects carry equal weight of sixteen point six seven percent, with one hundred items each, totaling six hundred items. You need a seventy-five percent general average to pass, with no subject below fifty percent.",
                                    "ALE TOS Summary"
                                )
                            }
                        )
                    }
                }
            }

            // App Question Bank Difficulty & 6-Level Bloom's Taxonomy Breakdown
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Question Bank Level Scale (Difficulty)",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        DifficultyBarRow("Easy • Remembering / Recall", easyCount, totalQ, extra.success, extra.successContainer)
                        DifficultyBarRow("Moderate • Understanding / Application", modCount, totalQ, extra.gold, extra.goldContainer)
                        DifficultyBarRow("Hard • Higher-Order & Computations", hardCount, totalQ, extra.wrong, extra.wrongContainer)

                        if (bloomTotals.isNotEmpty()) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = "Revised Bloom's Taxonomy (All 6 Levels)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            val bloomColors = listOf(
                                BloomFilter.REMEMBERING to (extra.success to extra.successContainer),
                                BloomFilter.UNDERSTANDING to (MaterialTheme.colorScheme.secondary to MaterialTheme.colorScheme.secondaryContainer),
                                BloomFilter.APPLYING to (MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.primaryContainer),
                                BloomFilter.ANALYZING to (extra.gold to extra.goldContainer),
                                BloomFilter.EVALUATING to (MaterialTheme.colorScheme.tertiary to MaterialTheme.colorScheme.tertiaryContainer),
                                BloomFilter.CREATING to (extra.wrong to extra.wrongContainer)
                            )
                            bloomColors.forEach { (filter, colors) ->
                                DifficultyBarRow(
                                    label = "${filter.label} • ${filter.shortDesc}",
                                    count = bloomTotals[filter] ?: 0,
                                    total = totalQ,
                                    color = colors.first,
                                    trackColor = colors.second
                                )
                            }
                        }
                    }
                }
            }

            item {
                val totalTopics = tosAreas.sumOf { it.topics.size }
                SectionHeader(
                    title = "6 Subject Specifications ($totalTopics Official Topics)",
                    subtitle = "Exact 100-item blueprint per subject • Tap references or open review modules"
                )
            }

            items(tosAreas, key = { it.subjectId }) { area ->
                val accent = extra.subjectColors[area.subjectId] ?: MaterialTheme.colorScheme.primary
                val tint = extra.subjectTints[area.subjectId] ?: MaterialTheme.colorScheme.primaryContainer

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = area.subjectTitle,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            PillTag("${area.weightPercent}% • ${area.itemCount} Qs", tint, accent)
                        }

                        if (area.topics.isNotEmpty()) {
                            area.topics.forEach { topic ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = tint.copy(alpha = 0.45f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = topic.title,
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.weight(1f)
                                            )
                                            PillTag("${topic.itemCount} items", MaterialTheme.colorScheme.surface, accent)
                                        }
                                        LinearProgressIndicator(
                                            progress = { (topic.itemCount.toFloat() / area.itemCount.coerceAtLeast(1)).coerceIn(0f, 1f) },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(5.dp)
                                                .clip(CircleShape),
                                            color = accent,
                                            trackColor = MaterialTheme.colorScheme.surface,
                                            strokeCap = StrokeCap.Round
                                        )
                                        Text(
                                            text = topic.coverage,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        if (topic.subBreakdown.isNotEmpty()) {
                                            Text(
                                                text = topic.subBreakdown,
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                                color = accent
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            area.coreCompetencies.forEach { comp ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = accent, modifier = Modifier.size(16.dp))
                                    Text(comp, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }

                        if (area.topReferences.isNotEmpty()) {
                            var showRefs by remember { mutableStateOf(false) }
                            OutlinedButton(
                                onClick = { showRefs = !showRefs },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("tos_refs_${area.subjectId}")
                            ) {
                                Icon(
                                    imageVector = if (showRefs) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (showRefs) "Hide Top References" else "Top Board Exam References (${area.topReferences.size})")
                            }
                            if (showRefs) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        area.topReferences.forEach { ref ->
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = accent, modifier = Modifier.size(14.dp))
                                                Text(ref, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(area.bloomEasyHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                Text(area.bloomModerateHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                Text(area.bloomHardHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }

                        Button(
                            onClick = { onOpenSubject(area.subjectId) },
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Review ${area.subjectTitle}")
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DifficultyBarRow(
    label: String,
    count: Int,
    total: Int,
    color: androidx.compose.ui.graphics.Color,
    trackColor: androidx.compose.ui.graphics.Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            Text("$count items", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = color)
        }
        LinearProgressIndicator(
            progress = { count.toFloat() / total.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape),
            color = color,
            trackColor = trackColor,
            strokeCap = StrokeCap.Round
        )
    }
}
