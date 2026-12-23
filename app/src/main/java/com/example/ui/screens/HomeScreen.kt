package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.DifficultyFilter
import com.example.data.model.SubjectProgressSummary
import com.example.data.seed.CurriculumData
import com.example.ui.AgriUiState
import com.example.ui.components.PillTag
import com.example.ui.components.ReadAloudPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.SubjectCardBorder
import com.example.ui.components.SubjectIconBadge
import com.example.ui.theme.LocalAgriColors
import kotlinx.coroutines.delay
import java.util.concurrent.TimeUnit

@Composable
fun HomeScreen(
    uiState: AgriUiState,
    isSpeaking: Boolean,
    onOpenSubject: (String) -> Unit,
    onStartMockExam: () -> Unit,
    onStartMockExamConfig: (DifficultyFilter, Int) -> Unit = { _, _ -> },
    onOpenFlashcards: () -> Unit,
    onOpenVisualCards: () -> Unit = {},
    onOpenBahayKubo: () -> Unit = {},
    onOpenEssays: () -> Unit = {},
    onOpenMfrcValues: () -> Unit = {},
    onOpenSciNames: () -> Unit = {},
    onOpenTopProducers: () -> Unit = {},
    onOpenWeeds: () -> Unit = {},
    onOpenPlantDiag: () -> Unit = {},
    onOpenSearch: () -> Unit = {},
    onOpenAudioLessons: () -> Unit,
    onOpenGlossary: () -> Unit,
    onOpenFormulas: () -> Unit,
    onOpenMnemonics: () -> Unit,
    onOpenTrivia: () -> Unit,
    onOpenTos: () -> Unit,
    onOpenPrayers: () -> Unit,
    onOpenExamTips: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenAuthorBio: () -> Unit,
    onOpenProgress: () -> Unit,
    onEditExamDate: () -> Unit,
    onReadText: (String, String) -> Unit,
    onStopReading: () -> Unit,
    onToggleSimpleMode: () -> Unit
) {
    val lang = uiState.prefs.language
    val extra = LocalAgriColors.current
    var showFullMission by remember { mutableStateOf(false) }

    var nowMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(uiState.prefs.examDateMillis) {
        while (true) {
            nowMillis = System.currentTimeMillis()
            delay(1000L)
        }
    }
    val remainingMillis = (uiState.prefs.examDateMillis - nowMillis).coerceAtLeast(0L)
    val daysLeft = TimeUnit.MILLISECONDS.toDays(remainingMillis)
    val hoursLeft = TimeUnit.MILLISECONDS.toHours(remainingMillis) % 24
    val minutesLeft = TimeUnit.MILLISECONDS.toMinutes(remainingMillis) % 60
    val secondsLeft = TimeUnit.MILLISECONDS.toSeconds(remainingMillis) % 60

    val totalLessons = uiState.subjectSummaries.sumOf { it.totalLessons }.coerceAtLeast(1)
    val completedLessons = uiState.completedLessonIds.size

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // === HERO MASTHEAD WITH OFFICIAL AGRI LENS REVIEW LOGO ===
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(extra.heroGradientStart, extra.heroGradientEnd)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.agri_lens_logo),
                                contentDescription = stringResource(R.string.content_desc_app_logo),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(78.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(MaterialTheme.colorScheme.surface)
                            )
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = uiState.prefs.customAppTagline,
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = uiState.prefs.customAppName,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = uiState.prefs.customAppSubtitle,
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ReadAloudPill(
                                isSpeaking = isSpeaking,
                                label = if (lang == AppLanguage.FILIPINO) "Basahin" else "Listen",
                                onClick = {
                                    if (isSpeaking) onStopReading()
                                    else onReadText(
                                        "Agri Lens Review By MFRC. ${CurriculumData.APP_DESCRIPTION}",
                                        "App Introduction"
                                    )
                                }
                            )
                        }
                    }
                }
            }

            // === STANDALONE MOCK BOARD EXAM CARD (EASY 50, MODERATE 50, HARD 50) ===
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Column {
                                    Text(
                                        text = uiState.prefs.customMockExamName,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Balanced across all 6 AgLE subjects (16.67% TOS)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            PillTag(
                                text = "TOS 100%",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.primary
                            )
                        }

                        // Easy 50, Moderate 50, Hard 50 buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { onStartMockExamConfig(DifficultyFilter.EASY, 50) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("mock_easy_50"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = extra.successContainer,
                                    contentColor = extra.onSuccessContainer
                                )
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(text = "Easy", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "50 Qs", style = MaterialTheme.typography.labelSmall)
                                }
                            }

                            Button(
                                onClick = { onStartMockExamConfig(DifficultyFilter.MODERATE, 50) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("mock_moderate_50"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = extra.goldContainer,
                                    contentColor = extra.onGoldContainer
                                )
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(text = "Moderate", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "50 Qs", style = MaterialTheme.typography.labelSmall)
                                }
                            }

                            Button(
                                onClick = { onStartMockExamConfig(DifficultyFilter.HARD, 50) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("mock_hard_50"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                )
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(text = "Hard", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                                    Text(text = "50 Qs", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = onStartMockExam,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("mock_custom_advanced"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Custom / Advanced Options (30, 50, 60, 100 Qs)")
                        }
                    }
                }
            }

            // === PROMINENT SEARCH BAR AREA ===
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 54.dp)
                        .clickable(onClick = onOpenSearch)
                        .testTag("home_search_bar")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search Agri Lens",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = if (lang == AppLanguage.FILIPINO) {
                                "Maghanap ng leksyon, damo (grass/sedge), pangalan..."
                            } else {
                                "Search lessons, weeds, scientific names, regions..."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // === AgLE EXAMINATION COUNTDOWN (LIVE DAYS : HOURS : MINUTES : SECONDS) ===
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onEditExamDate)
                        .testTag("exam_countdown_card"),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.2.dp, extra.gold.copy(alpha = 0.65f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Filled.Timer,
                                    contentDescription = "AgLE Examination Countdown",
                                    tint = extra.gold,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = uiState.prefs.customCountdownName,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Filled.CalendarMonth,
                                    contentDescription = "Set exam date",
                                    modifier = Modifier.size(14.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "Set date",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CountdownUnitTile(
                                value = daysLeft.toString(),
                                label = "Days",
                                modifier = Modifier.weight(1f)
                            )
                            CountdownUnitTile(
                                value = hoursLeft.toString().padStart(2, '0'),
                                label = "Hours",
                                modifier = Modifier.weight(1f)
                            )
                            CountdownUnitTile(
                                value = minutesLeft.toString().padStart(2, '0'),
                                label = "Minutes",
                                modifier = Modifier.weight(1f)
                            )
                            CountdownUnitTile(
                                value = secondsLeft.toString().padStart(2, '0'),
                                label = "Seconds",
                                highlight = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // === STUDY PROGRESS CARD ===
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenProgress)
                        .testTag("home_progress_card"),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (lang == AppLanguage.FILIPINO) "Iyong Progreso" else "Study Progress",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "$completedLessons / $totalLessons lessons • ${uiState.badges.count { it.unlocked }} badges",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { completedLessons.toFloat() / totalLessons.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                            strokeCap = StrokeCap.Round
                        )
                    }
                }
            }

            // === QUICK TOOLS ROW ===
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Calculate,
                            label = "Formulas",
                            onClick = onOpenFormulas,
                            tag = "quick_formulas"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Psychology,
                            label = "Mnemonics",
                            onClick = onOpenMnemonics,
                            tag = "quick_mnemonics"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.LocalFireDepartment,
                            label = "Trending Trivia",
                            onClick = onOpenTrivia,
                            tag = "quick_trivia"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Verified,
                            label = "TOS Guide",
                            onClick = onOpenTos,
                            tag = "quick_tos"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Lightbulb,
                            label = "Exam Tips",
                            onClick = onOpenExamTips,
                            tag = "quick_exam_tips"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Favorite,
                            label = "Prayers & Verses",
                            onClick = onOpenPrayers,
                            tag = "quick_prayers"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.MenuBook,
                            label = "Essay Lectures",
                            onClick = onOpenEssays,
                            tag = "quick_essays"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Eco,
                            label = "Bahay Kubo",
                            onClick = onOpenBahayKubo,
                            tag = "quick_bahay_kubo"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Style,
                            label = "Visual ID Cards",
                            onClick = onOpenVisualCards,
                            tag = "quick_visual_cards"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Verified,
                            label = "Vision & Mission",
                            onClick = onOpenMfrcValues,
                            tag = "quick_mfrc_values"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Eco,
                            label = "Scientific Names",
                            onClick = onOpenSciNames,
                            tag = "quick_sci_names"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Grass,
                            label = "Weeds ID Guide",
                            onClick = onOpenWeeds,
                            tag = "quick_weeds_guide"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Biotech,
                            label = "Diseases & Nutrients",
                            onClick = onOpenPlantDiag,
                            tag = "quick_plant_diag"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.LocationOn,
                            label = "Top Producers",
                            onClick = onOpenTopProducers,
                            tag = "quick_top_producers"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Style,
                            label = if (lang == AppLanguage.FILIPINO) "Flashcards" else "Flashcards",
                            onClick = onOpenFlashcards,
                            tag = "quick_flashcards"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Headphones,
                            label = if (lang == AppLanguage.FILIPINO) "Audio Lessons" else "Audio Mode",
                            onClick = onOpenAudioLessons,
                            tag = "quick_audio"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.MenuBook,
                            label = if (lang == AppLanguage.FILIPINO) "Diksiyonaryo" else "Glossary",
                            onClick = onOpenGlossary,
                            tag = "quick_glossary"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Bookmark,
                            label = "Bookmarks (${uiState.bookmarkedQuestionIds.size + uiState.favoriteLessonIds.size})",
                            onClick = onOpenBookmarks,
                            tag = "quick_bookmarks"
                        )
                    }
                    item {
                        QuickToolChip(
                            icon = Icons.Filled.Person,
                            label = "Author Bio",
                            onClick = onOpenAuthorBio,
                            tag = "quick_author_bio"
                        )
                    }
                }
            }

            // === SIMPLE MODE QUICK BANNER ===
            if (uiState.prefs.simpleModeEnabled) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = extra.goldContainer,
                        border = BorderStroke(1.dp, extra.gold),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onToggleSimpleMode)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Simple Mode Active — Easy words & step-by-step guides ON",
                                style = MaterialTheme.typography.labelMedium,
                                color = extra.onGoldContainer,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "Turn off",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = extra.onGoldContainer
                            )
                        }
                    }
                }
            }

            // === 6 BOARD EXAM AREAS ===
            item {
                SectionHeader(
                    title = if (lang == AppLanguage.FILIPINO) "6 na Larangan sa Board Exam" else uiState.prefs.customModulesName,
                    subtitle = if (lang == AppLanguage.FILIPINO) "Color-coded para mas madaling tandaan" else "Color-coded modules • Offline ready"
                )
            }

            items(uiState.subjectSummaries, key = { it.subject.id }) { summary ->
                SubjectOverviewCard(
                    summary = summary,
                    lang = lang,
                    hasPdf = summary.subject.id in uiState.downloadedPdfs,
                    onClick = { onOpenSubject(summary.subject.id) }
                )
            }

            // === ABOUT AGRI LENS REVIEW (FULL EXACT DESCRIPTION) ===
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = SubjectCardBorder(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "About Agri Lens Review",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            PillTag(
                                text = "FREE & PWD-FRIENDLY",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = CurriculumData.APP_DESCRIPTION,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = if (showFullMission) Int.MAX_VALUE else 4,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { showFullMission = !showFullMission },
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Icon(
                                    imageVector = if (showFullMission) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(if (showFullMission) "Show less" else "Read more")
                            }
                            OutlinedButton(
                                onClick = onOpenAuthorBio,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("meet_author_button")
                            ) {
                                Icon(Icons.Filled.Person, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Meet MFRC")
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = onOpenMfrcValues,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("about_mfrc_values_button")
                        ) {
                            Icon(Icons.Filled.Verified, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Vision, Mission & Core Values (M-F-R-C)")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CountdownUnitTile(
    value: String,
    label: String,
    highlight: Boolean = false,
    modifier: Modifier = Modifier
) {
    val extra = LocalAgriColors.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (highlight) MaterialTheme.colorScheme.primaryContainer else extra.goldContainer.copy(alpha = 0.55f),
        border = BorderStroke(
            width = 1.dp,
            color = if (highlight) MaterialTheme.colorScheme.primary.copy(alpha = 0.4f) else extra.gold.copy(alpha = 0.35f)
        ),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
                color = if (highlight) MaterialTheme.colorScheme.onPrimaryContainer else extra.onGoldContainer,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                color = if (highlight) MaterialTheme.colorScheme.onPrimaryContainer else extra.onGoldContainer,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}



@Composable
private fun QuickToolChip(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    tag: String
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun SubjectOverviewCard(
    summary: SubjectProgressSummary,
    lang: AppLanguage,
    hasPdf: Boolean,
    onClick: () -> Unit
) {
    val extra = LocalAgriColors.current
    val subject = summary.subject
    val accent = extra.subjectColors[subject.id] ?: MaterialTheme.colorScheme.primary
    val tint = extra.subjectTints[subject.id] ?: MaterialTheme.colorScheme.primaryContainer
    val progress = if (summary.totalLessons > 0) summary.completedLessons.toFloat() / summary.totalLessons else 0f

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = SubjectCardBorder(),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("subject_card_${subject.id}")
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SubjectIconBadge(iconName = subject.iconName, subjectId = subject.id, sizeDp = 54)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PillTag(
                        text = "${subject.weightLabel} • ${subject.tosItems} Qs",
                        containerColor = tint,
                        contentColor = accent
                    )
                    if (hasPdf) {
                        PillTag(
                            text = "PDF Saved",
                            containerColor = extra.successContainer,
                            contentColor = extra.onSuccessContainer
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text = subject.title(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "${summary.completedLessons}/${summary.totalLessons} lessons • Best quiz: ${summary.bestScorePercent}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = accent,
                    trackColor = tint,
                    strokeCap = StrokeCap.Round
                )
            }
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Open ${subject.title(lang)}",
                tint = accent,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}
