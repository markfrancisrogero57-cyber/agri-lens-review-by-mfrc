package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.ExtendedScientificName
import com.example.data.model.Subject
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScientificNamesDirectoryScreen(
    subjects: List<Subject>,
    entries: List<ExtendedScientificName>,
    initialSubjectId: String = "all",
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    var query by remember { mutableStateOf("") }
    var selectedSubjectId by remember(initialSubjectId) { mutableStateOf(initialSubjectId) }
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = remember(entries) {
        listOf("All") + entries.map { it.category }.distinct()
    }

    val filtered = remember(entries, query, selectedSubjectId, selectedCategory) {
        val q = query.trim().lowercase()
        entries.filter { item ->
            val subjOk = selectedSubjectId == "all" || item.subjectId == selectedSubjectId
            val catOk = selectedCategory == "All" || item.category == selectedCategory
            val qOk = q.isEmpty() ||
                item.englishName.lowercase().contains(q) ||
                item.tagalogName.lowercase().contains(q) ||
                item.localName.lowercase().contains(q) ||
                item.scientificName.lowercase().contains(q) ||
                item.familyOrGroup.lowercase().contains(q)
            subjOk && catOk && qOk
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
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("sci_names_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Scientific Names Directory",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "English • Tagalog • Local/Regional • Scientific (${entries.size} entries)",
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
                    placeholder = { Text("Search English, Tagalog, Bisaya/Waray/Ilk or scientific name…") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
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
                        .testTag("sci_names_search_input")
                )
            }

            // Subject Filter Chips (All 6 Major Subjects)
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedSubjectId == "all",
                            onClick = { selectedSubjectId = "all" },
                            label = { Text("All 6 Subjects") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    items(subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedSubjectId == subject.id,
                            onClick = { selectedSubjectId = subject.id },
                            label = { Text(subject.shortTitle) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }

            // Category Filter Chips (Crop, Weed, Pest, Disease, Biocontrol, Soil Organism, Animal, Key Term)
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
                    title = "Showing ${filtered.size} Entries",
                    subtitle = "Tap Listen to hear pronunciation of local, Tagalog, English & scientific names"
                )
            }

            items(filtered, key = { it.id }) { item ->
                val accent = extra.subjectColors[item.subjectId] ?: MaterialTheme.colorScheme.primary
                val tint = extra.subjectTints[item.subjectId] ?: MaterialTheme.colorScheme.primaryContainer
                val subjectShort = subjects.firstOrNull { it.id == item.subjectId }?.shortTitle ?: ""

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(15.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                PillTag(item.category, tint, accent)
                                if (subjectShort.isNotEmpty()) {
                                    PillTag(subjectShort, MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = "Listen",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else onReadText(
                                        "${item.englishName}. Tagalog: ${item.tagalogName}. Local name: ${item.localName}. Scientific name: ${item.scientificName}. ${item.note}",
                                        item.englishName
                                    )
                                }
                            )
                        }

                        // Highlighted Scientific Name Row
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = tint,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.Eco, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                                Column {
                                    Text(
                                        text = item.scientificName,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontStyle = FontStyle.Italic,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = accent
                                    )
                                    Text(
                                        text = item.familyOrGroup,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        // 3-Row Name Comparison: English / Tagalog / Local
                        NameRow("English", item.englishName)
                        NameRow("Tagalog", item.tagalogName)
                        NameRow("Local / Regional", item.localName)

                        Spacer(Modifier.height(1.dp))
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
                                    text = item.note,
                                    style = MaterialTheme.typography.bodySmall,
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

@Composable
private fun NameRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$label:",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.widthIn(min = 112.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}
