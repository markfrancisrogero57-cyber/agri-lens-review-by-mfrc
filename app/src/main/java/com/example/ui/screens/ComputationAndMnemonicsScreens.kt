package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.model.FormulaItem
import com.example.data.model.MnemonicItem
import com.example.data.model.Subject
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors
import java.util.Locale

private fun fmt(value: Double, decimals: Int = 2): String =
    String.format(Locale.US, "%.${decimals}f", value)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ComputationLabScreen(
    subjects: List<Subject>,
    formulas: List<FormulaItem>,
    initialSubjectId: String,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var selectedSubjectId by remember(initialSubjectId) {
        mutableStateOf(
            if (initialSubjectId == "all" || subjects.any { it.id == initialSubjectId }) initialSubjectId
            else "crop_science"
        )
    }

    val activeCalcSubjectId = if (selectedSubjectId == "all") "soil_science" else selectedSubjectId
    val filteredFormulas = remember(selectedSubjectId, formulas) {
        if (selectedSubjectId == "all") formulas
        else formulas.filter { it.subjectId == selectedSubjectId }
    }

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
                    IconButton(onClick = onBack, modifier = Modifier.testTag("formulas_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text(
                            text = "Formula & Computation Lab",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Live calculators & high-yield formulas for all 6 ALE areas",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedSubjectId == "all",
                            onClick = { selectedSubjectId = "all" },
                            label = { Text("All (6 Areas)") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    items(subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedSubjectId == subject.id,
                            onClick = { selectedSubjectId = subject.id },
                            label = { Text(subject.shortTitle) },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("formula_chip_${subject.id}")
                        )
                    }
                }
            }

            item {
                InteractiveCalculatorCard(
                    subjectId = activeCalcSubjectId,
                    subjectTitle = subjects.firstOrNull { it.id == activeCalcSubjectId }?.shortTitle ?: "Soils",
                    onReadResult = { text -> onReadText(text, "Calculator Result") }
                )
            }

            item {
                SectionHeader(
                    title = "Formula Reference (${filteredFormulas.size})",
                    subtitle = "Tap Listen to hear equations & worked board-exam examples aloud"
                )
            }

            items(filteredFormulas, key = { it.id }) { formula ->
                val accent = extra.subjectColors[formula.subjectId] ?: MaterialTheme.colorScheme.primary
                val tint = extra.subjectTints[formula.subjectId] ?: MaterialTheme.colorScheme.primaryContainer
                val subjectShort = subjects.firstOrNull { it.id == formula.subjectId }?.shortTitle ?: ""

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
                            PillTag(subjectShort, tint, accent)
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Listen",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else onReadText(
                                        "${formula.title}. Equation: ${formula.equation}. ${formula.variables}. Example: ${formula.workedExample}. Tip: ${formula.examTip}",
                                        formula.title
                                    )
                                }
                            )
                        }
                        Text(
                            text = formula.title,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = tint,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = formula.equation,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = accent,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Text(
                            text = formula.variables,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Worked Example",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = formula.workedExample,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(
                                Icons.Filled.Lightbulb,
                                contentDescription = "Exam tip",
                                tint = extra.gold,
                                modifier = Modifier.size(16.dp).padding(top = 2.dp)
                            )
                            Text(
                                text = formula.examTip,
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InteractiveCalculatorCard(
    subjectId: String,
    subjectTitle: String,
    onReadResult: (String) -> Unit
) {
    val extra = LocalAgriColors.current
    val accent = extra.subjectColors[subjectId] ?: MaterialTheme.colorScheme.primary
    val tint = extra.subjectTints[subjectId] ?: MaterialTheme.colorScheme.primaryContainer

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("live_calculator_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(tint),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Calculate, contentDescription = null, tint = accent)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Interactive $subjectTitle Calculator",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Edit numbers below to compute live board-exam answers",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            when (subjectId) {
                "crop_science" -> CropScienceCalculator(onReadResult)
                "soil_science" -> ExpandedSoilScienceCalculator(onReadResult)
                "crop_protection" -> ExpandedCropProtectionCalculator(onReadResult)
                "animal_science" -> ExpandedAnimalScienceCalculator(onReadResult)
                "agri_economics" -> ExpandedAgriEconomicsCalculator(onReadResult)
                else -> AgriExtensionCalculator(onReadResult)
            }
        }
    }
}

@Composable
private fun CalcNumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { next ->
            if (next.isEmpty() || next.matches(Regex("""^\d*\.?\d*$"""))) onValueChange(next)
        },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier
    )
}

@Composable
private fun CalcResultBox(
    headline: String,
    detail: String,
    onReadResult: (String) -> Unit
) {
    val extra = LocalAgriColors.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = extra.successContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = headline,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = extra.onSuccessContainer
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall,
                color = extra.onSuccessContainer
            )
            Spacer(Modifier.height(4.dp))
            ReadAloudPill(
                isSpeaking = false,
                label = "Read Result",
                onClick = { onReadResult("$headline. $detail") }
            )
        }
    }
}

