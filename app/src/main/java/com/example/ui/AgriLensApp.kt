package com.example.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.firebase.signOutWithCredentialClear
import com.example.data.model.AppLanguage
import com.example.data.model.BloomFilter
import com.example.data.model.DifficultyFilter
import com.example.data.seed.CurriculumData
import com.example.data.seed.TosBlueprintData
import com.example.ui.components.NowSpeakingBanner
import com.example.ui.screens.AccessibilitySettingsScreen
import com.example.ui.screens.AudioAndDiagramsScreen
import com.example.ui.screens.AuthorBioScreen
import com.example.ui.screens.BahayKuboScreen
import com.example.ui.screens.BoardExamTipsScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.CommunityScreen
import com.example.ui.screens.ComputationLabScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.GlossaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonReaderScreen
import com.example.ui.screens.MfrcIdentityScreen
import com.example.ui.screens.MnemonicsScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.PhilippineMoneyPlantsScreen
import com.example.ui.screens.AnimalReferenceScreen
import com.example.ui.screens.PlantDiagnosticsAndNutrientsScreen
import com.example.ui.screens.PrayersAndVersesScreen
import com.example.ui.screens.ProgressAndBadgesScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ScientificNamesDirectoryScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.SubjectEssayScreen
import com.example.ui.screens.SubjectOverviewCard
import com.example.ui.screens.TopProducersScreen
import com.example.ui.screens.TosAlignmentScreen
import com.example.ui.screens.TriviaScreen
import com.example.ui.screens.WeedsGuideScreen
import com.example.ui.theme.AgriLensTheme
import com.example.util.VoiceCommandAction
import com.example.util.VoiceCommandParser

private object Routes {
    const val HOME = "home"
    const val MODULES = "modules"
    const val FLASHCARDS = "flashcards"
    const val FLASHCARDS_VISUAL = "flashcards_visual"
    const val GLOSSARY = "glossary"
    const val MORE = "more"
    const val SUBJECT = "subject/{subjectId}"
    const val LESSON = "lesson/{subjectId}/{lessonId}"
    const val QUIZ = "quiz/{subjectId}/{timed}/{count}/{difficulty}/{bloom}"
    const val BOOKMARKED_QUIZ = "bookmarked_quiz"
    const val FORMULAS = "formulas/{subjectId}"
    const val MNEMONICS = "mnemonics/{subjectId}"
    const val TRIVIA = "trivia/{subjectId}"
    const val TOS = "tos"
    const val MONEY_PLANTS = "money_plants"
    const val BAHAY_KUBO = "bahay_kubo"
    const val ESSAY = "essay/{subjectId}"
    const val MFRC_VALUES = "mfrc_values"
    const val SCI_NAMES = "sci_names/{subjectId}"
    const val TOP_PRODUCERS = "top_producers"
    const val WEEDS = "weeds?q={q}"
    const val PLANT_DIAG = "plant_diag/{initialTab}"
    const val GLOBAL_SEARCH = "global_search?q={q}"
    const val ANIMAL_REF = "animal_ref/{initialTab}"
    const val PRAYERS = "prayers/{initialTab}"
    const val EXAM_TIPS = "exam_tips"
    const val AUDIO_DIAGRAMS = "audio_diagrams"
    const val COMMUNITY = "community"
    const val BOOKMARKS = "bookmarks"
    const val PROGRESS = "progress"
    const val AUTHOR = "author"
    const val ACCESSIBILITY = "accessibility"

    fun subject(id: String) = "subject/$id"
    fun essay(subjectId: String = "crop_science") = "essay/$subjectId"
    fun sciNames(subjectId: String = "all") = "sci_names/$subjectId"
    fun weeds(query: String = "") = "weeds?q=${Uri.encode(query)}"
    fun plantDiag(initialTab: Int = 0) = "plant_diag/$initialTab"
    fun globalSearch(query: String = "") = "global_search?q=${Uri.encode(query)}"
    fun lesson(subjectId: String, lessonId: String) = "lesson/$subjectId/$lessonId"
    fun quiz(
        subjectId: String,
        timed: Boolean,
        count: Int = 100,
        difficulty: DifficultyFilter = DifficultyFilter.ALL,
        bloomLevel: BloomFilter = BloomFilter.ALL
    ) = "quiz/$subjectId/$timed/$count/${difficulty.name}/${bloomLevel.name}"
    fun formulas(subjectId: String = "soil_science") = "formulas/$subjectId"
    fun mnemonics(subjectId: String = "all") = "mnemonics/$subjectId"
    fun trivia(subjectId: String = "all") = "trivia/$subjectId"
    fun animalRef(initialTab: Int = 0) = "animal_ref/$initialTab"
    fun prayers(initialTab: Int = 0) = "prayers/$initialTab"
}

private data class NavTab(
    val route: String,
    val labelEn: String,
    val labelFil: String,
    val icon: ImageVector,
    val tag: String
)

