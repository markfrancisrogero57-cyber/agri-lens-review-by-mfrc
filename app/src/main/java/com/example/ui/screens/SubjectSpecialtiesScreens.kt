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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.GestationSpeciesInfo
import com.example.data.model.MeatCutGroup
import com.example.data.model.PhilippineMoneyPlant
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@Composable
fun PhilippineMoneyPlantsScreen(
    plants: List<PhilippineMoneyPlant>,
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val csColor = extra.subjectColors["crop_science"] ?: MaterialTheme.colorScheme.primary
    val csTint = extra.subjectTints["crop_science"] ?: MaterialTheme.colorScheme.primaryContainer

    var selectedType by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val filtered = remember(plants, selectedType, searchQuery) {
        plants.filter { plant ->
            val typeOk = when (selectedType) {
                "NGC Coins" -> plant.currencyType == "NGC Coin"
                "Banknotes" -> plant.currencyType != "NGC Coin"
                else -> true
            }
            val q = searchQuery.trim().lowercase()
            val queryOk = q.isEmpty() ||
                plant.denomination.lowercase().contains(q) ||
                plant.commonName.lowercase().contains(q) ||
                plant.localName.lowercase().contains(q) ||
                plant.scientificName.lowercase().contains(q) ||
                plant.family.lowercase().contains(q) ||
                plant.meaning.lowercase().contains(q)
            typeOk && queryOk
        }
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("money_plants_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text(
                            text = "Plants on Philippine Money",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Crop Science • Scientific names, families & meanings",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Memory Ladder Banner
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = csTint,
                    border = BorderStroke(1.dp, csColor.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = csColor, modifier = Modifier.size(18.dp))
                            Text(
                                text = "Quick Memory Ladder (BSP NGC Series)",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = csColor
                            )
                        }
                        Text(
                            text = "Coins: 1¢ Mangkono • 5¢ Kapal-kapal • 25¢ Katmon • ₱1 Waling-waling • ₱5 Tayabak • ₱10 Kapa-kapa • ₱20 Nilad\n" +
                                "Polymer Bills: ₱50 Vidal's Lanutan • ₱100 Ceratocentron • ₱500 Acanthephippium • ₱1000 Sampaguita",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search denomination, plant, scientific name…") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("money_plants_search_input")
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All" to plants.size, "NGC Coins" to plants.count { it.currencyType == "NGC Coin" }, "Banknotes" to plants.count { it.currencyType != "NGC Coin" }).forEach { (label, count) ->
                        item {
                            FilterChip(
                                selected = selectedType == label,
                                onClick = { selectedType = label },
                                label = { Text("$label ($count)") },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }
                }
            }

            items(filtered, key = { it.id }) { plant ->
                val isCoin = plant.currencyType == "NGC Coin"
                val denomBg = if (isCoin) extra.goldContainer else csTint
                val denomFg = if (isCoin) extra.onGoldContainer else csColor

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("money_plant_card_${plant.id}")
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
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = denomBg,
                                    border = BorderStroke(1.dp, denomFg.copy(alpha = 0.4f))
                                ) {
                                    Text(
                                        text = plant.denomination,
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                        color = denomFg,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                                PillTag(plant.currencyType, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Icon(Icons.Filled.Eco, contentDescription = null, tint = csColor, modifier = Modifier.size(20.dp))
                        }

                        Text(
                            text = plant.commonName,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = plant.scientificName,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontStyle = FontStyle.Italic,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = csColor,
                                modifier = Modifier.weight(1f)
                            )
                            PillTag("Family ${plant.family}", csTint, csColor)
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = extra.successContainer.copy(alpha = 0.85f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(
                                    text = "Meaning & Symbolism",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = extra.onSuccessContainer
                                )
                                Text(
                                    text = plant.meaning,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onSuccessContainer
                                )
                            }
                        }

                        Text(
                            text = "Botanical Note: ${plant.botanicalNote}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Currency Feature: ${plant.pairedFaunaOrSite}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        ReadAloudPill(
                            isSpeaking = isSpeaking,
                            label = "Listen",
                            onClick = {
                                if (isSpeaking) onStopReading()
                                else onReadText(
                                    "${plant.denomination}, ${plant.currencyType}. ${plant.commonName}. Scientific name: ${plant.scientificName}, family ${plant.family}. Meaning: ${plant.meaning}. ${plant.botanicalNote}",
                                    plant.commonName
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AnimalReferenceScreen(
    gestationList: List<GestationSpeciesInfo>,
    meatCutGroups: List<MeatCutGroup>,
    initialTab: Int = 0, // 0 = Gestation & Incubation, 1 = Meat Cuts
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val asColor = extra.subjectColors["animal_science"] ?: MaterialTheme.colorScheme.primary
    val asTint = extra.subjectTints["animal_science"] ?: MaterialTheme.colorScheme.primaryContainer

    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    var gestationFilter by remember { mutableStateOf("All") }
    var meatFilter by remember { mutableStateOf("pork") }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("animal_ref_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(
                    text = "Meat Cuts & Gestation Guide",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Animal Science • High-yield board exam numbers & primal cuts",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        PrimaryTabRow(
            selectedTabIndex = activeTab,
            modifier = Modifier.widthIn(max = 760.dp).align(Alignment.CenterHorizontally)
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Gestation & Hatch") },
                icon = { Icon(Icons.Filled.Schedule, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier.heightIn(min = 52.dp).testTag("animal_tab_gestation")
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Meat Cuts") },
                icon = { Icon(Icons.Filled.Restaurant, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier.heightIn(min = 52.dp).testTag("animal_tab_meat_cuts")
            )
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            if (activeTab == 0) {
                val filtered = remember(gestationList, gestationFilter) {
                    if (gestationFilter == "All") gestationList
                    else gestationList.filter { it.category == gestationFilter }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 760.dp),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = extra.goldContainer,
                            border = BorderStroke(1.dp, extra.gold),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Board Exam Quick Recall Ladder",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = extra.onGoldContainer
                                )
                                Text(
                                    text = "Mammals (Gestation): Rabbit 31d • Swine 114d (3-3-3) • Goat/Sheep 150d • Cattle 283d • Carabao 315d • Horse 336d\n" +
                                        "Poultry (Incubation): Quail 17d • Chicken 21d • Duck/Turkey 28d • Goose 30d • Muscovy 35d",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onGoldContainer
                                )
                            }
                        }
                    }

                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("All" to gestationList.size, "Livestock" to gestationList.count { it.category == "Livestock" }, "Poultry" to gestationList.count { it.category == "Poultry" }).forEach { (label, count) ->
                                FilterChip(
                                    selected = gestationFilter == label,
                                    onClick = { gestationFilter = label },
                                    label = { Text("$label ($count)") },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }

                    items(filtered, key = { it.id }) { info ->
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
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            PillTag(info.category, asTint, asColor)
                                            PillTag("Dress: ${info.dressingPercent}", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = info.species,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = info.scientificName,
                                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                            color = asColor
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = asTint,
                                        border = BorderStroke(1.dp, asColor.copy(alpha = 0.5f))
                                    ) {
                                        Text(
                                            text = info.averageDays,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                            color = asColor,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                        )
                                    }
                                }

                                Text(info.rangeOrNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                Text("Memory Trick: ${info.memoryTrick}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.primary)
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    PillTag("Birth: ${info.parturitionTerm}", extra.successContainer, extra.onSuccessContainer)
                                    PillTag("Meat: ${info.meatTerm}", extra.goldContainer, extra.onGoldContainer)
                                }
                                Text(info.estrusOrLaying, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(info.termsSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = "Listen",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else onReadText(
                                            "${info.species}, ${info.scientificName}. Average ${if (info.category == "Poultry") "incubation" else "gestation"} is ${info.averageDays}. ${info.memoryTrick}. Birth term: ${info.parturitionTerm}. Meat term: ${info.meatTerm}. Dressing percentage: ${info.dressingPercent}.",
                                            info.species
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            } else {
                val activeGroup = meatCutGroups.firstOrNull { it.speciesId == meatFilter } ?: meatCutGroups.first()

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 760.dp),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(meatCutGroups, key = { it.speciesId }) { group ->
                                FilterChip(
                                    selected = meatFilter == group.speciesId,
                                    onClick = { meatFilter = group.speciesId },
                                    label = { Text(group.speciesName.substringBefore(" (")) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("meat_chip_${group.speciesId}")
                                )
                            }
                        }
                    }

                    // Visual Primal Cut Zone Overview Card
                    item {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = asTint,
                            border = BorderStroke(1.5.dp, asColor.copy(alpha = 0.55f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Filled.Pets, contentDescription = null, tint = asColor)
                                        Text(
                                            text = activeGroup.speciesName,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    PillTag(activeGroup.dressingBenchmark, MaterialTheme.colorScheme.surface, asColor)
                                }

                                // Illustrated Meat Cut Chart for Pork, Beef/Carabeef, and Poultry
                                val chartRes = when (activeGroup.speciesId) {
                                    "pork" -> R.drawable.img_meat_cuts_pork
                                    "beef" -> R.drawable.img_meat_cuts_beef
                                    "poultry" -> R.drawable.img_meat_cuts_poultry
                                    else -> null
                                }
                                if (chartRes != null) {
                                    Image(
                                        painter = painterResource(id = chartRes),
                                        contentDescription = "Illustrated primal cuts chart for ${activeGroup.speciesName}",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .aspectRatio(16f / 9f)
                                            .clip(RoundedCornerShape(14.dp))
                                            .testTag("meat_cut_image_${activeGroup.speciesId}")
                                    )
                                }

                                // Schematic carcass zone grid (adapts cleanly to high-contrast modes!)
                                CarcassZoneSchematic(speciesId = activeGroup.speciesId)

                                Text(
                                    text = "Meat Term: ${activeGroup.meatTerm}",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = asColor
                                )
                                Text(
                                    text = activeGroup.quickTip,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = "Read All ${activeGroup.speciesName.substringBefore(" ")} Cuts",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else {
                                            val cutSpeech = activeGroup.cuts.joinToString(". ") {
                                                "${it.name}, locally called ${it.localName}. ${it.tenderness}. Best for ${it.popularDish}"
                                            }
                                            onReadText("${activeGroup.speciesName} meat cuts. ${activeGroup.quickTip}. $cutSpeech", activeGroup.speciesName)
                                        }
                                    }
                                )
                            }
                        }
                    }

                    item {
                        SectionHeader(
                            title = "Primal & Retail Cuts (${activeGroup.cuts.size})",
                            subtitle = "English + Filipino names, tenderness & ideal cooking methods"
                        )
                    }

                    items(activeGroup.cuts, key = { "${activeGroup.speciesId}_${it.name}" }) { cut ->
                        val isTender = cut.tenderness.contains("Very Tender", ignoreCase = true) ||
                            cut.tenderness.contains("Most Tender", ignoreCase = true) ||
                            cut.tenderness.equals("Tender", ignoreCase = true) ||
                            cut.tenderness.contains("White Meat", ignoreCase = true)

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = cut.name,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "Filipino: ${cut.localName}",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                            color = asColor
                                        )
                                    }
                                    PillTag(
                                        text = cut.tenderness,
                                        containerColor = if (isTender) extra.successContainer else extra.goldContainer,
                                        contentColor = if (isTender) extra.onSuccessContainer else extra.onGoldContainer
                                    )
                                }
                                Text("Location: ${cut.zone}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Best Cooking: ${cut.bestCooking}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Popular Dishes: ${cut.popularDish}",
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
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

@Composable
private fun CarcassZoneSchematic(speciesId: String) {
    val rows = when (speciesId) {
        "pork" -> listOf(
            listOf("Shoulder\n(Kasim)" to false, "Loin\n(Lomo)" to true, "Ham / Leg\n(Pigue)" to false),
            listOf("Picnic\n(Paypay)" to false, "Ribs & Belly\n(Liempo)" to true, "Hock\n(Pata)" to false)
        )
        "beef" -> listOf(
            listOf("Chuck\n(Batok)" to false, "Rib & Short Loin\n(Lomo)" to true, "Sirloin / Round\n(Pierna)" to false),
            listOf("Brisket\n(Punta y Pecho)" to false, "Plate / Flank\n(Kamto)" to false, "Shank\n(Bulalo)" to false)
        )
        "poultry" -> listOf(
            listOf("Wing\n(Pakpak)" to false, "Breast\n(Pitso)" to true, "Thigh\n(Hita)" to true),
            listOf("Neck & Back\n(Likod)" to false, "Giblets\n(Atay/Balunan)" to false, "Drumstick\n(Binti)" to true)
        )
        else -> listOf(
            listOf("Shoulder\n(Paypay)" to false, "Rack / Loin\n(Lomo)" to true, "Leg\n(Paa)" to false),
            listOf("Breast\n(Tiyan)" to false, "Ribs\n(Tadyang)" to true, "Shank\n(Binti)" to false)
        )
    }

    val extra = LocalAgriColors.current
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "Carcass Cut Zone Map (Front → Rear)",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                row.forEach { (label, tenderHighlight) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (tenderHighlight) extra.successContainer
                                else MaterialTheme.colorScheme.surface
                            )
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (tenderHighlight) extra.onSuccessContainer else MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
        Text(
            text = "Highlighted = Prime / Tender / High-value cuts",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
