package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.model.ExamTipTrick
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SubjectCardBorder
import com.example.ui.theme.LocalAgriColors

@Composable
fun BoardExamTipsScreen(
    tips: List<ExamTipTrick>,
    checklist: List<String>,
    initialTab: Int = 0, // 0 = Tips & Tricks, 1 = Exam-Day Checklist
    isSpeaking: Boolean,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalAgriColors.current
    val context = LocalContext.current

    var activeTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    var selectedCategory by remember { mutableStateOf("All") }
    var checkedIndices by rememberSaveable { mutableStateOf(listOf<Int>()) }

    val shareTip: (ExamTipTrick) -> Unit = { tip ->
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            action = Intent.ACTION_SEND
            putExtra(
                Intent.EXTRA_TEXT,
                "${tip.title}\n(${tip.category})\n\n${tip.detail}\n\n${tip.exampleOrRule}\n\n— Shared from Agri Lens Review By MFRC"
            )
            type = "text/plain"
        }
        runCatching { context.startActivity(Intent.createChooser(sendIntent, "Share tip via")) }
    }

    val categories = remember(tips) { listOf("All") + tips.map { it.category }.distinct() }
    val filteredTips = remember(tips, selectedCategory) {
        if (selectedCategory == "All") tips else tips.filter { it.category == selectedCategory }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("exam_tips_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Board Exam Tips & Tricks",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Smart strategies & exam-day checklist for the ALE",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        PrimaryTabRow(
            selectedTabIndex = activeTab,
            modifier = Modifier
                .widthIn(max = 760.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Tips & Tricks (${tips.size})") },
                icon = { Icon(Icons.Filled.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .testTag("tab_exam_tips")
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Checklist (${checkedIndices.size}/${checklist.size})") },
                icon = { Icon(Icons.Filled.Checklist, contentDescription = null, modifier = Modifier.size(18.dp)) },
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .testTag("tab_exam_checklist")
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
                if (activeTab == 0) {
                    // Key ALE Exam Rules Banner
                    item {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = extra.successContainer,
                            border = BorderStroke(1.2.dp, extra.success),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.Verified,
                                        contentDescription = null,
                                        tint = extra.onSuccessContainer,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "GOLDEN ALE RULES TO REMEMBER",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = extra.onSuccessContainer
                                    )
                                }
                                Text(
                                    text = "All 6 subjects carry equal weight (16.67% / 100 items each). Aim for 75% general average with NO subject below 50%. There is NO negative marking — never leave any item blank!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = extra.onSuccessContainer
                                )
                            }
                        }
                    }

                    // Category Filter Row
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(categories, key = { it }) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { selectedCategory = cat },
                                    label = { Text(cat) },
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("tip_filter_${cat.lowercase().replace(" ", "_").replace("&", "and")}")
                                )
                            }
                        }
                    }

                    items(filteredTips, key = { it.id }) { tip ->
                        val cardBorder = if (tip.isHighImpact) {
                            BorderStroke(1.4.dp, extra.gold)
                        } else {
                            SubjectCardBorder()
                        }

                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = cardBorder,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        PillTag(
                                            text = tip.category,
                                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        if (tip.isHighImpact) {
                                            Surface(
                                                shape = RoundedCornerShape(999.dp),
                                                color = extra.goldContainer
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                                ) {
                                                    Icon(
                                                        Icons.Filled.Star,
                                                        contentDescription = null,
                                                        tint = extra.onGoldContainer,
                                                        modifier = Modifier.size(13.dp)
                                                    )
                                                    Text(
                                                        text = "HIGH IMPACT",
                                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                        color = extra.onGoldContainer
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    IconButton(
                                        onClick = { shareTip(tip) },
                                        modifier = Modifier.testTag("share_tip_${tip.id}")
                                    ) {
                                        Icon(
                                            Icons.Filled.Share,
                                            contentDescription = "Share tip",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }

                                Text(
                                    text = tip.title,
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = tip.detail,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (tip.isHighImpact) {
                                        extra.goldContainer.copy(alpha = 0.55f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = tip.exampleOrRule,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                        color = if (tip.isHighImpact) extra.onGoldContainer else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                ReadAloudPill(
                                    isSpeaking = isSpeaking,
                                    label = "Read Tip Aloud",
                                    onClick = {
                                        if (isSpeaking) onStopReading()
                                        else onReadText(
                                            "${tip.title}. ${tip.detail}. ${tip.exampleOrRule}",
                                            tip.title
                                        )
                                    }
                                )
                            }
                        }
                    }
                } else {
                    // Exam-Day Checklist Progress Card
                    val total = checklist.size.coerceAtLeast(1)
                    val doneCount = checkedIndices.size
                    val allDone = doneCount >= checklist.size && checklist.isNotEmpty()

                    item {
                        Surface(
                            shape = RoundedCornerShape(22.dp),
                            color = if (allDone) extra.successContainer else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            border = BorderStroke(
                                1.2.dp,
                                if (allDone) extra.success else MaterialTheme.colorScheme.primary
                            ),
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
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (allDone) Icons.Filled.CheckCircle else Icons.Filled.Checklist,
                                            contentDescription = null,
                                            tint = if (allDone) extra.onSuccessContainer else MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        Text(
                                            text = if (allDone) "All Ready for Exam Day!" else "Exam-Day Readiness",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = if (allDone) extra.onSuccessContainer else MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                    Text(
                                        text = "$doneCount / ${checklist.size}",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = if (allDone) extra.onSuccessContainer else MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { doneCount.toFloat() / total.toFloat() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(CircleShape),
                                    color = if (allDone) extra.success else MaterialTheme.colorScheme.primary,
                                    trackColor = MaterialTheme.colorScheme.surface,
                                    strokeCap = StrokeCap.Round
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ReadAloudPill(
                                        isSpeaking = isSpeaking,
                                        label = "Read Checklist",
                                        onClick = {
                                            if (isSpeaking) onStopReading()
                                            else {
                                                val script = checklist.mapIndexed { i, item ->
                                                    "${i + 1}. $item"
                                                }.joinToString(". ")
                                                onReadText("Exam Day Checklist. $script", "Exam-Day Checklist")
                                            }
                                        }
                                    )
                                    if (doneCount > 0) {
                                        OutlinedButton(
                                            onClick = { checkedIndices = emptyList() },
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("checklist_reset_button")
                                        ) {
                                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text("Reset")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    itemsIndexed(checklist, key = { idx, _ -> idx }) { index, itemText ->
                        val isChecked = index in checkedIndices
                        val toggle = {
                            checkedIndices = if (isChecked) {
                                checkedIndices - index
                            } else {
                                checkedIndices + index
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = if (isChecked) {
                                extra.successContainer.copy(alpha = 0.45f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = if (isChecked) {
                                BorderStroke(1.2.dp, extra.success)
                            } else {
                                SubjectCardBorder()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .clickable(onClick = toggle)
                                .testTag("checklist_item_$index")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { toggle() }
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = itemText,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
                                    ),
                                    color = if (isChecked) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
