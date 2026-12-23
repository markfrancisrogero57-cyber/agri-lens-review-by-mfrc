package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AgriRepository
import com.example.data.model.AppLanguage
import com.example.ui.components.PillTag
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

private data class GlobalSearchResult(
    val id: String,
    val category: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val italicSubtitle: Boolean = false,
    val icon: ImageVector,
    val spokenText: String,
    val onOpen: () -> Unit
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GlobalSearchScreen(
    repository: AgriRepository,
    language: AppLanguage,
    initialQuery: String = "",
    onOpenSubject: (String) -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    onOpenWeeds: (query: String) -> Unit,
    onOpenPlantDiag: (initialTab: Int) -> Unit = {},
    onOpenSciNames: (subjectId: String) -> Unit,
    onOpenTopProducers: () -> Unit,
    onOpenFormulas: (subjectId: String) -> Unit,
    onOpenMnemonics: (subjectId: String) -> Unit,
    onOpenTrivia: (subjectId: String) -> Unit,
    onOpenGlossary: (query: String) -> Unit,
    onOpenBahayKubo: () -> Unit,
    onOpenPrayers: (initialTab: Int) -> Unit,
    onOpenExamTips: () -> Unit,
    onReadText: (String, String) -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var query by remember(initialQuery) { mutableStateOf(initialQuery) }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = remember {
        listOf("All", "Diseases", "Nutrients", "Weeds", "Lessons", "Sci Names", "Regions", "Glossary", "Formulas", "Trivia", "Other")
    }
    val suggestions = remember {
        listOf("fungi", "bacteria ooze", "chlorosis", "nitrogen", "sedge", "mutha", "perennial", "lowland", "upland", "Oryza", "urea", "gestation", "Central Luzon", "prayer")
    }

    val allResults = remember(query, language, repository) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) emptyList()
        else buildList {
            // 1. Weeds
            repository.weeds.forEach { w ->
                val haystack = "${w.englishName} ${w.tagalogName} ${w.localName} ${w.scientificName} ${w.family} ${w.morphology} ${w.lifeCycle} ${w.habitat} ${w.keyTraits} ${w.cropsAffected}".lowercase()
                if (haystack.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "weed_${w.id}",
                            category = "Weeds",
                            title = "${w.englishName} (${w.tagalogName})",
                            subtitle = "${w.scientificName} • ${w.morphology} • ${w.lifeCycle} • ${w.habitat}",
                            badge = "${w.morphology} • ${w.habitat}",
                            italicSubtitle = true,
                            icon = Icons.Filled.Grass,
                            spokenText = "${w.englishName}, ${w.scientificName}. ${w.morphology}, ${w.lifeCycle}, ${w.habitat}. ${w.keyTraits}",
                            onOpen = { onOpenWeeds(w.scientificName) }
                        )
                    )
                }
            }

            // 1b. Plant Disease Signs & Symptoms
            repository.pathogenSigns.forEach { d ->
                val haystack = "${d.group} ${d.title} ${d.symptoms} ${d.signs} ${d.diagnosticCue} ${d.classicExamples}".lowercase()
                if (haystack.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "path_${d.id}",
                            category = "Diseases",
                            title = "${d.group}: ${d.title}",
                            subtitle = "Signs: ${d.signs}",
                            badge = d.group,
                            icon = Icons.Filled.Biotech,
                            spokenText = "${d.group}, ${d.title}. Symptoms: ${d.symptoms}. Signs: ${d.signs}.",
                            onOpen = { onOpenPlantDiag(0) }
                        )
                    )
                }
            }

            // 1c. Essential Plant Nutrients & Deficiency Symptoms
            repository.essentialNutrients.forEach { n ->
                val haystack = "${n.symbol} ${n.name} ${n.group} ${n.uptakeForms} ${n.mobility} ${n.symptomLocation} ${n.functions} ${n.deficiencySymptoms}".lowercase()
                if (haystack.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "nut_${n.id}",
                            category = "Nutrients",
                            title = "${n.name} (${n.symbol}) — ${n.group}",
                            subtitle = "${n.uptakeForms} • ${n.symptomLocation} • ${n.functions}",
                            badge = n.symbol,
                            icon = Icons.Filled.Eco,
                            spokenText = "${n.name}, ${n.symbol}. Uptake: ${n.uptakeForms}. Functions: ${n.functions}. Deficiency: ${n.deficiencySymptoms}",
                            onOpen = { onOpenPlantDiag(1) }
                        )
                    )
                }
            }

            // 2. Subjects
            repository.subjects.forEach { s ->
                val hay = "${s.titleEn} ${s.titleFil} ${s.descriptionEn} ${s.shortTitle}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "subj_${s.id}",
                            category = "Lessons",
                            title = s.title(language),
                            subtitle = s.description(language),
                            badge = "${s.weightLabel} Subject",
                            icon = Icons.Filled.MenuBook,
                            spokenText = "${s.title(language)}. ${s.description(language)}",
                            onOpen = { onOpenSubject(s.id) }
                        )
                    )
                }
            }

            // 3. Lessons
            repository.allLessons.forEach { l ->
                val shortNote = l.shortNotes(language)
                val hay = "${l.titleEn} ${l.titleFil} ${l.tosTopic} $shortNote ${l.keyTerms.joinToString(" ")}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "lesson_${l.id}",
                            category = "Lessons",
                            title = l.title(language),
                            subtitle = l.tosTopic.ifEmpty { shortNote },
                            badge = "Lesson",
                            icon = Icons.Filled.MenuBook,
                            spokenText = "${l.title(language)}. $shortNote",
                            onOpen = { onOpenLesson(l.subjectId, l.id) }
                        )
                    )
                }
            }

            // 4. Extended Scientific Names (4-name directory)
            repository.extendedScientificNames.forEach { n ->
                val hay = "${n.englishName} ${n.tagalogName} ${n.localName} ${n.scientificName} ${n.category} ${n.familyOrGroup} ${n.note}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "sciname_${n.id}",
                            category = "Sci Names",
                            title = "${n.englishName} • ${n.tagalogName}",
                            subtitle = "${n.scientificName} • Local: ${n.localName}",
                            badge = n.category,
                            italicSubtitle = true,
                            icon = Icons.Filled.Eco,
                            spokenText = "${n.englishName}, Tagalog ${n.tagalogName}, local ${n.localName}, scientific name ${n.scientificName}. ${n.note}",
                            onOpen = { onOpenSciNames(n.subjectId) }
                        )
                    )
                }
            }

            // 5. Top Producing Regions
            repository.topProducers.forEach { r ->
                val hay = "${r.commodity} ${r.scientificName} ${r.type} ${r.islandGroup} ${r.topRegions} ${r.keyProvincesOrPlaces} ${r.aleNote}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "region_${r.id}",
                            category = "Regions",
                            title = "${r.commodity} — Top PH Regions",
                            subtitle = "${r.topRegions} (${r.keyProvincesOrPlaces})",
                            badge = "${r.type} • ${r.islandGroup}",
                            icon = Icons.Filled.LocationOn,
                            spokenText = "${r.commodity}. Top regions: ${r.topRegions}. Key places: ${r.keyProvincesOrPlaces}. ${r.aleNote}",
                            onOpen = onOpenTopProducers
                        )
                    )
                }
            }

            // 6. Glossary
            repository.glossaryTerms.forEach { g ->
                val defText = if (language == AppLanguage.FILIPINO) g.definitionFil else g.definition
                val hay = "${g.term} ${g.definition} ${g.definitionFil}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "gloss_${g.id}",
                            category = "Glossary",
                            title = g.term,
                            subtitle = defText,
                            badge = "Dictionary",
                            icon = Icons.Filled.MenuBook,
                            spokenText = "${g.term}. $defText",
                            onOpen = { onOpenGlossary(g.term) }
                        )
                    )
                }
            }

            // 7. Formulas
            repository.formulas.forEach { f ->
                val hay = "${f.title} ${f.equation} ${f.variables} ${f.workedExample} ${f.examTip}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "form_${f.id}",
                            category = "Formulas",
                            title = f.title,
                            subtitle = f.equation,
                            badge = "Formula",
                            icon = Icons.Filled.Calculate,
                            spokenText = "${f.title}. Formula: ${f.equation}. ${f.variables}",
                            onOpen = { onOpenFormulas(f.subjectId) }
                        )
                    )
                }
            }

            // 8. Mnemonics
            repository.mnemonics.forEach { m ->
                val breakdownText = m.breakdown.joinToString(", ") { "${it.first}: ${it.second}" }
                val hay = "${m.acronym} ${m.title} $breakdownText ${m.memoryTip}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "mnem_${m.id}",
                            category = "Other",
                            title = "${m.acronym} — ${m.title}",
                            subtitle = m.memoryTip.ifEmpty { breakdownText },
                            badge = "Mnemonic",
                            icon = Icons.Filled.Psychology,
                            spokenText = "${m.title}. ${m.acronym}. $breakdownText",
                            onOpen = { onOpenMnemonics(m.subjectId) }
                        )
                    )
                }
            }

            // 9. Trivia
            repository.triviaItems.forEach { t ->
                val hay = "${t.prompt} ${t.answer} ${t.explanation} ${t.tosTopic}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "triv_${t.id}",
                            category = "Trivia",
                            title = t.answer,
                            subtitle = t.prompt,
                            badge = "Trivia",
                            icon = Icons.Filled.LocalFireDepartment,
                            spokenText = "${t.prompt} Answer: ${t.answer}. ${t.explanation}",
                            onOpen = { onOpenTrivia(t.subjectId) }
                        )
                    )
                }
            }

            // 10. Bahay Kubo
            repository.bahayKuboPlants.forEach { b ->
                val hay = "${b.tagalogName} ${b.englishName} ${b.scientificName} ${b.family} ${b.aleFact}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "bk_${b.id}",
                            category = "Other",
                            title = "${b.tagalogName} / ${b.englishName}",
                            subtitle = "${b.scientificName} • ${b.family}",
                            badge = "Bahay Kubo",
                            italicSubtitle = true,
                            icon = Icons.Filled.Eco,
                            spokenText = "${b.tagalogName}, ${b.englishName}, scientific name ${b.scientificName}. ${b.aleFact}",
                            onOpen = onOpenBahayKubo
                        )
                    )
                }
            }

            // 11. Prayers, Verses & Exam Tips
            repository.prayers.forEach { p ->
                val hay = "${p.titleEn} ${p.titleFil} ${p.category} ${p.bodyEn}".lowercase()
                if (hay.contains(q) || q == "prayer" || q == "dasal") {
                    add(
                        GlobalSearchResult(
                            id = "pray_${p.id}",
                            category = "Other",
                            title = p.title(language),
                            subtitle = p.body(language),
                            badge = "Prayer",
                            icon = Icons.Filled.Favorite,
                            spokenText = "${p.title(language)}. ${p.body(language)}",
                            onOpen = { onOpenPrayers(0) }
                        )
                    )
                }
            }
            repository.examTipsAndTricks.forEach { tip ->
                val hay = "${tip.title} ${tip.category} ${tip.detail}".lowercase()
                if (hay.contains(q)) {
                    add(
                        GlobalSearchResult(
                            id = "tip_${tip.id}",
                            category = "Other",
                            title = tip.title,
                            subtitle = tip.detail,
                            badge = "Exam Tip",
                            icon = Icons.Filled.Lightbulb,
                            spokenText = "${tip.title}. ${tip.detail}",
                            onOpen = onOpenExamTips
                        )
                    )
                }
            }
        }
    }

    val filtered = remember(allResults, selectedCategory) {
        if (selectedCategory == "All") allResults
        else allResults.filter { it.category == selectedCategory }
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
                    IconButton(onClick = onBack, modifier = Modifier.testTag("global_search_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column {
                        Text(
                            text = "Search Agri Lens",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Search lessons, weeds, scientific names, regions, formulas & tips",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("global_search_input"),
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    placeholder = { Text("Try: sedge, mutha, perennial, lowland, Oryza, urea…") },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp)
                )
            }

            if (query.isBlank()) {
                item {
                    SectionHeader(
                        title = "Quick Searches",
                        subtitle = "Tap any topic to jump right in"
                    )
                    Spacer(Modifier.size(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        suggestions.forEach { term ->
                            SuggestionChip(
                                onClick = { query = term },
                                label = { Text(term) },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }
                }
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = extra.goldContainer.copy(alpha = 0.5f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenWeeds("") }
                            .testTag("search_open_weeds_shortcut")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Filled.Grass, contentDescription = null, tint = extra.onGoldContainer, modifier = Modifier.size(26.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Browse Full Weeds ID Guide",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = extra.onGoldContainer
                                )
                                Text(
                                    text = "${repository.weeds.size} Philippine weeds — Grass / Sedge / Broadleaf, Annual / Perennial, Upland / Lowland",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.onGoldContainer
                                )
                            }
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Open Weeds ID Guide", tint = extra.onGoldContainer)
                        }
                    }
                }
            } else {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories) { cat ->
                            val count = if (cat == "All") allResults.size else allResults.count { it.category == cat }
                            if (cat == "All" || count > 0) {
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text("$cat ($count)") },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                }

                item {
                    SectionHeader(
                        title = "${filtered.size} Result${if (filtered.size == 1) "" else "s"} for \"$query\"",
                        subtitle = "Tap any item to open it directly"
                    )
                }

                if (filtered.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "No matches found for \"$query\". Try simpler keywords like 'grass', 'sedge', 'rice', 'soil', or 'swine'.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(filtered.take(80), key = { it.id }) { item ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = SubjectCardBorder(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(onClick = item.onOpen)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    PillTag(
                                        text = item.badge,
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = item.subtitle,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontStyle = if (item.italicSubtitle) FontStyle.Italic else FontStyle.Normal
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                IconButton(onClick = { onReadText(item.spokenText, item.title) }) {
                                    Icon(
                                        imageVector = Icons.Filled.VolumeUp,
                                        contentDescription = "Read ${item.title} aloud",
                                        tint = MaterialTheme.colorScheme.primary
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
