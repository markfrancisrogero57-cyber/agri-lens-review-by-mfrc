package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.EssentialNutrientInfo
import com.example.data.model.PlantPathogenSignItem
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlantDiagnosticsAndNutrientsScreen(
    pathogenSigns: List<PlantPathogenSignItem>,
    nutrients: List<EssentialNutrientInfo>,
    initialTab: Int = 0, // 0 = Disease Signs, 1 = Deficiency Symptoms, 2 = Nutrients & Functions
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 2)) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedPathogenGroup by remember { mutableStateOf("All") }
    var selectedLeafLocation by remember { mutableStateOf("All") }
    var selectedNutrientGroup by remember { mutableStateOf("All") }

    val pathogenGroups = remember { listOf("All", "Fungi", "Oomycete", "Bacteria", "Virus", "Nematode", "Abiotic") }
    val leafLocations = remember {
        listOf("All", "Older / Lower Leaves", "Younger / Upper Leaves", "Terminal Bud / Fruit")
    }
    val nutrientGroups = remember {
        listOf("All", "Non-Mineral", "Primary Macro", "Secondary Macro", "Micro")
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("plant_diag_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Plant Health & Nutrients",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Disease signs vs. symptoms • Deficiency guide • All 17 essential nutrients",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 3 Primary Tabs
        PrimaryTabRow(
            selectedTabIndex = activeTab,
            modifier = Modifier
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Diseases", maxLines = 1) },
                icon = { Icon(Icons.Filled.Biotech, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .testTag("plant_tab_diseases")
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Deficiency", maxLines = 1) },
                icon = { Icon(Icons.Filled.Eco, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .testTag("plant_tab_deficiency")
            )
            Tab(
                selected = activeTab == 2,
                onClick = { activeTab = 2 },
                text = { Text("Nutrients", maxLines = 1) },
                icon = { Icon(Icons.Filled.Science, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .testTag("plant_tab_nutrients")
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
                // Live Search Bar shared across all 3 tabs
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("plant_diag_search_input"),
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        placeholder = {
                            Text(
                                when (activeTab) {
                                    0 -> "Search fungi, bacteria, ooze, blast, virus, nematode..."
                                    1 -> "Search chlorosis, purple, V-shaped, older leaf, Zn..."
                                    else -> "Search nutrient (N, P, K, Fe, NO3, chlorophyll...)"
                                }
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )
                }

                when (activeTab) {
                    // ==================== TAB 0: DISEASE SIGNS & SYMPTOMS ====================
                    0 -> {
                        item {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = SubjectCardBorder(),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_plant_disease_signs),
                                        contentDescription = "Illustrated plant pathology guide comparing Fungi, Bacteria, Virus, and Nematode signs and symptoms",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .aspectRatio(16f / 9f)
                                            .clip(RoundedCornerShape(14.dp))
                                    )
                                    Text(
                                        text = "Visual Chart: Fungi • Bacteria (Ooze) • Virus (Mosaic/Bunchy Top) • Nematode (Root Galls)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                }
                            }
                        }

                        // Symptom vs Sign Rule Card
                        item {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = extra.goldContainer,
                                border = BorderStroke(1.dp, extra.gold),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = extra.onGoldContainer, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = "Board Exam Golden Rule: Symptom vs. Sign",
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = extra.onGoldContainer
                                        )
                                    }
                                    Text(
                                        text = "• SYMPTOM = The plant's visible reaction (wilting, leaf spot, yellowing, mosaic, stunting, gall).\n" +
                                            "• SIGN = The actual visible pathogen or its structure (fungal mycelium, spores, rust pustules, sclerotia, bacterial ooze, nematode females).",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.onGoldContainer
                                    )
                                }
                            }
                        }

                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(pathogenGroups) { group ->
                                    val count = if (group == "All") pathogenSigns.size else pathogenSigns.count { it.group == group }
                                    FilterChip(
                                        selected = selectedPathogenGroup == group,
                                        onClick = { selectedPathogenGroup = group },
                                        label = { Text("$group ($count)") },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    )
                                }
                            }
                        }

                        val q = searchQuery.trim().lowercase()
                        val filteredDiseases = pathogenSigns.filter { item ->
                            val grpOk = selectedPathogenGroup == "All" || item.group == selectedPathogenGroup
                            val qOk = q.isEmpty() ||
                                "${item.group} ${item.title} ${item.symptoms} ${item.signs} ${item.diagnosticCue} ${item.classicExamples} ${item.managementTip}"
                                    .lowercase()
                                    .contains(q)
                            grpOk && qOk
                        }

                        item {
                            SectionHeader(
                                title = "Pathogen Diagnosis (${filteredDiseases.size})",
                                subtitle = "Identify Fungi, Oomycetes, Bacteria, Viruses, Nematodes & Abiotic stress"
                            )
                        }

                        items(filteredDiseases, key = { it.id }) { item ->
                            PathogenCard(
                                item = item,
                                isSpeaking = isSpeaking,
                                onRead = {
                                    val text = "${item.group}: ${item.title}. Symptoms: ${item.symptoms}. " +
                                        "Signs: ${item.signs}. Diagnostic cue: ${item.diagnosticCue}. " +
                                        "Examples: ${item.classicExamples}. Management: ${item.managementTip}"
                                    if (isSpeaking) onStopReading() else onReadText(text, item.title)
                                }
                            )
                        }
                    }

                    // ==================== TAB 1: NUTRIENT DEFICIENCY SYMPTOMS ====================
                    1 -> {
                        item {
                            Surface(
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = SubjectCardBorder(),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_plant_nutrient_deficiency),
                                        contentDescription = "Illustrated chart comparing plant nutrient deficiency symptoms for Nitrogen, Phosphorus, Potassium, Magnesium, Iron, and Calcium",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .aspectRatio(16f / 9f)
                                            .clip(RoundedCornerShape(14.dp))
                                    )
                                    Text(
                                        text = "Visual Chart: N (V-shape) • P (Purple) • K (Scorched edges) • Mg (Old interveinal) • Fe (Young interveinal) • Ca (Hooked tips / BER)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                }
                            }
                        }

                        // Mobility Diagnostic Rule Card
                        item {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = extra.successContainer,
                                border = BorderStroke(1.dp, extra.success.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "Quick Diagnostic Key: Check Leaf Age FIRST!",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = extra.onSuccessContainer
                                    )
                                    Text(
                                        text = "• OLDER / LOWER LEAVES FIRST (Mobile: N, P, K, Mg, Mo, Cl)\n" +
                                            "• YOUNGER / UPPER LEAVES FIRST (Immobile/Intermediate: S, Fe, Mn, Zn, Cu, Ni)\n" +
                                            "• TERMINAL BUD & FRUIT (Strictly Immobile: Ca, B)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.onSuccessContainer
                                    )
                                }
                            }
                        }

                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(leafLocations) { loc ->
                                    FilterChip(
                                        selected = selectedLeafLocation == loc,
                                        onClick = { selectedLeafLocation = loc },
                                        label = { Text(loc) },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    )
                                }
                            }
                        }

                        val q = searchQuery.trim().lowercase()
                        val mineralNutrients = nutrients.filter { it.group != "Non-Mineral" }
                        val filteredDefs = mineralNutrients.filter { n ->
                            val locOk = selectedLeafLocation == "All" || n.symptomLocation == selectedLeafLocation
                            val qOk = q.isEmpty() ||
                                "${n.symbol} ${n.name} ${n.group} ${n.mobility} ${n.symptomLocation} ${n.deficiencySymptoms} ${n.excessOrLookAlike} ${n.commonSource}"
                                    .lowercase()
                                    .contains(q)
                            locOk && qOk
                        }

                        item {
                            SectionHeader(
                                title = "Deficiency Symptoms (${filteredDefs.size} Mineral Nutrients)",
                                subtitle = "Filtered by where symptoms show up first in the plant"
                            )
                        }

                        items(filteredDefs, key = { "def_${it.id}" }) { nut ->
                            DeficiencyCard(
                                nutrient = nut,
                                isSpeaking = isSpeaking,
                                onRead = {
                                    val text = "${nut.name}, symbol ${nut.symbol}. ${nut.mobility} nutrient. " +
                                        "Symptoms appear on ${nut.symptomLocation}. ${nut.deficiencySymptoms}. " +
                                        "Note: ${nut.excessOrLookAlike}. Common source: ${nut.commonSource}."
                                    if (isSpeaking) onStopReading() else onReadText(text, "${nut.name} Deficiency")
                                }
                            )
                        }
                    }

                    // ==================== TAB 2: ALL 17 ESSENTIAL NUTRIENTS & FUNCTIONS ====================
                    2 -> {
                        item {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = extra.goldContainer,
                                border = BorderStroke(1.dp, extra.gold),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(
                                        text = "Memory Aid: C. HOPKNS CaFe Mg (B Mn Cu Zn Cl Mo Ni)",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = extra.onGoldContainer
                                    )
                                    Text(
                                        text = "17 Essential Elements: 3 Non-Mineral (C, H, O) + 3 Primary Macro (N, P, K) + 3 Secondary Macro (Ca, Mg, S) + 8 Micro (Fe, Mn, Zn, Cu, B, Mo, Cl, Ni).",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.onGoldContainer
                                    )
                                }
                            }
                        }

                        item {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(nutrientGroups) { grp ->
                                    val count = if (grp == "All") nutrients.size else nutrients.count { it.group == grp }
                                    FilterChip(
                                        selected = selectedNutrientGroup == grp,
                                        onClick = { selectedNutrientGroup = grp },
                                        label = { Text("$grp ($count)") },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    )
                                }
                            }
                        }

                        val q = searchQuery.trim().lowercase()
                        val filteredNutrients = nutrients.filter { n ->
                            val grpOk = selectedNutrientGroup == "All" || n.group == selectedNutrientGroup
                            val qOk = q.isEmpty() ||
                                "${n.symbol} ${n.name} ${n.group} ${n.uptakeForms} ${n.functions} ${n.mobility} ${n.commonSource}"
                                    .lowercase()
                                    .contains(q)
                            grpOk && qOk
                        }

                        item {
                            SectionHeader(
                                title = "Essential Nutrients & Functions (${filteredNutrients.size})",
                                subtitle = "Plant uptake ion forms, mobility, physiological roles & sources"
                            )
                        }

                        items(filteredNutrients, key = { "nut_${it.id}" }) { nut ->
                            NutrientFunctionCard(
                                nutrient = nut,
                                isSpeaking = isSpeaking,
                                onRead = {
                                    val text = "${nut.name}, symbol ${nut.symbol}. Group: ${nut.group}. " +
                                        "Taken up as ${nut.uptakeForms}. Mobility: ${nut.mobility}. " +
                                        "Functions: ${nut.functions}. Common sources: ${nut.commonSource}."
                                    if (isSpeaking) onStopReading() else onReadText(text, nut.name)
                                }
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
private fun PathogenCard(
    item: PlantPathogenSignItem,
    isSpeaking: Boolean,
    onRead: () -> Unit
) {
    val extra = LocalAgriColors.current
    val (bg, fg) = when (item.group) {
        "Fungi" -> extra.goldContainer to extra.onGoldContainer
        "Oomycete" -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        "Bacteria" -> extra.wrongContainer to extra.onWrongContainer
        "Virus" -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        "Nematode" -> (extra.subjectTints["soil_science"] ?: MaterialTheme.colorScheme.surfaceVariant) to
            (extra.subjectColors["soil_science"] ?: MaterialTheme.colorScheme.primary)
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pathogen_card_${item.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PillTag(item.group.uppercase(), bg, fg)
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                ReadAloudPill(isSpeaking = isSpeaking, label = "Read", onClick = onRead)
            }

            InfoBlock("SYMPTOMS (Plant's Reaction)", item.symptoms, MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f), MaterialTheme.colorScheme.onSurface)
            InfoBlock("SIGNS (Visible Pathogen Structure)", item.signs, bg.copy(alpha = 0.55f), fg)
            InfoBlock("FIELD / DIAGNOSTIC TEST", item.diagnosticCue, extra.goldContainer.copy(alpha = 0.55f), extra.onGoldContainer)

            Text(
                text = "PH Examples: ${item.classicExamples}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Spread: ${item.spreadMode}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = extra.successContainer.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Management: ${item.managementTip}",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = extra.onSuccessContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
private fun DeficiencyCard(
    nutrient: EssentialNutrientInfo,
    isSpeaking: Boolean,
    onRead: () -> Unit
) {
    val extra = LocalAgriColors.current
    val isMobile = nutrient.mobility == "Mobile"
    val locBg = if (isMobile) extra.successContainer else extra.goldContainer
    val locFg = if (isMobile) extra.onSuccessContainer else extra.onGoldContainer

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("deficiency_card_${nutrient.symbol.lowercase()}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(locBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = nutrient.symbol,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = locFg
                        )
                    }
                    Column {
                        Text(
                            text = nutrient.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            PillTag(nutrient.symptomLocation, locBg, locFg)
                        }
                    }
                }
                ReadAloudPill(isSpeaking = isSpeaking, label = "Read", onClick = onRead)
            }

            InfoBlock("DEFICIENCY SYMPTOM", nutrient.deficiencySymptoms, extra.wrongContainer.copy(alpha = 0.45f), extra.onWrongContainer)
            Text(
                text = "Look-Alike / Exam Cue: ${nutrient.excessOrLookAlike}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = extra.successContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Fertilizer / Source Fix: ${nutrient.commonSource}",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = extra.onSuccessContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NutrientFunctionCard(
    nutrient: EssentialNutrientInfo,
    isSpeaking: Boolean,
    onRead: () -> Unit
) {
    val extra = LocalAgriColors.current
    val (grpBg, grpFg) = when (nutrient.group) {
        "Primary Macro" -> extra.successContainer to extra.onSuccessContainer
        "Secondary Macro" -> extra.goldContainer to extra.onGoldContainer
        "Micro" -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("nutrient_card_${nutrient.symbol.lowercase()}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(grpBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = nutrient.symbol,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = grpFg
                        )
                    }
                    Column {
                        Text(
                            text = nutrient.name,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            PillTag(nutrient.group, grpBg, grpFg)
                            PillTag(nutrient.mobility, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                ReadAloudPill(isSpeaking = isSpeaking, label = "Read", onClick = onRead)
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Uptake Form(s): ",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = nutrient.uptakeForms,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Text(
                text = "Functions: ${nutrient.functions}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Common Source: ${nutrient.commonSource}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.size(0.dp))
        }
    }
}

@Composable
private fun InfoBlock(
    label: String,
    body: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = fg
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