@Composable
private fun CropScienceCalculator(onReadResult: (String) -> Unit) {
    var recRate by remember { mutableStateOf("40") }
    var germPct by remember { mutableStateOf("80") }
    var rowM by remember { mutableStateOf("10") }
    var hillM by remember { mutableStateOf("10") }

    val adjRate = if ((germPct.toDoubleOrNull() ?: 0.0) > 0.0) {
        (recRate.toDoubleOrNull() ?: 0.0) / ((germPct.toDoubleOrNull() ?: 100.0) / 100.0)
    } else 0.0
    val spacingArea = (rowM.toDoubleOrNull() ?: 0.0) * (hillM.toDoubleOrNull() ?: 0.0)
    val population = if (spacingArea > 0.0) 10000.0 / spacingArea else 0.0
    val triPop = population * 1.155

    Text("1) Adjusted Seeding Rate", style = MaterialTheme.typography.labelLarge)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CalcNumberField("Rec. Rate (kg/ha)", recRate, { recRate = it }, Modifier.weight(1f))
        CalcNumberField("Germination (%)", germPct, { germPct = it }, Modifier.weight(1f))
    }
    Text("2) Plant Population (per hectare)", style = MaterialTheme.typography.labelLarge)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CalcNumberField("Row Spacing (m)", rowM, { rowM = it }, Modifier.weight(1f))
        CalcNumberField("Plant Spacing (m)", hillM, { hillM = it }, Modifier.weight(1f))
    }
    CalcResultBox(
        headline = "Seed: ${fmt(adjRate)} kg/ha  •  ${fmt(population, 0)} plants/ha",
        detail = "Triangular/hexagonal layout fits ~${fmt(triPop, 0)} plants/ha (+15.5%).",
        onReadResult = onReadResult
    )
}


@Composable
private fun AgriExtensionCalculator(onReadResult: (String) -> Unit) {
    var totalFarmers by remember { mutableStateOf("200") }
    var adopters by remember { mutableStateOf("65") }

    val total = totalFarmers.toDoubleOrNull() ?: 0.0
    val adoptRate = if (total > 0.0) ((adopters.toDoubleOrNull() ?: 0.0) / total) * 100.0 else 0.0
    val innov = total * 0.025
    val earlyAd = total * 0.135
    val earlyMaj = total * 0.34
    val lateMaj = total * 0.34
    val laggards = total * 0.16

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CalcNumberField("Target Farmers", totalFarmers, { totalFarmers = it }, Modifier.weight(1f))
        CalcNumberField("Adopters", adopters, { adopters = it }, Modifier.weight(1f))
    }
    CalcResultBox(
        headline = "Adoption Rate: ${fmt(adoptRate, 1)}%",
        detail = "Rogers' curve: Innov ${fmt(innov, 0)} • Early Ad ${fmt(earlyAd, 0)} • Early Maj ${fmt(earlyMaj, 0)} • Late Maj ${fmt(lateMaj, 0)} • Laggards ${fmt(laggards, 0)}.",
        onReadResult = onReadResult
    )
}

@Composable
fun MnemonicsScreen(
    subjects: List<Subject>,
    mnemonics: List<MnemonicItem>,
    initialSubjectId: String,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var selectedSubjectId by remember(initialSubjectId) { mutableStateOf(initialSubjectId) }

    val filtered = remember(selectedSubjectId, mnemonics) {
        if (selectedSubjectId == "all") mnemonics
        else mnemonics.filter { it.subjectId == selectedSubjectId }
    }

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
                    IconButton(onClick = onBack, modifier = Modifier.testTag("mnemonics_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text(
                            text = "Mnemonics & Memory Aids",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "${mnemonics.size} high-yield acronyms & shortcuts across all 6 subjects",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedSubjectId == "all",
                            onClick = { selectedSubjectId = "all" },
                            label = { Text("All (${mnemonics.size})") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    items(subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedSubjectId == subject.id,
                            onClick = { selectedSubjectId = subject.id },
                            label = { Text(subject.titleEn) },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("mnemonic_chip_${subject.id}")
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { item ->
                val accent = extra.subjectColors[item.subjectId] ?: MaterialTheme.colorScheme.primary
                val tint = extra.subjectTints[item.subjectId] ?: MaterialTheme.colorScheme.primaryContainer
                val subjectFullName = subjects.firstOrNull { it.id == item.subjectId }?.titleEn
                    ?: item.subjectId.replace('_', ' ').replaceFirstChar { it.uppercase() }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            PillTag(subjectFullName, tint, accent)
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Listen",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else {
                                        val details = item.breakdown.joinToString(". ") { "${it.first}: ${it.second}" }
                                        onReadText("${item.acronym}. ${item.title}. $details. Memory tip: ${item.memoryTip}", item.acronym)
                                    }
                                }
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = tint,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Filled.Psychology, contentDescription = null, tint = accent, modifier = Modifier.size(28.dp))
                                Column {
                                    Text(
                                        text = item.acronym,
                                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = accent
                                    )
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        item.breakdown.forEachIndexed { idx, (key, meaning) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = accent.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = key,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = accent,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = meaning,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f).padding(top = 2.dp)
                                )
                            }
                            if (idx < item.breakdown.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = extra.goldContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = extra.onGoldContainer, modifier = Modifier.size(18.dp))
                                Text(
                                    text = item.memoryTip,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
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
