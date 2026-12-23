package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.data.model.WeedEntry
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WeedsGuideScreen(
    weeds: List<WeedEntry>,
    isSpeaking: Boolean,
    initialQuery: String = "",
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var query by remember(initialQuery) { mutableStateOf(initialQuery) }
    var selectedMorphology by remember { mutableStateOf("All") } // All, Grass, Sedge, Broadleaf
    var selectedLifeCycle by remember { mutableStateOf("All") }  // All, Annual, Perennial, Annual / Perennial
    var selectedHabitat by remember { mutableStateOf("All") }    // All, Upland, Lowland, Upland & Lowland
    var showIdGuide by remember { mutableStateOf(true) }

    val morphologyOptions = remember { listOf("All", "Grass", "Sedge", "Broadleaf") }
    val lifeCycleOptions = remember { listOf("All", "Annual", "Perennial", "Annual / Perennial") }
    val habitatOptions = remember { listOf("All", "Upland", "Lowland", "Upland & Lowland") }

    val filtered = remember(weeds, query, selectedMorphology, selectedLifeCycle, selectedHabitat) {
        val q = query.trim().lowercase()
        weeds.filter { w ->
            val morphOk = selectedMorphology == "All" || w.morphology == selectedMorphology
            val lifeOk = selectedLifeCycle == "All" || when (selectedLifeCycle) {
                "Annual" -> w.lifeCycle == "Annual" || w.lifeCycle == "Annual / Perennial"
                "Perennial" -> w.lifeCycle == "Perennial" || w.lifeCycle == "Annual / Perennial"
                else -> w.lifeCycle == selectedLifeCycle
            }
            val habOk = selectedHabitat == "All" || when (selectedHabitat) {
                "Upland" -> w.habitat == "Upland" || w.habitat == "Upland & Lowland"
                "Lowland" -> w.habitat == "Lowland" || w.habitat == "Upland & Lowland"
                else -> w.habitat == selectedHabitat
            }
            val qOk = q.isEmpty() ||
                w.englishName.lowercase().contains(q) ||
                w.tagalogName.lowercase().contains(q) ||
                w.localName.lowercase().contains(q) ||
                w.scientificName.lowercase().contains(q) ||
                w.family.lowercase().contains(q) ||
                w.morphology.lowercase().contains(q) ||
                w.lifeCycle.lowercase().contains(q) ||
                w.habitat.lowercase().contains(q) ||
                w.keyTraits.lowercase().contains(q) ||
                w.cropsAffected.lowercase().contains(q) ||
                w.managementTip.lowercase().contains(q)
            morphOk && lifeOk && habOk && qOk
        }
    }

    val hasActiveFilters = query.isNotBlank() ||
        selectedMorphology != "All" ||
        selectedLifeCycle != "All" ||
        selectedHabitat != "All"

    val grassCount = remember(weeds) { weeds.count { it.morphology == "Grass" } }
    val sedgeCount = remember(weeds) { weeds.count { it.morphology == "Sedge" } }
    val broadleafCount = remember(weeds) { weeds.count { it.morphology == "Broadleaf" } }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        IconButton(onClick = onBack, modifier = Modifier.testTag("weeds_back_button")) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                        Column {
                            Text(
                                text = "Weeds ID Guide",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = "Grass • Sedge • Broadleaf | Annual / Perennial | Upland / Lowland",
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
                                "Philippine Weeds Identification Guide. Remember the classic board exam rule: " +
                                    "Sedges have edges—solid triangular stems and three-ranked leaves with no ligule. " +
                                    "Grasses have hollow or flattened round stems, two-ranked leaves, and usually a ligule. " +
                                    "Broadleaves have wide leaf blades with netted or divergent veins. " +
                                    "This guide lists ${weeds.size} weeds: $grassCount grasses, $sedgeCount sedges, and $broadleafCount broadleaves, " +
                                    "classified as annual or perennial, and upland or lowland.",
                                "Weeds ID Guide"
                            )
                        }
                    )
                }
            }

            // Visual Banner Card
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = extra.subjectTints["crop_protection"] ?: MaterialTheme.colorScheme.primaryContainer,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_visual_pests_weeds),
                            contentDescription = "Illustrated reference chart of Philippine agricultural pests and weeds",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(78.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Quick Board Exam Counts",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                PillTag("$grassCount Grasses", extra.successContainer, extra.onSuccessContainer)
                                PillTag("$sedgeCount Sedges", extra.goldContainer, extra.onGoldContainer)
                                PillTag("$broadleafCount Broadleaves", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
                            }
                            Text(
                                text = "Tap any filter below to sort by type, life cycle, or habitat.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Collapsible Quick Morphology Cheat Sheet
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clickable { showIdGuide = !showIdGuide }
                                .testTag("toggle_weed_cheat_sheet"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Filled.Lightbulb,
                                    contentDescription = null,
                                    tint = extra.gold,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "How to Tell Grass, Sedge & Broadleaf Apart",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Icon(
                                imageVector = if (showIdGuide) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (showIdGuide) "Hide ID tips" else "Show ID tips",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        AnimatedVisibility(visible = showIdGuide) {
                            Column(
                                modifier = Modifier.padding(top = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                QuickIdRow(
                                    badge = "GRASS",
                                    badgeBg = extra.successContainer,
                                    badgeFg = extra.onSuccessContainer,
                                    family = "Poaceae",
                                    tip = "Hollow/round or flattened stem with swollen nodes • 2-ranked narrow leaves • parallel veins • ligule usually present (no ligule in Echinochloa!)."
                                )
                                QuickIdRow(
                                    badge = "SEDGE",
                                    badgeBg = extra.goldContainer,
                                    badgeFg = extra.onGoldContainer,
                                    family = "Cyperaceae",
                                    tip = "\"Sedges have edges\" — solid triangular (3-angled) stem • 3-ranked leaves • closed leaf sheath • NO ligule."
                                )
                                QuickIdRow(
                                    badge = "BROADLEAF",
                                    badgeBg = MaterialTheme.colorScheme.secondaryContainer,
                                    badgeFg = MaterialTheme.colorScheme.onSecondaryContainer,
                                    family = "Various families",
                                    tip = "Wide flat leaf blades • netted (reticulate) or branching veins • distinct colorful flowers • often taprooted or creeping vines."
                                )
                            }
                        }
                    }
                }
            }

            // Live Search Bar
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("weeds_search_input"),
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search weeds") },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    label = { Text("Search weed (English, Tagalog, local, scientific, crop…)") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )
            }

            // Filter Group 1: Morphology (Grass / Sedge / Broadleaf)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "1. Weed Type (Morphology)",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(morphologyOptions) { option ->
                            val count = if (option == "All") weeds.size else weeds.count { it.morphology == option }
                            FilterChip(
                                selected = selectedMorphology == option,
                                onClick = { selectedMorphology = option },
                                label = { Text("$option ($count)") },
                                leadingIcon = when (option) {
                                    "Grass" -> { { Icon(Icons.Filled.Grass, contentDescription = null, modifier = Modifier.size(16.dp)) } }
                                    "Sedge" -> { { Icon(Icons.Filled.Eco, contentDescription = null, modifier = Modifier.size(16.dp)) } }
                                    "Broadleaf" -> { { Icon(Icons.Filled.Eco, contentDescription = null, modifier = Modifier.size(16.dp)) } }
                                    else -> null
                                },
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("weed_morph_${option.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Filter Group 2: Life Cycle (Annual / Perennial)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "2. Life Cycle",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(lifeCycleOptions) { option ->
                            FilterChip(
                                selected = selectedLifeCycle == option,
                                onClick = { selectedLifeCycle = option },
                                label = { Text(option) },
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("weed_life_${option.lowercase().replace(" ", "_").replace("/", "")}")
                            )
                        }
                    }
                }
            }

            // Filter Group 3: Habitat (Upland / Lowland)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "3. Habitat / Ecosystem",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(habitatOptions) { option ->
                            FilterChip(
                                selected = selectedHabitat == option,
                                onClick = { selectedHabitat = option },
                                label = { Text(option) },
                                leadingIcon = when (option) {
                                    "Upland" -> { { Icon(Icons.Filled.Terrain, contentDescription = null, modifier = Modifier.size(16.dp)) } }
                                    "Lowland" -> { { Icon(Icons.Filled.WaterDrop, contentDescription = null, modifier = Modifier.size(16.dp)) } }
                                    else -> null
                                },
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("weed_hab_${option.lowercase().replace(" ", "_").replace("&", "and")}")
                            )
                        }
                    }
                }
            }

            // Count + Reset Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SectionHeader(
                        title = "Showing ${filtered.size} of ${weeds.size} Weeds",
                        subtitle = if (hasActiveFilters) "Filtered results" else "All major Philippine crop weeds"
                    )
                    if (hasActiveFilters) {
                        TextButton(
                            onClick = {
                                query = ""
                                selectedMorphology = "All"
                                selectedLifeCycle = "All"
                                selectedHabitat = "All"
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("weeds_reset_filters")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Reset")
                        }
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No weeds match your search and filters.",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Try clearing the search bar or choosing 'All' for type, life cycle, or habitat.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = {
                                    query = ""
                                    selectedMorphology = "All"
                                    selectedLifeCycle = "All"
                                    selectedHabitat = "All"
                                },
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Text("Show All ${weeds.size} Weeds")
                            }
                        }
                    }
                }
            } else {
                items(filtered, key = { it.id }) { weed ->
                    WeedEntryCard(
                        weed = weed,
                        isSpeaking = isSpeaking,
                        onRead = {
                            val speech = "${weed.englishName}, known in Tagalog as ${weed.tagalogName}, " +
                                "scientific name ${weed.scientificName}, family ${weed.family}. " +
                                "Type: ${weed.morphology}. Life cycle: ${weed.lifeCycle}. Habitat: ${weed.habitat}. " +
                                "Key traits: ${weed.keyTraits}. Crops affected: ${weed.cropsAffected}. " +
                                "Management: ${weed.managementTip}"
                            if (isSpeaking) onStopReading() else onReadText(speech, weed.englishName)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickIdRow(
    badge: String,
    badgeBg: androidx.compose.ui.graphics.Color,
    badgeFg: androidx.compose.ui.graphics.Color,
    family: String,
    tip: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = badgeBg.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, badgeFg.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PillTag(badge, badgeBg, badgeFg)
                Text(
                    text = "Family: $family",
                    style = MaterialTheme.typography.labelMedium.copy(fontStyle = FontStyle.Italic),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = tip,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WeedEntryCard(
    weed: WeedEntry,
    isSpeaking: Boolean,
    onRead: () -> Unit
) {
    val extra = LocalAgriColors.current

    val (morphBg, morphFg) = when (weed.morphology) {
        "Grass" -> extra.successContainer to extra.onSuccessContainer
        "Sedge" -> extra.goldContainer to extra.onGoldContainer
        else -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
    }
    val (lifeBg, lifeFg) = when (weed.lifeCycle) {
        "Perennial" -> extra.wrongContainer to extra.onWrongContainer
        "Annual" -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
    }
    val (habBg, habFg) = when (weed.habitat) {
        "Lowland" -> (extra.subjectTints["agri_extension"] ?: MaterialTheme.colorScheme.surfaceVariant) to
            (extra.subjectColors["agri_extension"] ?: MaterialTheme.colorScheme.primary)
        "Upland" -> (extra.subjectTints["soil_science"] ?: MaterialTheme.colorScheme.surfaceVariant) to
            (extra.subjectColors["soil_science"] ?: MaterialTheme.colorScheme.secondary)
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("weed_card_${weed.id}")
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // 3 Primary Classification Badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                FlowRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PillTag(weed.morphology.uppercase(), morphBg, morphFg)
                    PillTag(weed.lifeCycle, lifeBg, lifeFg)
                    PillTag(weed.habitat, habBg, habFg)
                }
                ReadAloudPill(
                    isSpeaking = isSpeaking,
                    label = "Read",
                    onClick = onRead
                )
            }

            // Scientific name highlight + Family
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = morphBg.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = weed.scientificName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontStyle = FontStyle.Italic,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Family ${weed.family}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    PillTag(
                        text = weed.englishName,
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Local & Common Names
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                WeedDetailLine("Tagalog", weed.tagalogName)
                WeedDetailLine("Local / Regional", weed.localName)
                WeedDetailLine("Propagation", weed.propagation)
            }

            // ID Traits, Crops & Management
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "ID Traits: ${weed.keyTraits}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Crops Affected: ${weed.cropsAffected}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = extra.successContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Control / IPM: ${weed.managementTip}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = extra.onSuccessContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WeedDetailLine(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}
