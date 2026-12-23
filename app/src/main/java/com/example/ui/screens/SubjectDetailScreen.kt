package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BloomFilter
import com.example.data.model.DifficultyFilter
import com.example.data.model.Lesson
import com.example.data.model.Subject
import com.example.data.model.TosAreaSummary
import com.example.ui.AgriUiState
import com.example.ui.components.AnimatedDiagramCard
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.components.SubjectIconBadge
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SubjectDetailScreen(
    subject: Subject,
    lessons: List<Lesson>,
    difficultyCounts: Map<DifficultyFilter, Int>,
    bloomCounts: Map<BloomFilter, Int> = emptyMap(),
    tosSpec: TosAreaSummary? = null,
    countMatching: (DifficultyFilter, BloomFilter) -> Int = { d, _ -> difficultyCounts[d] ?: 100 },
    uiState: AgriUiState,
    isSpeaking: Boolean,
    onBack: () -> Unit,
    onOpenLesson: (String) -> Unit,
    onStartQuiz: (timed: Boolean, count: Int, difficulty: DifficultyFilter, bloomLevel: BloomFilter) -> Unit,
    onOpenFormulas: () -> Unit,
    onOpenMnemonics: () -> Unit,
    onOpenTrivia: () -> Unit,
    onOpenMoneyPlants: () -> Unit = {},
    onOpenBahayKubo: () -> Unit = {},
    onOpenEssay: () -> Unit = {},
    onOpenSciNames: () -> Unit = {},
    onOpenTopProducers: () -> Unit = {},
    onOpenWeeds: () -> Unit = {},
    onOpenPlantDiag: (initialTab: Int) -> Unit = {},
    onOpenAnimalRef: (initialTab: Int) -> Unit = {},
    onToggleFavorite: (String) -> Unit,
    onExportPdf: () -> Unit,
    onSharePdf: () -> Unit,
    onReadModule: () -> Unit,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit
) {
    val lang = uiState.prefs.language
    val extra = LocalAgriColors.current
    val accent = extra.subjectColors[subject.id] ?: MaterialTheme.colorScheme.primary
    val tint = extra.subjectTints[subject.id] ?: MaterialTheme.colorScheme.primaryContainer
    val savedPdf = uiState.downloadedPdfs[subject.id]
    val isExporting = uiState.isExportingPdfSubjectId == subject.id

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
                    IconButton(onClick = onBack, modifier = Modifier.testTag("subject_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text(
                        text = "Review Module",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = tint,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            SubjectIconBadge(subject.iconName, subject.id, sizeDp = 56)
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                PillTag(
                                    text = "${subject.weightLabel} • ${subject.tosItems} Qs • TOS Aligned",
                                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                    contentColor = accent
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = subject.title(lang),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = subject.description(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Auto-Read All",
                                onClick = { if (isSpeaking) onStopReading() else onReadModule() },
                                modifier = Modifier.weight(1f)
                            )
                            if (savedPdf == null) {
                                OutlinedButton(
                                    onClick = onExportPdf,
                                    enabled = !isExporting,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("download_pdf_button")
                                ) {
                                    if (isExporting) {
                                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                    } else {
                                        Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    }
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (isExporting) "Saving…" else "Save PDF")
                                }
                            } else {
                                OutlinedButton(
                                    onClick = onSharePdf,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("share_pdf_button")
                                ) {
                                    Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Open PDF")
                                }
                            }
                        }
                        if (savedPdf != null) {
                            Spacer(Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Saved offline (${(savedPdf.fileSizeBytes / 1024).coerceAtLeast(1)} KB)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extra.success
                                )
                                IconButton(onClick = onSharePdf) {
                                    Icon(Icons.Filled.Share, contentDescription = "Share offline PDF", tint = accent)
                                }
                            }
                        }
                    }
                }
            }

            // Quick Subject Study Tools: Formulas, Mnemonics, Trivia
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenFormulas,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("subject_formulas_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.Calculate, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Formulas", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onOpenMnemonics,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("subject_mnemonics_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.Psychology, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Mnemonics", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onOpenTrivia,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("subject_trivia_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Trivia", maxLines = 1)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenSciNames,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("subject_sci_names_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.Eco, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Names (Local/Sci)", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onOpenTopProducers,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("subject_top_producers_button"),
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        Icon(Icons.Filled.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Top PH Regions", maxLines = 1)
                    }
                }
            }

            // Subject-Specific Featured Guide Cards
            if (subject.id == "crop_science") {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = extra.goldContainer,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, extra.gold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenMoneyPlants)
                            .testTag("open_money_plants_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Eco,
                                contentDescription = null,
                                tint = extra.onGoldContainer,
                                modifier = Modifier.size(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Plants on Philippine Money",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = extra.onGoldContainer
                                )
                                Text(
                                    text = "BSP Coins & Polymer Bills: scientific names, plant families & meanings",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onGoldContainer
                                )
                            }
                            PillTag("12 Plants", MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.primary)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = tint,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenBahayKubo)
                            .testTag("open_bahay_kubo_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Eco,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Bahay Kubo Plants & Song",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Song lyrics + Tagalog, English & scientific names of all 18 crops",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            PillTag("18 Crops", MaterialTheme.colorScheme.surface, accent)
                        }
                    }
                }
            }

            if (subject.id == "animal_science") {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = tint,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Animal Science Reference Guides",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onOpenAnimalRef(0) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 50.dp)
                                        .testTag("open_gestation_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Gestation", maxLines = 1)
                                }
                                OutlinedButton(
                                    onClick = { onOpenAnimalRef(1) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 50.dp)
                                        .testTag("open_meat_cuts_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.Restaurant, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Meat Cuts", maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }

            if (subject.id == "crop_protection") {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = tint,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenWeeds)
                            .testTag("open_weeds_guide_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Grass,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Weeds ID Guide (Grass / Sedge / Broadleaf)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Search & filter by morphology, Annual/Perennial, and Upland/Lowland habitat",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            PillTag("46 Weeds", MaterialTheme.colorScheme.surface, accent)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = extra.goldContainer,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, extra.gold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenPlantDiag(0) }
                            .testTag("open_disease_signs_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Biotech,
                                contentDescription = null,
                                tint = extra.onGoldContainer,
                                modifier = Modifier.size(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Disease Signs vs. Symptoms Chart",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = extra.onGoldContainer
                                )
                                Text(
                                    text = "Visual chart & tests for Fungi, Oomycetes, Bacteria, Virus & Nematodes",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onGoldContainer
                                )
                            }
                            PillTag("Visual", MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }

            if (subject.id == "soil_science") {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = tint,
                        border = androidx.compose.foundation.BorderStroke(1.2.dp, accent.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenPlantDiag(1) }
                            .testTag("open_nutrients_guide_card")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Science,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(30.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Plant Nutrients & Deficiency Guide",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Visual deficiency leaf chart + all 17 essential elements, ions & functions",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            PillTag("17 Elements", MaterialTheme.colorScheme.surface, accent)
                        }
                    }
                }
            }

            // Quiz Actions with Difficulty Level Scale + 6-Level Bloom's Taxonomy + Length Picker
            item {
                var selectedDifficulty by remember { mutableStateOf(DifficultyFilter.ALL) }
                var selectedBloom by remember { mutableStateOf(BloomFilter.ALL) }
                val availableForSelection = remember(selectedDifficulty, selectedBloom, countMatching) {
                    countMatching(selectedDifficulty, selectedBloom)
                }
                var selectedCount by remember(selectedDifficulty, selectedBloom) {
                    mutableIntStateOf(availableForSelection.coerceAtMost(100))
                }
                val effectiveCount = if (availableForSelection == 0) 0
                else selectedCount.coerceAtMost(availableForSelection).coerceAtLeast(1)

                val lengthChoices = buildList {
                    listOf(10, 15, 25, 50).forEach { if (it < availableForSelection) add(it) }
                    if (availableForSelection > 0) add(availableForSelection)
                }.distinct()

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "TOS Practice Quiz Bank",
                                style = MaterialTheme.typography.titleMedium
                            )
                            PillTag(
                                text = "$availableForSelection Items",
                                containerColor = tint,
                                contentColor = accent
                            )
                        }

                        Text(
                            text = "Question Difficulty Scale",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            DifficultyFilter.entries.forEach { level ->
                                val countForLevel = difficultyCounts[level] ?: 0
                                androidx.compose.material3.FilterChip(
                                    selected = selectedDifficulty == level,
                                    onClick = { selectedDifficulty = level },
                                    label = { Text("${level.label} ($countForLevel)") },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("difficulty_chip_${level.name.lowercase()}")
                                )
                            }
                        }

                        Text(
                            text = "Bloom's Taxonomy Level",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            BloomFilter.entries.forEach { bloom ->
                                val bCount = bloomCounts[bloom] ?: 0
                                androidx.compose.material3.FilterChip(
                                    selected = selectedBloom == bloom,
                                    onClick = { selectedBloom = bloom },
                                    label = { Text("${bloom.label} ($bCount)") },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("bloom_chip_${bloom.name.lowercase()}")
                                )
                            }
                        }

                        if (availableForSelection == 0) {
                            Text(
                                text = "No items match that exact Difficulty + Bloom's pair. Tap 'All Levels' or 'All Bloom's' to widen.",
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.wrong
                            )
                        } else {
                            Text(
                                text = "Number of Questions",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                lengthChoices.forEach { count ->
                                    androidx.compose.material3.FilterChip(
                                        selected = effectiveCount == count,
                                        onClick = { selectedCount = count },
                                        label = { Text(if (count == availableForSelection) "All $count" else "$count") },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onStartQuiz(false, effectiveCount, selectedDifficulty, selectedBloom) },
                                enabled = availableForSelection > 0,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 52.dp)
                                    .testTag("start_subject_quiz_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Quiz ($effectiveCount)")
                            }
                            OutlinedButton(
                                onClick = { onStartQuiz(true, effectiveCount, selectedDifficulty, selectedBloom) },
                                enabled = availableForSelection > 0,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 52.dp)
                                    .testTag("start_timed_quiz_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Filled.Timer, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Timed ($effectiveCount)")
                            }
                        }
                    }
                }
            }

            // Official TOS Topic Allocation Breakdown for this Subject
            if (tosSpec != null && tosSpec.topics.isNotEmpty()) {
                item {
                    var showTopics by remember { mutableStateOf(false) }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .clickable { showTopics = !showTopics }
                                    .testTag("toggle_subject_tos_topics"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(Icons.Filled.Verified, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                                    Column {
                                        Text(
                                            text = "Official TOS Topics (${tosSpec.topics.size})",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${tosSpec.weightPercent}% • ${tosSpec.itemCount} items total • Tap to ${if (showTopics) "hide" else "expand"}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = if (showTopics) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                    contentDescription = if (showTopics) "Collapse TOS topics" else "Expand TOS topics",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (showTopics) {
                                tosSpec.topics.forEach { topic ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = tint.copy(alpha = 0.55f),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(3.dp)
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
                            }
                        }
                    }
                }
            }

            // Full Essay Lecture Card
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = tint,
                    border = androidx.compose.foundation.BorderStroke(1.3.dp, accent.copy(alpha = 0.65f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenEssay)
                        .testTag("open_subject_essay_card")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(30.dp)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Full Essay Lecture (${subject.shortTitle})",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Long-form narrative essay covering every official TOS topic • TTS & Share",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        PillTag("Read Essay", MaterialTheme.colorScheme.surface, accent)
                    }
                }
            }

            // Sub-topic Lessons
            item {
                SectionHeader(
                    title = "Sub-Topic Lessons (${lessons.size})",
                    subtitle = "Short notes, simple mode, step-by-step & full lectures"
                )
            }

            items(lessons, key = { it.id }) { lesson ->
                val isFav = lesson.id in uiState.favoriteLessonIds
                val isDone = lesson.id in uiState.completedLessonIds

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenLesson(lesson.id) }
                        .testTag("lesson_card_${lesson.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    if (isDone) extra.successContainer else tint,
                                    RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isDone) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Completed", tint = extra.success, modifier = Modifier.size(22.dp))
                            } else {
                                Text(
                                    text = "${lesson.order}",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = accent
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${lesson.readMinutes} min read • ${lesson.stepByStepGuide.size} steps",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (lesson.tosTopic.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                PillTag(
                                    text = "TOS: ${lesson.tosTopic}",
                                    containerColor = tint,
                                    contentColor = accent
                                )
                            }
                        }
                        IconButton(
                            onClick = { onToggleFavorite(lesson.id) },
                            modifier = Modifier.testTag("fav_lesson_${lesson.id}")
                        ) {
                            Icon(
                                imageVector = if (isFav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = if (isFav) "Remove from favorites" else "Save to favorites",
                                tint = if (isFav) extra.wrong else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Animated Diagram Embedded
            item {
                Spacer(Modifier.height(4.dp))
                AnimatedDiagramCard(
                    diagramId = subject.diagramId,
                    onReadAloud = { text -> onReadText(text, "${subject.shortTitle} Diagram") }
                )
            }
        }
    }
}
