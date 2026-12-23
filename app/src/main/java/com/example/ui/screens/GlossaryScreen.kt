package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.GlossaryTerm
import com.example.data.model.ScientificNameEntry
import com.example.ui.components.PillTag
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@Composable
fun GlossaryScreen(
    terms: List<GlossaryTerm>,
    scientificNames: List<ScientificNameEntry>,
    language: AppLanguage,
    initialQuery: String = "",
    onReadText: (String, String) -> Unit,
    onBack: (() -> Unit)? = null
) {
    val extra = LocalAgriColors.current
    var query by remember(initialQuery) { mutableStateOf(initialQuery) }
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Dictionary, 1 = Scientific Names
    var sciFilter by remember { mutableStateOf("All") }

    val filteredTerms = remember(terms, query) {
        if (query.isBlank()) terms
        else terms.filter {
            it.term.contains(query, ignoreCase = true) ||
                it.definition.contains(query, ignoreCase = true) ||
                it.definitionFil.contains(query, ignoreCase = true)
        }
    }

    val filteredSci = remember(scientificNames, query, sciFilter) {
        scientificNames.filter { entry ->
            (sciFilter == "All" || entry.category == sciFilter) &&
                (query.isBlank() ||
                    entry.commonName.contains(query, ignoreCase = true) ||
                    entry.scientificName.contains(query, ignoreCase = true) ||
                    entry.familyOrGroup.contains(query, ignoreCase = true))
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                    Column {
                        Text(
                            text = if (language == AppLanguage.FILIPINO) "Diksiyonaryo at Scientific Names" else "Dictionary & Glossary",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text("Search agricultural terms, crops, animals, pests & diseases", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search term or scientific name…") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("glossary_search_input")
                )
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        label = { Text("Dictionary (${filteredTerms.size})") },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                    FilterChip(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        label = { Text("Scientific Names (${filteredSci.size})") },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            if (selectedTab == 1) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(listOf("All", "Crop", "Animal", "Pest", "Disease")) { cat ->
                            FilterChip(
                                selected = sciFilter == cat,
                                onClick = { sciFilter = cat },
                                label = { Text(cat) },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }
                }
                items(filteredSci, key = { it.id }) { entry ->
                    val badgeColors = when (entry.category) {
                        "Crop" -> extra.subjectTints["crop_science"] to extra.subjectColors["crop_science"]
                        "Animal" -> extra.subjectTints["animal_science"] to extra.subjectColors["animal_science"]
                        "Pest" -> extra.subjectTints["crop_protection"] to extra.subjectColors["crop_protection"]
                        else -> extra.wrongContainer to extra.wrong
                    }
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    PillTag(
                                        text = entry.category,
                                        containerColor = badgeColors.first ?: MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = badgeColors.second ?: MaterialTheme.colorScheme.primary
                                    )
                                    Text(entry.familyOrGroup, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Spacer(Modifier.height(6.dp))
                                Text(entry.commonName, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                                Text(
                                    text = entry.scientificName,
                                    style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(entry.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = {
                                onReadText("${entry.commonName}, scientific name ${entry.scientificName}. ${entry.note}", entry.commonName)
                            }) {
                                Icon(Icons.Filled.VolumeUp, contentDescription = "Read ${entry.commonName} aloud", tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            } else {
                items(filteredTerms, key = { it.id }) { item ->
                    val def = if (language == AppLanguage.FILIPINO) item.definitionFil else item.definition
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = SubjectCardBorder(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.term, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(4.dp))
                                Text(def, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            }
                            IconButton(onClick = { onReadText("${item.term}. $def", item.term) }) {
                                Icon(Icons.Filled.VolumeUp, contentDescription = "Read definition of ${item.term}", tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}