private val primaryTabs = listOf(
    NavTab(Routes.HOME, "Home", "Bahay", Icons.Filled.Home, "nav_home"),
    NavTab(Routes.MODULES, "Modules", "Modyul", Icons.Filled.MenuBook, "nav_modules"),
    NavTab(Routes.FLASHCARDS, "Cards", "Cards", Icons.Filled.Style, "nav_cards"),
    NavTab(Routes.GLOSSARY, "Glossary", "Talasalitaan", Icons.Filled.Quiz, "nav_glossary"),
    NavTab(Routes.MORE, "More", "Iba Pa", Icons.Filled.GridView, "nav_more")
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AgriLensApp(viewModel: AgriLensViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val speakingLabel by viewModel.ttsManager.currentLabel.collectAsStateWithLifecycle()
    val glossaryPresearch by viewModel.glossaryPresearch.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    var showExamDatePicker by remember { mutableStateOf(false) }
    var showVoiceDialog by remember { mutableStateOf(false) }
    var showMockExamDialog by remember { mutableStateOf(false) }
    var showFbDialog by remember { mutableStateOf(true) }
    var pendingReminderEnable by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.snackMessages.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    val handleVoiceAction: (VoiceCommandAction) -> Unit = { action ->
        viewModel.markVoiceCommandUsed()
        when (action) {
            is VoiceCommandAction.OpenSubject -> {
                viewModel.emitToast(action.spokenLabel)
                viewModel.speak(action.spokenLabel)
                navController.navigate(Routes.subject(action.subjectId))
            }
            is VoiceCommandAction.StartQuiz -> {
                viewModel.emitToast(action.spokenLabel)
                viewModel.speak(action.spokenLabel)
                navController.navigate(Routes.quiz(action.subjectId, false))
            }
            is VoiceCommandAction.SearchGlossary -> {
                viewModel.setGlossaryPresearch(action.query)
                navController.navigate(Routes.GLOSSARY)
            }
            VoiceCommandAction.OpenFlashcards -> navController.navigate(Routes.FLASHCARDS)
            VoiceCommandAction.OpenFormulas -> navController.navigate(Routes.formulas("soil_science"))
            VoiceCommandAction.OpenMnemonics -> navController.navigate(Routes.mnemonics("all"))
            VoiceCommandAction.OpenTrivia -> navController.navigate(Routes.trivia("all"))
            VoiceCommandAction.OpenTos -> navController.navigate(Routes.TOS)
            VoiceCommandAction.OpenMoneyPlants -> navController.navigate(Routes.MONEY_PLANTS)
            VoiceCommandAction.OpenBahayKubo -> navController.navigate(Routes.BAHAY_KUBO)
            VoiceCommandAction.OpenVisualCards -> navController.navigate(Routes.FLASHCARDS_VISUAL)
            VoiceCommandAction.OpenEssays -> navController.navigate(Routes.essay("crop_science"))
            VoiceCommandAction.OpenMfrcValues -> navController.navigate(Routes.MFRC_VALUES)
            VoiceCommandAction.OpenSciNames -> navController.navigate(Routes.sciNames("all"))
            VoiceCommandAction.OpenTopProducers -> navController.navigate(Routes.TOP_PRODUCERS)
            is VoiceCommandAction.OpenWeeds -> navController.navigate(Routes.weeds(action.query))
            is VoiceCommandAction.OpenPlantDiagnostics -> navController.navigate(Routes.plantDiag(action.initialTab))
            is VoiceCommandAction.OpenGlobalSearch -> navController.navigate(Routes.globalSearch(action.query))
            is VoiceCommandAction.OpenAnimalRef -> navController.navigate(Routes.animalRef(action.initialTab))
            is VoiceCommandAction.OpenPrayers -> navController.navigate(Routes.prayers(action.initialTab))
            VoiceCommandAction.OpenExamTips -> navController.navigate(Routes.EXAM_TIPS)
            VoiceCommandAction.OpenAudioLessons -> navController.navigate(Routes.AUDIO_DIAGRAMS)
            VoiceCommandAction.OpenCommunity -> navController.navigate(Routes.COMMUNITY)
            VoiceCommandAction.OpenAuthorBio -> navController.navigate(Routes.AUTHOR)
            VoiceCommandAction.OpenAccessibility -> navController.navigate(Routes.ACCESSIBILITY)
            VoiceCommandAction.OpenProgress -> navController.navigate(Routes.PROGRESS)
            VoiceCommandAction.OpenHome -> navController.navigate(Routes.HOME)
            VoiceCommandAction.ToggleSimpleMode -> viewModel.setSimpleMode(!uiState.prefs.simpleModeEnabled)
            VoiceCommandAction.ToggleHighContrast -> viewModel.cycleHighContrast()
            VoiceCommandAction.ReadAloud -> viewModel.speak(CurriculumData.APP_DESCRIPTION, "Agri Lens Review")
            VoiceCommandAction.StopReading -> viewModel.stopSpeaking()
            is VoiceCommandAction.Unknown -> {
                viewModel.emitToast("Heard \"${action.raw}\" — try: Open Soil Science or Start Mock Exam")
            }
        }
    }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val spoken = result.data
            ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            ?.firstOrNull()
        if (!spoken.isNullOrBlank()) {
            handleVoiceAction(VoiceCommandParser.parse(spoken))
        }
    }

    val launchSystemSpeech: () -> Unit = {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Say: Open Soil Science, Mock Exam, Flashcards…")
        }
        runCatching { speechLauncher.launch(intent) }
            .onFailure { showVoiceDialog = true }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) launchSystemSpeech() else showVoiceDialog = true
    }

    val requestVoiceCommand: () -> Unit = {
        viewModel.playTap()
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) launchSystemSpeech()
        else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted && pendingReminderEnable) {
            viewModel.updateReminder(true, uiState.prefs.reminderHour, uiState.prefs.reminderMinute)
        } else if (!granted) {
            viewModel.emitToast("Allow notifications to receive daily study reminders")
        }
        pendingReminderEnable = false
    }

    val toggleReminderWithPermission: (Boolean) -> Unit = { enable ->
        if (!enable) {
            viewModel.updateReminder(false, uiState.prefs.reminderHour, uiState.prefs.reminderMinute)
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (granted) {
                viewModel.updateReminder(true, uiState.prefs.reminderHour, uiState.prefs.reminderMinute)
            } else {
                pendingReminderEnable = true
                notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            viewModel.updateReminder(true, uiState.prefs.reminderHour, uiState.prefs.reminderMinute)
        }
    }

    AgriLensTheme(
        contrastMode = uiState.prefs.contrastMode,
        textScaleFactor = uiState.prefs.textScaleFactor
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route ?: Routes.HOME
        val showPrimaryChrome = currentRoute in primaryTabs.map { it.route }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.navigationBars,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                topBar = {
                    Column {
                        TopAppBar(
                            title = {
                                Text(
                                    text = "${uiState.prefs.customAppName} ${uiState.prefs.customAppSubtitle}".trim(),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.titleLarge
                                )
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background,
                                titleContentColor = MaterialTheme.colorScheme.onBackground
                            ),
                            actions = {
                                IconButton(
                                    onClick = { navController.navigate(Routes.globalSearch()) },
                                    modifier = Modifier.testTag("topbar_search_button")
                                ) {
                                    Icon(
                                        Icons.Filled.Search,
                                        contentDescription = "Search Agri Lens",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = requestVoiceCommand,
                                    modifier = Modifier.testTag("topbar_voice_button")
                                ) {
                                    Icon(
                                        Icons.Filled.Mic,
                                        contentDescription = "Voice command",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = { navController.navigate(Routes.ACCESSIBILITY) },
                                    modifier = Modifier.testTag("topbar_a11y_button")
                                ) {
                                    Icon(
                                        Icons.Filled.AccessibilityNew,
                                        contentDescription = "PWD and Accessibility settings",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        )
                        NowSpeakingBanner(
                            isSpeaking = isSpeaking,
                            label = speakingLabel,
                            onStop = viewModel::stopSpeaking
                        )
                    }
                },
                bottomBar = {
                    if (showPrimaryChrome && !useRail) {
                        NavigationBar {
                            primaryTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        viewModel.playTap()
                                        navController.navigate(tab.route) {
                                            popUpTo(Routes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = { Icon(tab.icon, contentDescription = null) },
                                    label = {
                                        Text(
                                            text = if (uiState.prefs.language == AppLanguage.FILIPINO) tab.labelFil else tab.labelEn,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(tab.tag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showPrimaryChrome && useRail) {
                        NavigationRail(modifier = Modifier.fillMaxHeight()) {
                            primaryTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        viewModel.playTap()
                                        navController.navigate(tab.route) {
                                            popUpTo(Routes.HOME) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = { Icon(tab.icon, contentDescription = null) },
                                    label = {
                                        Text(if (uiState.prefs.language == AppLanguage.FILIPINO) tab.labelFil else tab.labelEn)
                                    }
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onOpenSubject = { id ->
                                    viewModel.playTap()
                                    navController.navigate(Routes.subject(id))
                                },
                                onStartMockExam = {
                                    viewModel.playTap()
                                    showMockExamDialog = true
                                },
                                onStartMockExamConfig = { diff, count ->
                                    viewModel.playTap()
                                    navController.navigate(Routes.quiz("mock_exam", true, count, diff, BloomFilter.ALL))
                                },
                                onOpenFlashcards = { navController.navigate(Routes.FLASHCARDS) },
                                onOpenVisualCards = { navController.navigate(Routes.FLASHCARDS_VISUAL) },
                                onOpenBahayKubo = { navController.navigate(Routes.BAHAY_KUBO) },
                                onOpenEssays = { navController.navigate(Routes.essay("crop_science")) },
                                onOpenMfrcValues = { navController.navigate(Routes.MFRC_VALUES) },
                                onOpenSciNames = { navController.navigate(Routes.sciNames("all")) },
                                onOpenTopProducers = { navController.navigate(Routes.TOP_PRODUCERS) },
                                onOpenWeeds = { navController.navigate(Routes.weeds()) },
                                onOpenPlantDiag = { navController.navigate(Routes.plantDiag(0)) },
                                onOpenSearch = { navController.navigate(Routes.globalSearch()) },
                                onOpenAudioLessons = { navController.navigate(Routes.AUDIO_DIAGRAMS) },
                                onOpenGlossary = { navController.navigate(Routes.GLOSSARY) },
                                onOpenFormulas = { navController.navigate(Routes.formulas("soil_science")) },
                                onOpenMnemonics = { navController.navigate(Routes.mnemonics("all")) },
                                onOpenTrivia = { navController.navigate(Routes.trivia("all")) },
                                onOpenTos = { navController.navigate(Routes.TOS) },
                                onOpenPrayers = { navController.navigate(Routes.prayers(0)) },
                                onOpenExamTips = { navController.navigate(Routes.EXAM_TIPS) },
                                onOpenBookmarks = { navController.navigate(Routes.BOOKMARKS) },
                                onOpenAuthorBio = { navController.navigate(Routes.AUTHOR) },
                                onOpenProgress = { navController.navigate(Routes.PROGRESS) },
                                onEditExamDate = { showExamDatePicker = true },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onToggleSimpleMode = { viewModel.setSimpleMode(!uiState.prefs.simpleModeEnabled) }
                            )
                        }

                        composable(Routes.MODULES) {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
                                LazyColumn(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .widthIn(max = 760.dp),
                                    contentPadding = PaddingValues(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    item {
                                        Text(
                                            text = if (uiState.prefs.language == AppLanguage.FILIPINO) "Mga Review Module" else "6 Board Exam Modules",
                                            style = MaterialTheme.typography.headlineMedium
                                        )
                                        Text(
                                            text = "Organized notes, offline PDFs, animated diagrams & topic quizzes",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    items(uiState.subjectSummaries, key = { it.subject.id }) { summary ->
                                        SubjectOverviewCard(
                                            summary = summary,
                                            lang = uiState.prefs.language,
                                            hasPdf = summary.subject.id in uiState.downloadedPdfs,
                                            onClick = {
                                                viewModel.playTap()
                                                navController.navigate(Routes.subject(summary.subject.id))
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        composable(Routes.FLASHCARDS) {
                            FlashcardsScreen(
                                subjects = uiState.subjects,
                                allCardsProvider = viewModel::allFlashcardsFor,
                                visualCards = viewModel.repository.visualFlashcards,
                                initialTab = 0,
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onAddCustomCard = viewModel::addCustomFlashcard,
                                onDeleteCustomCard = viewModel::deleteCustomFlashcard,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking
                            )
                        }

                        composable(Routes.FLASHCARDS_VISUAL) {
                            FlashcardsScreen(
                                subjects = uiState.subjects,
                                allCardsProvider = viewModel::allFlashcardsFor,
                                visualCards = viewModel.repository.visualFlashcards,
                                initialTab = 1,
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onAddCustomCard = viewModel::addCustomFlashcard,
                                onDeleteCustomCard = viewModel::deleteCustomFlashcard,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.GLOSSARY) {
                            GlossaryScreen(
                                terms = viewModel.repository.glossaryTerms,
                                scientificNames = viewModel.repository.scientificNames,
                                language = uiState.prefs.language,
                                initialQuery = glossaryPresearch,
                                onReadText = { text, label -> viewModel.speak(text, label) }
                            )
                        }

                        composable(Routes.MORE) {
                            MoreHubScreen(
                                uiState = uiState,
                                onOpenFormulas = { navController.navigate(Routes.formulas("soil_science")) },
                                onOpenMnemonics = { navController.navigate(Routes.mnemonics("all")) },
                                onOpenTrivia = { navController.navigate(Routes.trivia("all")) },
                                onOpenTos = { navController.navigate(Routes.TOS) },
                                onOpenMoneyPlants = { navController.navigate(Routes.MONEY_PLANTS) },
                                onOpenBahayKubo = { navController.navigate(Routes.BAHAY_KUBO) },
                                onOpenVisualCards = { navController.navigate(Routes.FLASHCARDS_VISUAL) },
                                onOpenEssays = { navController.navigate(Routes.essay("crop_science")) },
                                onOpenMfrcValues = { navController.navigate(Routes.MFRC_VALUES) },
                                onOpenSciNames = { navController.navigate(Routes.sciNames("all")) },
                                onOpenTopProducers = { navController.navigate(Routes.TOP_PRODUCERS) },
                                onOpenWeeds = { navController.navigate(Routes.weeds()) },
                                onOpenPlantDiag = { navController.navigate(Routes.plantDiag(0)) },
                                onOpenSearch = { navController.navigate(Routes.globalSearch()) },
                                onOpenAnimalRef = { navController.navigate(Routes.animalRef(0)) },
                                onOpenPrayers = { navController.navigate(Routes.prayers(0)) },
                                onOpenExamTips = { navController.navigate(Routes.EXAM_TIPS) },
                                onOpenAudioDiagrams = { navController.navigate(Routes.AUDIO_DIAGRAMS) },
                                onOpenCommunity = { navController.navigate(Routes.COMMUNITY) },
                                onOpenBookmarks = { navController.navigate(Routes.BOOKMARKS) },
                                onOpenProgress = { navController.navigate(Routes.PROGRESS) },
                                onOpenAuthorBio = { navController.navigate(Routes.AUTHOR) },
                                onOpenAccessibility = { navController.navigate(Routes.ACCESSIBILITY) },
                                onOpenGlossary = { navController.navigate(Routes.GLOSSARY) }
                            )
                        }

                        composable(
                            route = Routes.SUBJECT,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val subjectId = entry.arguments?.getString("subjectId") ?: "crop_science"
                            val subject = viewModel.repository.getSubject(subjectId) ?: uiState.subjects.first()
                            val lessons = viewModel.repository.getLessonsForSubject(subject.id)
                            val difficultyCounts = remember(subject.id) {
                                viewModel.repository.countQuestionsByDifficulty(subject.id)
                            }
                            val bloomCounts = remember(subject.id) {
                                viewModel.repository.countQuestionsByBloom(subject.id)
                            }
                            val tosSpec = remember(subject.id) {
                                TosBlueprintData.areasBySubject[subject.id]
                            }
                            SubjectDetailScreen(
                                subject = subject,
                                lessons = lessons,
                                difficultyCounts = difficultyCounts,
                                bloomCounts = bloomCounts,
                                tosSpec = tosSpec,
                                countMatching = { d, b -> viewModel.repository.countQuestionsMatching(subject.id, d, b) },
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onBack = { navController.popBackStack() },
                                onOpenLesson = { lessonId ->
                                    viewModel.playTap()
                                    navController.navigate(Routes.lesson(subject.id, lessonId))
                                },
                                onStartQuiz = { timed, count, difficulty, bloom ->
                                    viewModel.playTap()
                                    navController.navigate(Routes.quiz(subject.id, timed, count, difficulty, bloom))
                                },
                                onOpenFormulas = { navController.navigate(Routes.formulas(subject.id)) },
                                onOpenMnemonics = { navController.navigate(Routes.mnemonics(subject.id)) },
                                onOpenTrivia = { navController.navigate(Routes.trivia(subject.id)) },
                                onOpenMoneyPlants = { navController.navigate(Routes.MONEY_PLANTS) },
                                onOpenBahayKubo = { navController.navigate(Routes.BAHAY_KUBO) },
                                onOpenEssay = { navController.navigate(Routes.essay(subject.id)) },
                                onOpenSciNames = { navController.navigate(Routes.sciNames(subject.id)) },
                                onOpenTopProducers = { navController.navigate(Routes.TOP_PRODUCERS) },
                                onOpenWeeds = { navController.navigate(Routes.weeds()) },
                                onOpenPlantDiag = { tab -> navController.navigate(Routes.plantDiag(tab)) },
                                onOpenAnimalRef = { tab -> navController.navigate(Routes.animalRef(tab)) },
                                onToggleFavorite = viewModel::toggleFavoriteLesson,
                                onExportPdf = { viewModel.exportSubjectPdf(subject) },
                                onSharePdf = { viewModel.shareSubjectPdf(subject) },
                                onReadModule = { viewModel.speakModule(subject) },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking
                            )
                        }

                        composable(
                            route = Routes.LESSON,
                            arguments = listOf(
                                navArgument("subjectId") { type = NavType.StringType },
                                navArgument("lessonId") { type = NavType.StringType }
                            )
                        ) { entry ->
                            val subjectId = entry.arguments?.getString("subjectId") ?: "crop_science"
                            val lessonId = entry.arguments?.getString("lessonId") ?: "cs_1"
                            val subject = viewModel.repository.getSubject(subjectId) ?: uiState.subjects.first()
                            val lessons = viewModel.repository.getLessonsForSubject(subject.id)
                            val idx = lessons.indexOfFirst { it.id == lessonId }.coerceAtLeast(0)
                            val lesson = lessons[idx]
                            LessonReaderScreen(
                                subject = subject,
                                lesson = lesson,
                                prevLessonId = lessons.getOrNull(idx - 1)?.id,
                                nextLessonId = lessons.getOrNull(idx + 1)?.id,
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onBack = { navController.popBackStack() },
                                onNavigateLesson = { targetId ->
                                    navController.navigate(Routes.lesson(subject.id, targetId)) {
                                        popUpTo(Routes.subject(subject.id))
                                    }
                                },
                                onToggleFavorite = { viewModel.toggleFavoriteLesson(lesson.id) },
                                onToggleComplete = { viewModel.toggleCompletedLesson(lesson) },
                                onToggleLanguage = {
                                    val next = if (uiState.prefs.language == AppLanguage.ENGLISH) AppLanguage.FILIPINO else AppLanguage.ENGLISH
                                    viewModel.setLanguage(next)
                                },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking
                            )
                        }

                        composable(
                            route = Routes.QUIZ,
                            arguments = listOf(
                                navArgument("subjectId") { type = NavType.StringType },
                                navArgument("timed") { type = NavType.BoolType },
                                navArgument("count") { type = NavType.IntType },
                                navArgument("difficulty") { type = NavType.StringType },
                                navArgument("bloom") { type = NavType.StringType }
                            )
                        ) { entry ->
                            val subjectId = entry.arguments?.getString("subjectId") ?: "crop_science"
                            val isTimed = entry.arguments?.getBoolean("timed") ?: false
                            val count = entry.arguments?.getInt("count") ?: 100
                            val diffArg = entry.arguments?.getString("difficulty") ?: DifficultyFilter.ALL.name
                            val difficulty = runCatching { DifficultyFilter.valueOf(diffArg) }
                                .getOrDefault(DifficultyFilter.ALL)
                            val bloomArg = entry.arguments?.getString("bloom") ?: BloomFilter.ALL.name
                            val bloomLevel = runCatching { BloomFilter.valueOf(bloomArg) }
                                .getOrDefault(BloomFilter.ALL)
                            val questions = remember(subjectId, count, difficulty, bloomLevel) {
                                viewModel.repository.getQuestionsForSubject(subjectId, count, difficulty, bloomLevel)
                            }
                            val levelSuffix = if (difficulty == DifficultyFilter.ALL) "" else " • ${difficulty.label}"
                            val bloomSuffix = if (bloomLevel == BloomFilter.ALL) "" else " • ${bloomLevel.label}"
                            val quizTitle = if (subjectId == "mock_exam") {
                                "Mock Board Exam$levelSuffix$bloomSuffix"
                            } else {
                                "${viewModel.repository.getSubject(subjectId)?.shortTitle ?: "Topic"} Quiz$levelSuffix$bloomSuffix"
                            }
                            QuizScreen(
                                title = quizTitle,
                                subjectId = subjectId,
                                questions = questions,
                                isTimedMode = isTimed,
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onBack = { navController.popBackStack() },
                                onToggleBookmark = viewModel::toggleBookmarkQuestion,
                                onPlayFeedbackSound = viewModel::playQuizSound,
                                onFinishQuiz = { score, total, elapsed ->
                                    viewModel.recordQuizAttempt(subjectId, score, total, elapsed, isTimed)
                                },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking
                            )
                        }

                        composable(
                            route = Routes.FORMULAS,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val initialId = entry.arguments?.getString("subjectId") ?: "soil_science"
                            ComputationLabScreen(
                                subjects = uiState.subjects,
                                formulas = viewModel.repository.formulas,
                                initialSubjectId = initialId,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.MNEMONICS,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val initialId = entry.arguments?.getString("subjectId") ?: "all"
                            MnemonicsScreen(
                                subjects = uiState.subjects,
                                mnemonics = viewModel.repository.mnemonics,
                                initialSubjectId = initialId,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.TRIVIA,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val initialId = entry.arguments?.getString("subjectId") ?: "all"
                            TriviaScreen(
                                subjects = uiState.subjects,
                                triviaItems = viewModel.repository.triviaItems,
                                initialSubjectId = initialId,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.TOS) {
                            val counts = remember {
                                viewModel.repository.countQuestionsByDifficulty("mock_exam")
                            }
                            val bloomCounts = remember {
                                viewModel.repository.countQuestionsByBloom("mock_exam")
                            }
                            TosAlignmentScreen(
                                tosAreas = viewModel.repository.tosAreas,
                                difficultyTotals = Triple(
                                    counts[DifficultyFilter.EASY] ?: 0,
                                    counts[DifficultyFilter.MODERATE] ?: 0,
                                    counts[DifficultyFilter.HARD] ?: 0
                                ),
                                bloomTotals = bloomCounts,
                                onOpenSubject = { id -> navController.navigate(Routes.subject(id)) },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.MONEY_PLANTS) {
                            PhilippineMoneyPlantsScreen(
                                plants = viewModel.repository.philippineMoneyPlants,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.BAHAY_KUBO) {
                            BahayKuboScreen(
                                plants = viewModel.repository.bahayKuboPlants,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onOpenVisualFlashcards = { navController.navigate(Routes.FLASHCARDS_VISUAL) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.ESSAY,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val initialId = entry.arguments?.getString("subjectId") ?: "crop_science"
                            SubjectEssayScreen(
                                subjects = uiState.subjects,
                                essaysBySubject = viewModel.repository.subjectEssaysById,
                                initialSubjectId = initialId,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.MFRC_VALUES) {
                            MfrcIdentityScreen(
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.SCI_NAMES,
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { entry ->
                            val initialId = entry.arguments?.getString("subjectId") ?: "all"
                            ScientificNamesDirectoryScreen(
                                subjects = uiState.subjects,
                                entries = viewModel.repository.extendedScientificNames,
                                initialSubjectId = initialId,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.TOP_PRODUCERS) {
                            TopProducersScreen(
                                producers = viewModel.repository.topProducers,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.WEEDS,
                            arguments = listOf(navArgument("q") {
                                type = NavType.StringType
                                defaultValue = ""
                            })
                        ) { entry ->
                            val initialQuery = entry.arguments?.getString("q").orEmpty()
                            WeedsGuideScreen(
                                weeds = viewModel.repository.weeds,
                                isSpeaking = isSpeaking,
                                initialQuery = initialQuery,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.PLANT_DIAG,
                            arguments = listOf(navArgument("initialTab") { type = NavType.IntType })
                        ) { entry ->
                            val initialTab = entry.arguments?.getInt("initialTab") ?: 0
                            PlantDiagnosticsAndNutrientsScreen(
                                pathogenSigns = viewModel.repository.pathogenSigns,
                                nutrients = viewModel.repository.essentialNutrients,
                                initialTab = initialTab,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.GLOBAL_SEARCH,
                            arguments = listOf(navArgument("q") {
                                type = NavType.StringType
                                defaultValue = ""
                            })
                        ) { entry ->
                            val initialQuery = entry.arguments?.getString("q").orEmpty()
                            GlobalSearchScreen(
                                repository = viewModel.repository,
                                language = uiState.prefs.language,
                                initialQuery = initialQuery,
                                onOpenSubject = { id -> navController.navigate(Routes.subject(id)) },
                                onOpenLesson = { sId, lId -> navController.navigate(Routes.lesson(sId, lId)) },
                                onOpenWeeds = { q -> navController.navigate(Routes.weeds(q)) },
                                onOpenPlantDiag = { tab -> navController.navigate(Routes.plantDiag(tab)) },
                                onOpenSciNames = { sId -> navController.navigate(Routes.sciNames(sId)) },
                                onOpenTopProducers = { navController.navigate(Routes.TOP_PRODUCERS) },
                                onOpenFormulas = { sId -> navController.navigate(Routes.formulas(sId)) },
                                onOpenMnemonics = { sId -> navController.navigate(Routes.mnemonics(sId)) },
                                onOpenTrivia = { sId -> navController.navigate(Routes.trivia(sId)) },
                                onOpenGlossary = { q ->
                                    viewModel.setGlossaryPresearch(q)
                                    navController.navigate(Routes.GLOSSARY)
                                },
                                onOpenBahayKubo = { navController.navigate(Routes.BAHAY_KUBO) },
                                onOpenPrayers = { tab -> navController.navigate(Routes.prayers(tab)) },
                                onOpenExamTips = { navController.navigate(Routes.EXAM_TIPS) },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.ANIMAL_REF,
                            arguments = listOf(navArgument("initialTab") { type = NavType.IntType })
                        ) { entry ->
                            val initialTab = entry.arguments?.getInt("initialTab") ?: 0
                            AnimalReferenceScreen(
                                gestationList = viewModel.repository.gestationSpecies,
                                meatCutGroups = viewModel.repository.meatCutGroups,
                                initialTab = initialTab,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Routes.PRAYERS,
                            arguments = listOf(navArgument("initialTab") { type = NavType.IntType })
                        ) { entry ->
                            val initialTab = entry.arguments?.getInt("initialTab") ?: 0
                            PrayersAndVersesScreen(
                                prayers = viewModel.repository.prayers,
                                verses = viewModel.repository.bibleVerses,
                                initialLanguage = uiState.prefs.language,
                                initialTab = initialTab,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.EXAM_TIPS) {
                            BoardExamTipsScreen(
                                tips = viewModel.repository.examTipsAndTricks,
                                checklist = viewModel.repository.examDayChecklist,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.BOOKMARKED_QUIZ) {
                            val questions = remember(uiState.bookmarkedQuestionIds) {
                                viewModel.repository.allQuestions.filter { it.id in uiState.bookmarkedQuestionIds }
                            }
                            QuizScreen(
                                title = "Bookmarked Review",
                                subjectId = "bookmarked",
                                questions = questions,
                                isTimedMode = false,
                                uiState = uiState,
                                isSpeaking = isSpeaking,
                                onBack = { navController.popBackStack() },
                                onToggleBookmark = viewModel::toggleBookmarkQuestion,
                                onPlayFeedbackSound = viewModel::playQuizSound,
                                onFinishQuiz = { score, total, elapsed ->
                                    viewModel.recordQuizAttempt("bookmarked", score, total, elapsed, false)
                                },
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking
                            )
                        }

                        composable(Routes.AUDIO_DIAGRAMS) {
                            AudioAndDiagramsScreen(
                                audioLessons = viewModel.repository.audioLessons,
                                isSpeaking = isSpeaking,
                                speakingLabel = speakingLabel,
                                speechRate = uiState.prefs.speechRate,
                                onPlayAudio = { item ->
                                    viewModel.incrementAudioListened()
                                    viewModel.speak(item.script, item.title)
                                },
                                onStopAudio = viewModel::stopSpeaking,
                                onReadDiagram = { desc, title -> viewModel.speak(desc, title) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.COMMUNITY) {
                            CommunityScreen(
                                posts = uiState.communityPosts,
                                qaItems = viewModel.repository.qaItems,
                                studyTips = viewModel.repository.studyTips,
                                subjects = uiState.subjects,
                                observeReplies = viewModel::observeReplies,
                                onAddPost = viewModel::addCommunityPost,
                                onLikePost = viewModel::likePost,
                                onAddReply = viewModel::addReply,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onToast = viewModel::emitToast,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.BOOKMARKS) {
                            val favLessons = viewModel.repository.allLessons.filter { it.id in uiState.favoriteLessonIds }
                            val bmQuestions = viewModel.repository.allQuestions.filter { it.id in uiState.bookmarkedQuestionIds }
                            BookmarksScreen(
                                favoriteLessons = favLessons,
                                bookmarkedQuestions = bmQuestions,
                                language = uiState.prefs.language,
                                onBack = { navController.popBackStack() },
                                onOpenLesson = { sId, lId -> navController.navigate(Routes.lesson(sId, lId)) },
                                onRemoveFavorite = viewModel::toggleFavoriteLesson,
                                onRemoveBookmarkQ = viewModel::toggleBookmarkQuestion,
                                onStartBookmarkedQuiz = { navController.navigate(Routes.BOOKMARKED_QUIZ) }
                            )
                        }

                        composable(Routes.PROGRESS) {
                            ProgressAndBadgesScreen(
                                uiState = uiState,
                                onOpenSubject = { id -> navController.navigate(Routes.subject(id)) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.AUTHOR) {
                            AuthorBioScreen(
                                prefs = uiState.prefs,
                                isSpeaking = isSpeaking,
                                onReadText = { text, label -> viewModel.speak(text, label) },
                                onStopReading = viewModel::stopSpeaking,
                                onToast = viewModel::emitToast,
                                onAddCustomNote = { title, message ->
                                    viewModel.addCommunityPost("Mark Francis R. Cosme, RAgr (Author)", "crop_science", title, message)
                                    viewModel.emitToast("Successfully published custom review note!")
                                },
                                onAddCustomFlashcard = { front, back, cat ->
                                    viewModel.addCustomFlashcard("crop_science", front, back, cat)
                                    viewModel.emitToast("Successfully added custom flashcard!")
                                },
                                onUpdateCustomNames = viewModel::updateCustomNames,
                                onResetCustomNames = viewModel::resetCustomNames,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.ACCESSIBILITY) {
                            AccessibilitySettingsScreen(
                                uiState = uiState,
                                onSetContrast = viewModel::setContrastMode,
                                onSetTextScale = viewModel::setTextScale,
                                onSetSpeechRate = viewModel::setSpeechRate,
                                onSetSpeechPitch = viewModel::setSpeechPitch,
                                onSetAudioFeedback = viewModel::setAudioFeedback,
                                onSetAutoProceed = viewModel::setAutoProceedSeconds,
                                onSetSimpleMode = viewModel::setSimpleMode,
                                onSetAutoRead = viewModel::setAutoReadModule,
                                onSetLanguage = viewModel::setLanguage,
                                onToggleReminder = toggleReminderWithPermission,
                                onTestSpeech = {
                                    viewModel.speak(
                                        "Welcome to Agri Lens Review by Mark Francis Rogero Cosme. Your text to speech voice is ready for studying.",
                                        "Voice Test"
                                    )
                                },
                                onTriggerVoiceCommand = requestVoiceCommand,
                                onSyncNow = viewModel::syncNow,
                                onSignOut = {
                                    signOutWithCredentialClear(
                                        credentialManager = credentialManager,
                                        scope = scope,
                                        onBeforeSignOut = { viewModel.stopCloudSync() }
                                    )
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }

        if (showExamDatePicker) {
            val pickerState = rememberDatePickerState(initialSelectedDateMillis = uiState.prefs.examDateMillis)
            DatePickerDialog(
                onDismissRequest = { showExamDatePicker = false },
                confirmButton = {
                    Button(onClick = {
                        pickerState.selectedDateMillis?.let { viewModel.setExamDateMillis(it) }
                        showExamDatePicker = false
                    }) { Text("Save Date") }
                },
                dismissButton = {
                    TextButton(onClick = { showExamDatePicker = false }) { Text("Cancel") }
                }
            ) {
                DatePicker(state = pickerState)
            }
        }

        if (showVoiceDialog) {
            var typedCmd by remember { mutableStateOf("") }
            AlertDialog(
                onDismissRequest = { showVoiceDialog = false },
                title = { Text("Quick Command Launcher") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Microphone recognition isn't active on this device. Type or tap a command below:",
                            style = MaterialTheme.typography.bodySmall
                        )
                        OutlinedTextField(
                            value = typedCmd,
                            onValueChange = { typedCmd = it },
                            label = { Text("Command (e.g., Open Soil Science)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("Diseases & Symptoms", "Nutrient Deficiency", "Essential Nutrients", "Meat Cuts", "Weeds ID Guide", "Search", "Vision & Mission", "Scientific Names", "Top Producers", "Essay Lectures", "Bahay Kubo", "Visual ID Cards", "Formulas", "Mnemonics", "Trending Trivia", "Exam Tips", "Prayers", "Bible Verses", "TOS Guide", "Start Mock Exam", "Open Animal Science", "Simple Mode", "High Contrast").forEach { sample ->
                                SuggestionChip(
                                    onClick = {
                                        showVoiceDialog = false
                                        handleVoiceAction(VoiceCommandParser.parse(sample))
                                    },
                                    label = { Text(sample) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (typedCmd.isNotBlank()) {
                            showVoiceDialog = false
                            handleVoiceAction(VoiceCommandParser.parse(typedCmd))
                        }
                    }) { Text("Run") }
                },
                dismissButton = {
                    TextButton(onClick = { showVoiceDialog = false }) { Text("Close") }
                }
            )
        }

        if (showMockExamDialog) {
            var chosenDiff by remember { mutableStateOf(DifficultyFilter.ALL) }
            var chosenBloom by remember { mutableStateOf(BloomFilter.ALL) }
            var chosenCount by remember { mutableStateOf(100) }
            var chosenTimed by remember { mutableStateOf(true) }
            val mockCounts = remember { viewModel.repository.countQuestionsByDifficulty("mock_exam") }
            val mockBloomCounts = remember { viewModel.repository.countQuestionsByBloom("mock_exam") }
            val availablePool = remember(chosenDiff, chosenBloom) {
                viewModel.repository.countQuestionsMatching("mock_exam", chosenDiff, chosenBloom)
            }
            val effectiveCount = if (availablePool == 0) 0 else chosenCount.coerceAtMost(availablePool)

            AlertDialog(
                onDismissRequest = { showMockExamDialog = false },
                title = { Text("AgLE Mock Board Exam") },
                text = {
                    Column(
                        modifier = Modifier.verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Balanced equally across all 6 AgLE subjects (16.67% each).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text("Difficulty Level", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            DifficultyFilter.entries.forEach { level ->
                                androidx.compose.material3.FilterChip(
                                    selected = chosenDiff == level,
                                    onClick = { chosenDiff = level },
                                    label = { Text("${level.label} (${mockCounts[level] ?: 0})") },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        Text("Bloom's Taxonomy Level", style = MaterialTheme.typography.labelLarge)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            BloomFilter.entries.forEach { bloom ->
                                androidx.compose.material3.FilterChip(
                                    selected = chosenBloom == bloom,
                                    onClick = { chosenBloom = bloom },
                                    label = { Text("${bloom.label} (${mockBloomCounts[bloom] ?: 0})") },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        if (availablePool == 0) {
                            Text(
                                text = "No items match that Difficulty + Bloom's pair. Choose 'All Levels' or 'All Bloom's'.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        } else {
                            Text("Exam Length ($availablePool matching)", style = MaterialTheme.typography.labelLarge)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(30, 50, 60, 100).forEach { count ->
                                    androidx.compose.material3.FilterChip(
                                        selected = chosenCount == count,
                                        onClick = { chosenCount = count },
                                        label = { Text("$count items") },
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    )
                                }
                            }
                        }
                        Text("Timer Mode", style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            androidx.compose.material3.FilterChip(
                                selected = chosenTimed,
                                onClick = { chosenTimed = true },
                                label = { Text("Timed") },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                            androidx.compose.material3.FilterChip(
                                selected = !chosenTimed,
                                onClick = { chosenTimed = false },
                                label = { Text("Untimed") },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showMockExamDialog = false
                            navController.navigate(
                                Routes.quiz("mock_exam", chosenTimed, effectiveCount, chosenDiff, chosenBloom)
                            )
                        },
                        enabled = availablePool > 0,
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) { Text("Start ($effectiveCount Qs)") }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showMockExamDialog = false },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) { Text("Cancel") }
                }
            )
        }

        if (showFbDialog) {
            AlertDialog(
                onDismissRequest = { /* mandatory support prompt */ },
                title = { Text("Support Agri Lens Review By MFRC") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Agri Lens Review is completely FREE to use! All we ask in return is your simple support please LIKE, FOLLOW, and SHARE our Facebook page so we can help more future agriculturists!\n\nFB Page:\nAgri Lens Review By MFRC",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/share/1KaeSYZvR9/"))
                            runCatching { context.startActivity(intent) }
                            showFbDialog = false
                        },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) { Text("👍 Like & Follow FB Page") }
                },
                dismissButton = {
                    OutlinedButton(
                        onClick = { showFbDialog = false },
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) { Text("Continue to App") }
                }
            )
        }
    }
}
