package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ai.GeminiTutorService
import com.example.ai.configureAppCheck
import com.example.auth.AuthScreen
import com.example.auth.signOutUser
import com.example.data.UserProgressRepository
import com.example.data.local.FluentPathDatabase
import com.example.data.local.LessonCacheRepository
import com.example.model.CefrLevel
import com.example.model.UserProgress
import com.example.speech.EnglishSpeechManager
import com.example.speech.SpeechRecognizerHelper
import com.example.ui.FluentPathViewModel
import com.example.ui.UiState
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.HomePathScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.LevelExamScreen
import com.example.ui.screens.NotebookScreen
import com.example.ui.screens.PlacementTestScreen
import com.example.ui.screens.SrsReviewScreen
import com.example.ui.theme.FluentPathTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

enum class AppTab(
    val route: String,
    val labelPt: String,
    val icon: ImageVector
) {
    PATH("trilha", "Trilha", Icons.Rounded.Map),
    DASHBOARD("painel", "Painel", Icons.Rounded.AutoGraph),
    NOTEBOOK("caderno", "Guia", Icons.Rounded.MenuBook),
    TUTOR("tutor", "Tutor IA", Icons.Rounded.AutoAwesome),
    SRS("revisao", "Revisão", Icons.Rounded.Psychology)
}

internal fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initialize Firebase App Check before Compose / ViewModels / Gemini calls
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation(auth: FirebaseAuth = Firebase.auth) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        FluentPathTheme(darkModePref = "system") {
            AuthScreen(onAuthSuccess = {})
        }
    } else {
        key(user.uid) {
            MainFluentPathShell(currentUserId = user.uid)
        }
    }
}

@Composable
fun MainFluentPathShell(currentUserId: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: FluentPathViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                val cacheRepo = LessonCacheRepository(
                    FluentPathDatabase.getInstance(app).lessonCacheDao()
                )
                FluentPathViewModel(
                    repository = UserProgressRepository(db),
                    lessonCacheRepository = cacheRepo,
                    geminiService = GeminiTutorService(),
                    speechManager = EnglishSpeechManager(app),
                    speechRecognizer = SpeechRecognizerHelper(app),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val srsItemsState by viewModel.srsItemsState.collectAsStateWithLifecycle()
    val customLessonsState by viewModel.customLessonsState.collectAsStateWithLifecycle()
    val examAttemptsState by viewModel.examAttemptsState.collectAsStateWithLifecycle()
    val cachedLessonIds by viewModel.cachedLessonIds.collectAsStateWithLifecycle()
    val cachedCustomLessons by viewModel.cachedCustomLessons.collectAsStateWithLifecycle()
    val isCachingOffline by viewModel.isCachingOffline.collectAsStateWithLifecycle()
    val tutorMessagesState by viewModel.tutorMessagesState.collectAsStateWithLifecycle()
    val selectedPathLevel by viewModel.selectedPathLevel.collectAsStateWithLifecycle()
    val lessonSession by viewModel.lessonSession.collectAsStateWithLifecycle()
    val blueprintLoadState by viewModel.blueprintLoadState.collectAsStateWithLifecycle()
    val examSession by viewModel.examSession.collectAsStateWithLifecycle()
    val speechUiState by viewModel.speechUiState.collectAsStateWithLifecycle()
    val placementState by viewModel.placementState.collectAsStateWithLifecycle()
    val customGenState by viewModel.customLessonGenState.collectAsStateWithLifecycle()
    val tutorChatState by viewModel.tutorChatState.collectAsStateWithLifecycle()
    val srsSessionState by viewModel.srsSessionState.collectAsStateWithLifecycle()
    val openedNotebookLesson by viewModel.notebookLesson.collectAsStateWithLifecycle()
    val bannerMessage by viewModel.bannerMessage.collectAsStateWithLifecycle()

    val darkModePref = (profileState as? UiState.Success)?.data?.darkModePref ?: "system"
    var activeTab by rememberSaveable { mutableStateOf(AppTab.PATH) }
    var useOfflineFallback by rememberSaveable { mutableStateOf(false) }

    val srsItems = (srsItemsState as? UiState.Success)?.data.orEmpty()
    val nowMillis = remember(srsItems) { System.currentTimeMillis() }
    val dueSrsCount = remember(srsItems, nowMillis) {
        srsItems.count { it.nextReviewAtMillis <= nowMillis }
    }
    val customLessons = (customLessonsState as? UiState.Success)?.data ?: cachedCustomLessons
    val examAttempts = (examAttemptsState as? UiState.Success)?.data.orEmpty()
    val tutorMessages = (tutorMessagesState as? UiState.Success)?.data.orEmpty()

    val effectiveProfileSnapshot = (profileState as? UiState.Success)?.data
        ?: if (useOfflineFallback) {
            UserProgress(
                userId = currentUserId,
                displayName = Firebase.auth.currentUser?.displayName ?: "Aluno (Offline)",
                unlockedLevels = CefrLevel.entries.map { it.code }
            )
        } else {
            null
        }

    FluentPathTheme(darkModePref = darkModePref) {
        // Fullscreen overlays: Active Lesson, Level Exam, or Placement Test
        if (lessonSession.lesson != null) {
            LessonScreen(
                session = lessonSession,
                speechUiState = speechUiState,
                onClose = viewModel::closeLesson,
                onSpeak = viewModel::speakEnglish,
                onStartPractice = viewModel::startPracticeStage,
                onSelectOption = viewModel::selectMultipleChoiceOption,
                onAddWordToken = viewModel::addWordBankToken,
                onRemoveWordTokenAt = viewModel::removeWordBankTokenAt,
                onSelectMatchLeft = viewModel::selectMatchLeft,
                onSelectMatchRight = viewModel::selectMatchRight,
                onUpdateErrorInput = viewModel::updateErrorCorrectionInput,
                onStartSpeech = viewModel::startSpeechRecognition,
                onStopSpeech = viewModel::stopSpeechRecognition,
                onConfirmSpeakingResult = viewModel::confirmSpeakingResult,
                onSkipSpeaking = viewModel::skipSpeakingExercise,
                onSubmitExercise = viewModel::submitCurrentExercise,
                onExplainMistakeAi = viewModel::requestAiMistakeExplanation,
                onNextExercise = viewModel::advanceToNextExercise,
                onSendRoleplayMessage = viewModel::sendRoleplayMessage,
                onToggleRoleplayTranslation = viewModel::toggleRoleplayTranslation,
                onFinishRoleplay = viewModel::finishRoleplayStage
            )
            return@FluentPathTheme
        }

        if (examSession.isActive) {
            LevelExamScreen(
                state = examSession,
                learnerName = effectiveProfileSnapshot?.displayName
                    ?: Firebase.auth.currentUser?.displayName
                    ?: "Aluno FluencyMaster",
                onClose = viewModel::closeExam,
                onSpeak = viewModel::speakEnglish,
                onSelectOption = viewModel::selectExamOption,
                onUpdateWriting = viewModel::updateExamWriting,
                onGoToQuestion = viewModel::goToExamQuestion,
                onNextOrSubmit = viewModel::nextOrSubmitExam,
                onRetrySubmit = viewModel::submitLevelExam,
                onOpenRemediationLesson = { lessonId ->
                    viewModel.openLessonById(lessonId)
                }
            )
            return@FluentPathTheme
        }

        if (placementState.isActive) {
            PlacementTestScreen(
                state = placementState,
                onClose = viewModel::closePlacementTest,
                onSelectOption = viewModel::selectPlacementOption,
                onSubmitAnswer = viewModel::submitPlacementAnswer
            )
            return@FluentPathTheme
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 700.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            AppTab.entries.forEach { tab ->
                                NavigationBarItem(
                                    selected = activeTab == tab,
                                    onClick = { activeTab = tab },
                                    icon = {
                                        if (tab == AppTab.SRS && dueSrsCount > 0) {
                                            BadgedBox(badge = { Badge { Text("$dueSrsCount") } }) {
                                                Icon(tab.icon, contentDescription = tab.labelPt)
                                            }
                                        } else {
                                            Icon(tab.icon, contentDescription = tab.labelPt)
                                        }
                                    },
                                    label = { Text(tab.labelPt, fontWeight = FontWeight.SemiBold) },
                                    modifier = Modifier.testTag("nav_tab_${tab.route}")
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
                    if (useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            Spacer(Modifier.height(12.dp))
                            AppTab.entries.forEach { tab ->
                                NavigationRailItem(
                                    selected = activeTab == tab,
                                    onClick = { activeTab = tab },
                                    icon = {
                                        if (tab == AppTab.SRS && dueSrsCount > 0) {
                                            BadgedBox(badge = { Badge { Text("$dueSrsCount") } }) {
                                                Icon(tab.icon, contentDescription = tab.labelPt)
                                            }
                                        } else {
                                            Icon(tab.icon, contentDescription = tab.labelPt)
                                        }
                                    },
                                    label = { Text(tab.labelPt) },
                                    modifier = Modifier.testTag("rail_tab_${tab.route}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                        val effectiveProfile = effectiveProfileSnapshot

                        if (effectiveProfile != null) {
                            when (activeTab) {
                                AppTab.PATH -> HomePathScreen(
                                    profile = effectiveProfile,
                                    selectedLevel = selectedPathLevel,
                                    customLessons = customLessons,
                                    customGenState = customGenState,
                                    dueSrsCount = dueSrsCount,
                                    cachedLessonIds = cachedLessonIds,
                                    isCachingOffline = isCachingOffline,
                                    isOfflineMode = profileState !is UiState.Success,
                                    onSelectLevel = viewModel::selectPathLevel,
                                    onStartBlueprintLesson = { bp -> viewModel.openBlueprintLesson(bp) },
                                    onStartLesson = { lesson -> viewModel.startLesson(lesson) },
                                    onStartLevelExam = { lvl -> viewModel.startLevelExam(lvl, effectiveProfile) },
                                    onOpenPlacementTest = viewModel::startPlacementTest,
                                    onOpenCustomLessonDialog = { viewModel.openCustomLessonDialog(selectedPathLevel) },
                                    onCloseCustomLessonDialog = viewModel::closeCustomLessonDialog,
                                    onUpdateCustomTopic = viewModel::updateCustomLessonTopic,
                                    onUpdateCustomLevel = viewModel::updateCustomLessonLevel,
                                    onGenerateCustomLesson = viewModel::generateAndSaveCustomLesson,
                                    onDeleteCustomLesson = viewModel::deleteCustomLesson,
                                    onToggleLevelOfflineCache = viewModel::toggleLevelOfflineCache,
                                    onCacheAllOffline = viewModel::cacheAllLevelsOffline,
                                    onOpenSrsTab = { activeTab = AppTab.SRS },
                                    onCycleDarkMode = { viewModel.cycleDarkMode(effectiveProfile.darkModePref) },
                                    onSignOut = { signOutUser(credentialManager, scope) }
                                )

                                AppTab.DASHBOARD -> DashboardScreen(
                                    profile = effectiveProfile,
                                    selectedLevel = selectedPathLevel,
                                    examAttempts = examAttempts,
                                    dueSrsCount = dueSrsCount,
                                    onStartLevelExam = { lvl -> viewModel.startLevelExam(lvl, effectiveProfile) },
                                    onOpenLessonById = { id -> viewModel.openLessonById(id) },
                                    onSelectPathLevel = { lvl ->
                                        viewModel.selectPathLevel(lvl)
                                        activeTab = AppTab.PATH
                                    }
                                )

                                AppTab.NOTEBOOK -> NotebookScreen(
                                    customLessons = customLessons,
                                    cachedLessonIds = cachedLessonIds,
                                    openedLesson = openedNotebookLesson,
                                    onOpenBlueprintLesson = { bp ->
                                        viewModel.openBlueprintLesson(bp, forNotebookOnly = true)
                                    },
                                    onOpenLesson = viewModel::openNotebookLesson,
                                    onCloseOpenedLesson = viewModel::closeNotebookLesson,
                                    onSpeak = viewModel::speakEnglish,
                                    onPracticeLesson = { lesson ->
                                        viewModel.closeNotebookLesson()
                                        viewModel.startLesson(lesson, startAtPractice = true)
                                    }
                                )

                                AppTab.TUTOR -> AiTutorScreen(
                                    messages = tutorMessages,
                                    chatState = tutorChatState,
                                    onSelectLevel = viewModel::setTutorLevel,
                                    onSendMessage = viewModel::sendTutorMessage,
                                    onToggleTranslation = viewModel::toggleTutorTranslation,
                                    onSpeak = viewModel::speakEnglish,
                                    onClearChat = viewModel::clearTutorChat
                                )

                                AppTab.SRS -> SrsReviewScreen(
                                    allSrsItems = srsItems,
                                    session = srsSessionState,
                                    onRevealAnswer = viewModel::revealSrsAnswer,
                                    onAnswerCard = viewModel::answerSrsCard,
                                    onExplainWithAi = viewModel::explainSrsItemWithAi,
                                    onSpeak = viewModel::speakEnglish
                                )
                            }
                        } else {
                            when (val pState = profileState) {
                                UiState.Loading -> {
                                    var showOfflineOption by remember { mutableStateOf(false) }
                                    LaunchedEffect(Unit) {
                                        delay(1500L)
                                        showOfflineOption = true
                                    }
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        CircularProgressIndicator(modifier = Modifier.size(40.dp))
                                        Spacer(Modifier.height(12.dp))
                                        Text(
                                            text = "Preparando sua trilha de inglês...",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        if (showOfflineOption) {
                                            Spacer(Modifier.height(18.dp))
                                            OutlinedButton(
                                                onClick = { useOfflineFallback = true },
                                                modifier = Modifier
                                                    .height(48.dp)
                                                    .testTag("enter_offline_mode_button")
                                            ) {
                                                Text("Estudar Offline (Cache Room)")
                                            }
                                        }
                                    }
                                }

                                is UiState.Error -> {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = "Sem conexão ou erro ao carregar seu progresso.",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center
                                        )
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            text = pState.message,
                                            style = MaterialTheme.typography.bodySmall,
                                            textAlign = TextAlign.Center,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Spacer(Modifier.height(16.dp))
                                        Button(
                                            onClick = { useOfflineFallback = true },
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("error_enter_offline_mode_button")
                                        ) {
                                            Text("Estudar Offline (Cache Room)")
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        OutlinedButton(
                                            onClick = {
                                                signOutUser(credentialManager, scope)
                                            },
                                            modifier = Modifier.height(48.dp)
                                        ) {
                                            Text("Sair e tentar novamente")
                                        }
                                    }
                                }

                                is UiState.Success -> Unit
                            }
                        }
                    }
                }
            }

            if (blueprintLoadState.isLoading) {
                AlertDialog(
                    onDismissRequest = {},
                    title = {
                        Text(
                            text = "Preparando Aula ${blueprintLoadState.lessonNumberInLevel}...",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    text = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(28.dp), strokeWidth = 3.dp)
                            Text(
                                text = "Gerando teoria comparada ao português, vocabulário, 10 exercícios e cenário de roleplay para \"${blueprintLoadState.blueprintTitle}\" e salvando no cache offline...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    },
                    confirmButton = {}
                )
            } else if (blueprintLoadState.errorMessage != null) {
                AlertDialog(
                    onDismissRequest = viewModel::dismissBlueprintError,
                    title = { Text("Não foi possível carregar a aula", fontWeight = FontWeight.Bold) },
                    text = { Text(blueprintLoadState.errorMessage.orEmpty()) },
                    confirmButton = {
                        Button(onClick = viewModel::dismissBlueprintError) {
                            Text("Entendi")
                        }
                    }
                )
            }

            if (bannerMessage != null) {
                AlertDialog(
                    onDismissRequest = viewModel::dismissBanner,
                    title = { Text("Aviso", fontWeight = FontWeight.Bold) },
                    text = { Text(bannerMessage.orEmpty()) },
                    confirmButton = {
                        TextButton(onClick = viewModel::dismissBanner) {
                            Text("OK")
                        }
                    }
                )
            }
        }
    }
}
