package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.GeminiTutorService
import com.example.data.CurriculumCatalog
import com.example.data.CurriculumRepository
import com.example.data.ExamEvaluationSummary
import com.example.data.LevelExamRepository
import com.example.data.UserProgressRepository
import com.example.data.local.LessonCacheRepository
import com.example.model.CefrLevel
import com.example.model.ExamAttemptDoc
import com.example.model.ExamBlockType
import com.example.model.ExamQuestion
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.LessonBlueprint
import com.example.model.SrsItem
import com.example.model.TutorMessageDoc
import com.example.model.UserProgress
import com.example.speech.EnglishSpeechManager
import com.example.speech.SpeechRecognizerHelper
import com.example.speech.SpeechUiState
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

enum class LessonStage {
    THEORY,
    PRACTICE,
    ROLEPLAY,
    CELEBRATION
}

data class RoleplayMessage(
    val id: String,
    val isUser: Boolean,
    val textEn: String,
    val translationPt: String = "",
    val correctionPt: String? = null
)

data class LessonSessionState(
    val lesson: Lesson? = null,
    val stage: LessonStage = LessonStage.THEORY,
    val practiceQueue: List<Exercise> = emptyList(),
    val exerciseIndex: Int = 0,
    val initialExerciseCount: Int = 0,
    val hearts: Int = 5,
    val wrongCount: Int = 0,
    val lessonExercisesAnswered: Int = 0,
    val lessonExercisesCorrect: Int = 0,
    val selectedOption: String? = null,
    val wordBankSelected: List<String> = emptyList(),
    val shuffledWordBank: List<String> = emptyList(),
    val matchLeftSelected: String? = null,
    val matchedPairs: Set<String> = emptySet(),
    val matchRightShuffled: List<String> = emptyList(),
    val matchWrongPairFlash: Boolean = false,
    val errorCorrectionInput: String = "",
    val answerChecked: Boolean = false,
    val lastAnswerCorrect: Boolean = false,
    val lastUserAnswerDisplay: String = "",
    val aiMistakeExplanation: String = "",
    val isExplainingMistake: Boolean = false,
    val mistakeExplainError: String? = null,
    val roleplayMessages: List<RoleplayMessage> = emptyList(),
    val roleplayTurnCount: Int = 0,
    val isSendingRoleplay: Boolean = false,
    val roleplayError: String? = null,
    val visibleRoleplayTranslationIds: Set<String> = emptySet(),
    val xpEarned: Int = 0,
    val isSavingCompletion: Boolean = false
) {
    val currentExercise: Exercise?
        get() = practiceQueue.getOrNull(exerciseIndex)
}

data class BlueprintLoadState(
    val isLoading: Boolean = false,
    val blueprintTitle: String = "",
    val lessonNumberInLevel: Int = 0,
    val errorMessage: String? = null
)

data class ExamSessionState(
    val isActive: Boolean = false,
    val level: CefrLevel = CefrLevel.A1,
    val questions: List<ExamQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptions: Map<String, Int> = emptyMap(),
    val writingInputs: Map<String, String> = emptyMap(),
    val isSubmitting: Boolean = false,
    val submitError: String? = null,
    val resultSummary: ExamEvaluationSummary? = null,
    val diagnosticSummaryPt: String = ""
) {
    val currentQuestion: ExamQuestion?
        get() = questions.getOrNull(currentIndex)
}

data class PlacementTestState(
    val isActive: Boolean = false,
    val questionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val correctByLevel: Map<CefrLevel, Int> = emptyMap(),
    val isFinished: Boolean = false,
    val placedLevel: CefrLevel = CefrLevel.A1,
    val isSaving: Boolean = false
)

data class CustomLessonGenState(
    val isDialogOpen: Boolean = false,
    val topicInput: String = "",
    val targetLevel: CefrLevel = CefrLevel.A1,
    val isGenerating: Boolean = false,
    val errorMessage: String? = null
)

data class TutorChatUiState(
    val selectedLevel: CefrLevel = CefrLevel.A1,
    val isSending: Boolean = false,
    val errorMessage: String? = null,
    val visibleTranslationIds: Set<String> = emptySet()
)

data class SrsSessionState(
    val currentIndex: Int = 0,
    val isAnswerRevealed: Boolean = false,
    val isExplainingAi: Boolean = false,
    val streamingExplanation: String = "",
    val errorMessage: String? = null
)

class FluentPathViewModel(
    private val repository: UserProgressRepository,
    private val lessonCacheRepository: LessonCacheRepository,
    private val geminiService: GeminiTutorService,
    private val speechManager: EnglishSpeechManager,
    private val speechRecognizer: SpeechRecognizerHelper,
    private val currentUserId: String
) : ViewModel() {

    private companion object {
        const val TAG = "FluentPathVM"
        const val STOP_TIMEOUT_MS = 5000L
        const val REQUIRED_ROLEPLAY_TURNS = 3
    }

    private var profileEnsureRequested = false
    private var syncedInitialLevel = false
    private var mistakeExplainJob: Job? = null
    private var srsExplainJob: Job? = null
    private var blueprintLoadJob: Job? = null

    init {
        viewModelScope.launch(Dispatchers.Default) {
            CurriculumCatalog.warmUp()
            CurriculumRepository.allLessons
            withContext(Dispatchers.Main) {
                speechManager.ensureInitialized()
            }
            lessonCacheRepository.ensureStarterOfflineCache()
        }
    }

    val profileState: StateFlow<UiState<UserProgress>> = repository.observeProfile(currentUserId)
        .onEach { profile ->
            if (profile == null && !profileEnsureRequested) {
                profileEnsureRequested = true
                val displayName = Firebase.auth.currentUser?.displayName
                viewModelScope.launch {
                    repository.ensureUserProfile(currentUserId, displayName)
                }
            }
            if (profile != null && !syncedInitialLevel) {
                syncedInitialLevel = true
                val lvl = CefrLevel.fromCode(profile.currentLevel)
                _selectedPathLevel.value = lvl
                _tutorChatState.update { it.copy(selectedLevel = lvl) }
                _customLessonGenState.update { it.copy(targetLevel = lvl) }
            }
        }
        .map<UserProgress?, UiState<UserProgress>> { profile ->
            if (profile != null) {
                UiState.Success(profile)
            } else {
                UiState.Loading
            }
        }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing user profile", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "Erro ao carregar perfil."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val srsItemsState: StateFlow<UiState<List<SrsItem>>> = repository.observeSrsItems(currentUserId)
        .map<List<SrsItem>, UiState<List<SrsItem>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing SRS items", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "Erro ao carregar revisões."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val customLessonsState: StateFlow<UiState<List<Lesson>>> = repository.observeCustomLessons(currentUserId)
        .onEach { lessons ->
            lessonCacheRepository.syncCustomLessonsCache(currentUserId, lessons)
        }
        .map<List<Lesson>, UiState<List<Lesson>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing custom lessons", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "Erro ao carregar lições IA."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val examAttemptsState: StateFlow<UiState<List<ExamAttemptDoc>>> = repository.observeExamAttempts(currentUserId)
        .map<List<ExamAttemptDoc>, UiState<List<ExamAttemptDoc>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing exam attempts", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "Erro ao carregar exames."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val cachedLessonIds: StateFlow<Set<String>> = lessonCacheRepository.observeCachedLessonIds(currentUserId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = emptySet()
        )

    val cachedCustomLessons: StateFlow<List<Lesson>> = lessonCacheRepository.observeCachedCustomLessons(currentUserId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = emptyList()
        )

    private val _isCachingOffline = MutableStateFlow(false)
    val isCachingOffline: StateFlow<Boolean> = _isCachingOffline.asStateFlow()

    val tutorMessagesState: StateFlow<UiState<List<TutorMessageDoc>>> = repository.observeTutorMessages(currentUserId)
        .map<List<TutorMessageDoc>, UiState<List<TutorMessageDoc>>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing tutor messages", rootError)
            emit(UiState.Error(rootError.localizedMessage ?: "Erro ao carregar conversação."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val isSpeaking: StateFlow<Boolean> = speechManager.isSpeaking
    val speechUiState: StateFlow<SpeechUiState> = speechRecognizer.state

    private val _selectedPathLevel = MutableStateFlow(CefrLevel.A1)
    val selectedPathLevel: StateFlow<CefrLevel> = _selectedPathLevel.asStateFlow()

    private val _lessonSession = MutableStateFlow(LessonSessionState())
    val lessonSession: StateFlow<LessonSessionState> = _lessonSession.asStateFlow()

    private val _blueprintLoadState = MutableStateFlow(BlueprintLoadState())
    val blueprintLoadState: StateFlow<BlueprintLoadState> = _blueprintLoadState.asStateFlow()

    private val _examSession = MutableStateFlow(ExamSessionState())
    val examSession: StateFlow<ExamSessionState> = _examSession.asStateFlow()

    private val _placementState = MutableStateFlow(PlacementTestState())
    val placementState: StateFlow<PlacementTestState> = _placementState.asStateFlow()

    private val _customLessonGenState = MutableStateFlow(CustomLessonGenState())
    val customLessonGenState: StateFlow<CustomLessonGenState> = _customLessonGenState.asStateFlow()

    private val _tutorChatState = MutableStateFlow(TutorChatUiState())
    val tutorChatState: StateFlow<TutorChatUiState> = _tutorChatState.asStateFlow()

    private val _srsSessionState = MutableStateFlow(SrsSessionState())
    val srsSessionState: StateFlow<SrsSessionState> = _srsSessionState.asStateFlow()

    private val _notebookLesson = MutableStateFlow<Lesson?>(null)
    val notebookLesson: StateFlow<Lesson?> = _notebookLesson.asStateFlow()

    private val _bannerMessage = MutableStateFlow<String?>(null)
    val bannerMessage: StateFlow<String?> = _bannerMessage.asStateFlow()

    fun dismissBanner() {
        _bannerMessage.value = null
    }

    fun dismissBlueprintError() {
        _blueprintLoadState.value = BlueprintLoadState()
    }

    fun selectPathLevel(level: CefrLevel) {
        _selectedPathLevel.value = level
        viewModelScope.launch {
            repository.setCurrentLevel(currentUserId, level)
        }
    }

    fun cycleDarkMode(currentPref: String) {
        val next = when (currentPref) {
            "system" -> "dark"
            "dark" -> "light"
            else -> "system"
        }
        viewModelScope.launch {
            repository.setDarkModePref(currentUserId, next)
        }
    }

    // --- Speech & Audio ---
    fun speakEnglish(text: String, slow: Boolean = false) {
        speechManager.speak(text, slow)
    }

    fun stopSpeaking() {
        speechManager.stop()
    }

    fun startSpeechRecognition(expectedPhrase: String) {
        speechRecognizer.startListening(expectedPhrase)
    }

    fun stopSpeechRecognition() {
        speechRecognizer.stopListening()
    }

    fun resetSpeechRecognition() {
        speechRecognizer.reset()
    }

    val isSpeechRecognitionAvailable: Boolean
        get() = speechRecognizer.isAvailable

    // --- Offline Cache Actions ---
    fun toggleLevelOfflineCache(level: CefrLevel, currentlyCached: Boolean) {
        if (_isCachingOffline.value) return
        _isCachingOffline.value = true
        viewModelScope.launch {
            try {
                if (currentlyCached) {
                    lessonCacheRepository.removeLevelCache(level)
                } else {
                    lessonCacheRepository.cacheLevelLessons(level)
                }
            } finally {
                _isCachingOffline.value = false
            }
        }
    }

    fun cacheAllLevelsOffline() {
        if (_isCachingOffline.value) return
        _isCachingOffline.value = true
        viewModelScope.launch {
            try {
                lessonCacheRepository.cacheAllCurriculumLessons()
            } finally {
                _isCachingOffline.value = false
            }
        }
    }

    // --- Dynamic 1,200-Lesson Engine (Room Cache -> Bundled -> Gemini AI -> Room) ---
    fun openBlueprintLesson(blueprint: LessonBlueprint, forNotebookOnly: Boolean = false) {
        blueprintLoadJob?.cancel()
        blueprintLoadJob = viewModelScope.launch {
            // 1. Check Room cache first for instant offline loading
            val cached = lessonCacheRepository.getCachedLessonById(blueprint.id)
            if (cached != null) {
                val enriched = CurriculumRepository.enrichWithBlueprint(cached)
                if (forNotebookOnly) openNotebookLesson(enriched) else startLesson(enriched)
                return@launch
            }

            // 2. Check preloaded bundled starter lessons
            val bundled = CurriculumRepository.findLessonById(blueprint.id)
            if (bundled != null) {
                lessonCacheRepository.cacheSingleLesson(bundled, currentUserId)
                if (forNotebookOnly) openNotebookLesson(bundled) else startLesson(bundled)
                return@launch
            }

            // 3. Dynamically generate via Gemini AI and persist in Room for offline reuse
            _blueprintLoadState.value = BlueprintLoadState(
                isLoading = true,
                blueprintTitle = blueprint.title,
                lessonNumberInLevel = blueprint.lessonNumberInLevel,
                errorMessage = null
            )
            try {
                val generated = geminiService.generateBlueprintLesson(blueprint)
                val enriched = CurriculumRepository.enrichWithBlueprint(generated)
                lessonCacheRepository.cacheSingleLesson(enriched, currentUserId)
                _blueprintLoadState.value = BlueprintLoadState()
                if (forNotebookOnly) openNotebookLesson(enriched) else startLesson(enriched)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Failed to generate blueprint lesson ${blueprint.id}", e)
                _blueprintLoadState.value = BlueprintLoadState(
                    isLoading = false,
                    blueprintTitle = blueprint.title,
                    lessonNumberInLevel = blueprint.lessonNumberInLevel,
                    errorMessage = e.localizedMessage
                        ?: "Sem conexão para gerar esta aula pela primeira vez. Conecte-se para baixá-la e guardá-la offline."
                )
            }
        }
    }

    fun openLessonById(lessonId: String) {
        val custom = (customLessonsState.value as? UiState.Success)?.data
            ?: cachedCustomLessons.value
        val customMatch = custom.firstOrNull { it.id == lessonId }
        if (customMatch != null) {
            startLesson(CurriculumRepository.enrichWithBlueprint(customMatch))
            return
        }
        val bp = CurriculumCatalog.findBlueprintById(lessonId)
        if (bp != null) {
            openBlueprintLesson(bp, forNotebookOnly = false)
            return
        }
        val bundled = CurriculumRepository.findLessonById(lessonId, custom)
        if (bundled != null) {
            startLesson(bundled)
        }
    }

    // --- Notebook ---
    fun openNotebookLesson(lesson: Lesson) {
        val enriched = CurriculumRepository.enrichWithBlueprint(lesson)
        _notebookLesson.value = enriched
        viewModelScope.launch {
            lessonCacheRepository.cacheSingleLesson(enriched, currentUserId)
        }
    }

    fun closeNotebookLesson() {
        speechManager.stop()
        _notebookLesson.value = null
    }

    // --- Lesson Flow (4 Mandatory Stages: Theory -> Practice -> Roleplay -> Celebration) ---
    fun startLesson(lesson: Lesson, startAtPractice: Boolean = false) {
        val enriched = CurriculumRepository.enrichWithBlueprint(lesson)
        speechManager.stop()
        speechRecognizer.reset()
        mistakeExplainJob?.cancel()
        viewModelScope.launch {
            lessonCacheRepository.cacheSingleLesson(enriched, currentUserId)
            lessonCacheRepository.markStudied(enriched.id)
        }
        val initialHearts = (profileState.value as? UiState.Success)?.data?.hearts?.toInt()?.coerceIn(1, 5) ?: 5
        val queue = enriched.exercises
        val firstEx = queue.firstOrNull()
        _lessonSession.value = prepareExerciseFields(
            LessonSessionState(
                lesson = enriched,
                stage = if (startAtPractice && queue.isNotEmpty()) LessonStage.PRACTICE else LessonStage.THEORY,
                practiceQueue = queue,
                exerciseIndex = 0,
                initialExerciseCount = queue.size,
                hearts = initialHearts
            ),
            firstEx
        )
    }

    fun closeLesson() {
        speechManager.stop()
        speechRecognizer.stopListening()
        speechRecognizer.reset()
        mistakeExplainJob?.cancel()
        _lessonSession.value = LessonSessionState()
    }

    fun startPracticeStage() {
        val session = _lessonSession.value
        val lesson = session.lesson ?: return
        val queue = lesson.exercises
        if (queue.isEmpty()) {
            enterRoleplayOrCelebration(session)
            return
        }
        speechManager.stop()
        speechRecognizer.reset()
        _lessonSession.value = prepareExerciseFields(
            session.copy(
                stage = LessonStage.PRACTICE,
                practiceQueue = queue,
                exerciseIndex = 0,
                initialExerciseCount = queue.size
            ),
            queue.firstOrNull()
        )
    }

    private fun prepareExerciseFields(state: LessonSessionState, exercise: Exercise?): LessonSessionState {
        if (exercise == null) return state
        return state.copy(
            selectedOption = null,
            wordBankSelected = emptyList(),
            shuffledWordBank = if (exercise.type == ExerciseType.WORD_BANK) exercise.wordBankTokens.shuffled() else emptyList(),
            matchLeftSelected = null,
            matchedPairs = emptySet(),
            matchRightShuffled = if (exercise.type == ExerciseType.MATCH_PAIRS) exercise.matchPairs.map { it.portuguese }.shuffled() else emptyList(),
            matchWrongPairFlash = false,
            errorCorrectionInput = "",
            answerChecked = false,
            lastAnswerCorrect = false,
            lastUserAnswerDisplay = "",
            aiMistakeExplanation = "",
            isExplainingMistake = false,
            mistakeExplainError = null
        )
    }

    fun selectMultipleChoiceOption(option: String) {
        if (_lessonSession.value.answerChecked) return
        _lessonSession.update { it.copy(selectedOption = option) }
    }

    fun addWordBankToken(token: String) {
        val s = _lessonSession.value
        if (s.answerChecked) return
        val availableCount = s.shuffledWordBank.count { it == token }
        val usedCount = s.wordBankSelected.count { it == token }
        if (usedCount < availableCount) {
            _lessonSession.update { it.copy(wordBankSelected = it.wordBankSelected + token) }
        }
    }

    fun removeWordBankTokenAt(index: Int) {
        val s = _lessonSession.value
        if (s.answerChecked || index !in s.wordBankSelected.indices) return
        val mutable = s.wordBankSelected.toMutableList()
        mutable.removeAt(index)
        _lessonSession.update { it.copy(wordBankSelected = mutable) }
    }

    fun updateErrorCorrectionInput(value: String) {
        if (_lessonSession.value.answerChecked) return
        _lessonSession.update { it.copy(errorCorrectionInput = value) }
    }

    fun selectMatchLeft(english: String) {
        val s = _lessonSession.value
        if (s.answerChecked || english in s.matchedPairs) return
        _lessonSession.update { it.copy(matchLeftSelected = english, matchWrongPairFlash = false) }
    }

    fun selectMatchRight(portuguese: String) {
        val s = _lessonSession.value
        val ex = s.currentExercise ?: return
        val left = s.matchLeftSelected ?: return
        if (s.answerChecked) return

        val pair = ex.matchPairs.firstOrNull { it.english == left }
        if (pair != null && pair.portuguese == portuguese) {
            val updatedMatched = s.matchedPairs + left
            val allDone = updatedMatched.size == ex.matchPairs.size
            _lessonSession.update {
                it.copy(
                    matchedPairs = updatedMatched,
                    matchLeftSelected = null,
                    matchWrongPairFlash = false,
                    answerChecked = allDone,
                    lastAnswerCorrect = allDone,
                    lessonExercisesAnswered = if (allDone) it.lessonExercisesAnswered + 1 else it.lessonExercisesAnswered,
                    lessonExercisesCorrect = if (allDone) it.lessonExercisesCorrect + 1 else it.lessonExercisesCorrect,
                    lastUserAnswerDisplay = if (allDone) "Todos os pares conectados!" else ""
                )
            }
        } else {
            val newHearts = (s.hearts - 1).coerceAtLeast(1)
            _lessonSession.update {
                it.copy(
                    matchLeftSelected = null,
                    matchWrongPairFlash = true,
                    hearts = newHearts,
                    wrongCount = it.wrongCount + 1
                )
            }
            viewModelScope.launch {
                repository.updateHearts(currentUserId, newHearts)
            }
        }
    }

    fun skipSpeakingExercise() {
        val s = _lessonSession.value
        val ex = s.currentExercise ?: return
        if (ex.type != ExerciseType.SPEAKING) return
        speechRecognizer.stopListening()
        speechRecognizer.reset()
        _lessonSession.update {
            it.copy(
                answerChecked = true,
                lastAnswerCorrect = true,
                lessonExercisesAnswered = it.lessonExercisesAnswered + 1,
                lessonExercisesCorrect = it.lessonExercisesCorrect + 1,
                lastUserAnswerDisplay = "Pulado (não posso falar agora)"
            )
        }
    }

    fun confirmSpeakingResult(passed: Boolean, transcript: String) {
        val s = _lessonSession.value
        val ex = s.currentExercise ?: return
        val lesson = s.lesson ?: return
        if (ex.type != ExerciseType.SPEAKING || s.answerChecked) return
        handleExerciseEvaluation(
            session = s,
            lesson = lesson,
            exercise = ex,
            isCorrect = passed,
            userAnswerDisplay = transcript
        )
    }

    fun submitCurrentExercise() {
        val s = _lessonSession.value
        val lesson = s.lesson ?: return
        val ex = s.currentExercise ?: return
        if (s.answerChecked) return

        val (isCorrect, userAnswer) = when (ex.type) {
            ExerciseType.MULTIPLE_CHOICE, ExerciseType.LISTENING -> {
                val chosen = s.selectedOption ?: return
                val correct = normalizeAnswer(chosen) == normalizeAnswer(ex.correctAnswer) ||
                    ex.acceptableAnswers.any { normalizeAnswer(it) == normalizeAnswer(chosen) }
                correct to chosen
            }

            ExerciseType.WORD_BANK -> {
                if (s.wordBankSelected.isEmpty()) return
                val built = s.wordBankSelected.joinToString(" ")
                val normBuilt = normalizeAnswer(built)
                val correct = normBuilt == normalizeAnswer(ex.correctAnswer) ||
                    ex.acceptableAnswers.any { normalizeAnswer(it) == normBuilt }
                correct to built
            }

            ExerciseType.ERROR_CORRECTION -> {
                if (s.selectedOption != null) {
                    val chosen = s.selectedOption
                    val correct = normalizeAnswer(chosen) == normalizeAnswer(ex.correctAnswer) ||
                        ex.acceptableAnswers.any { normalizeAnswer(it) == normalizeAnswer(chosen) }
                    correct to chosen
                } else {
                    val typed = s.errorCorrectionInput.trim()
                    if (typed.isBlank()) return
                    val normTyped = normalizeAnswer(typed)
                    val correct = normTyped == normalizeAnswer(ex.correctAnswer) ||
                        ex.acceptableAnswers.any { normalizeAnswer(it) == normTyped }
                    correct to typed
                }
            }

            ExerciseType.MATCH_PAIRS -> {
                val done = s.matchedPairs.size == ex.matchPairs.size
                done to "${s.matchedPairs.size}/${ex.matchPairs.size}"
            }

            ExerciseType.SPEAKING -> {
                val st = speechRecognizer.state.value
                if (st is SpeechUiState.Result) {
                    st.passed to st.transcript
                } else {
                    return
                }
            }
        }

        handleExerciseEvaluation(s, lesson, ex, isCorrect, userAnswer)
    }

    private fun handleExerciseEvaluation(
        session: LessonSessionState,
        lesson: Lesson,
        exercise: Exercise,
        isCorrect: Boolean,
        userAnswerDisplay: String
    ) {
        val newHearts = if (isCorrect) session.hearts else (session.hearts - 1).coerceAtLeast(1)
        _lessonSession.update {
            it.copy(
                answerChecked = true,
                lastAnswerCorrect = isCorrect,
                lastUserAnswerDisplay = userAnswerDisplay,
                hearts = newHearts,
                wrongCount = if (isCorrect) it.wrongCount else it.wrongCount + 1,
                lessonExercisesAnswered = it.lessonExercisesAnswered + 1,
                lessonExercisesCorrect = if (isCorrect) it.lessonExercisesCorrect + 1 else it.lessonExercisesCorrect
            )
        }
        if (!isCorrect) {
            viewModelScope.launch {
                repository.updateHearts(currentUserId, newHearts)
                repository.recordMistakeForSrs(
                    userId = currentUserId,
                    exerciseId = exercise.id,
                    lessonId = lesson.id,
                    cefrLevel = lesson.cefrLevel,
                    prompt = exercise.prompt.ifBlank { exercise.instructionPt },
                    correctAnswer = exercise.correctAnswer,
                    userWrongAnswer = userAnswerDisplay,
                    ruleSummary = exercise.explanationPt.ifBlank { exercise.grammarRuleRef }
                )
            }
        }
    }

    fun requestAiMistakeExplanation() {
        val s = _lessonSession.value
        val lesson = s.lesson ?: return
        val ex = s.currentExercise ?: return
        if (s.isExplainingMistake) return

        mistakeExplainJob?.cancel()
        _lessonSession.update {
            it.copy(
                isExplainingMistake = true,
                aiMistakeExplanation = "",
                mistakeExplainError = null
            )
        }

        mistakeExplainJob = viewModelScope.launch {
            try {
                geminiService.explainMistakeStream(
                    level = lesson.cefrLevel,
                    prompt = ex.prompt,
                    correctAnswer = ex.correctAnswer,
                    userAnswer = s.lastUserAnswerDisplay,
                    ruleSummary = ex.explanationPt
                ).collect { text ->
                    _lessonSession.update {
                        it.copy(aiMistakeExplanation = text)
                    }
                }
                _lessonSession.update { it.copy(isExplainingMistake = false) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _lessonSession.update {
                    it.copy(
                        isExplainingMistake = false,
                        mistakeExplainError = e.localizedMessage ?: "Não foi possível gerar explicação agora."
                    )
                }
            }
        }
    }

    fun advanceToNextExercise() {
        val s = _lessonSession.value
        val lesson = s.lesson ?: return
        speechManager.stop()
        speechRecognizer.reset()
        mistakeExplainJob?.cancel()

        // Re-queue missed exercises to the end of the practice queue until mastered
        val currentEx = s.currentExercise
        val updatedQueue = if (!s.lastAnswerCorrect && currentEx != null && s.practiceQueue.size < 30) {
            s.practiceQueue + currentEx
        } else {
            s.practiceQueue
        }

        val nextIdx = s.exerciseIndex + 1
        if (nextIdx < updatedQueue.size) {
            _lessonSession.value = prepareExerciseFields(
                s.copy(
                    practiceQueue = updatedQueue,
                    exerciseIndex = nextIdx
                ),
                updatedQueue[nextIdx]
            )
        } else {
            enterRoleplayOrCelebration(s.copy(practiceQueue = updatedQueue))
        }
    }

    private fun enterRoleplayOrCelebration(session: LessonSessionState) {
        val lesson = session.lesson ?: return
        val scenario = lesson.roleplayScenario
        if (scenario != null) {
            val openingMsg = RoleplayMessage(
                id = "rp_0",
                isUser = false,
                textEn = scenario.openingLineEn,
                translationPt = scenario.openingTranslationPt
            )
            _lessonSession.value = session.copy(
                stage = LessonStage.ROLEPLAY,
                roleplayMessages = listOf(openingMsg),
                roleplayTurnCount = 0,
                isSendingRoleplay = false,
                roleplayError = null,
                visibleRoleplayTranslationIds = emptySet()
            )
        } else {
            completeLessonToCelebration(session)
        }
    }

    fun toggleRoleplayTranslation(messageId: String) {
        _lessonSession.update { state ->
            val next = if (messageId in state.visibleRoleplayTranslationIds) {
                state.visibleRoleplayTranslationIds - messageId
            } else {
                state.visibleRoleplayTranslationIds + messageId
            }
            state.copy(visibleRoleplayTranslationIds = next)
        }
    }

    fun sendRoleplayMessage(rawInput: String) {
        val s = _lessonSession.value
        val lesson = s.lesson ?: return
        val text = rawInput.trim()
        if (text.isBlank() || s.isSendingRoleplay || s.stage != LessonStage.ROLEPLAY) return

        val nextTurn = s.roleplayTurnCount + 1
        val userMsg = RoleplayMessage(
            id = "rp_u_${System.currentTimeMillis()}",
            isUser = true,
            textEn = text
        )
        val historyPairs = s.roleplayMessages.map { (if (it.isUser) "user" else "model") to it.textEn }

        _lessonSession.update {
            it.copy(
                roleplayMessages = it.roleplayMessages + userMsg,
                isSendingRoleplay = true,
                roleplayError = null
            )
        }

        viewModelScope.launch {
            try {
                val reply = geminiService.sendRoleplayTurn(
                    lesson = lesson,
                    history = historyPairs,
                    userMessage = text,
                    turnNumber = nextTurn
                )
                val aiMsg = RoleplayMessage(
                    id = "rp_a_${System.currentTimeMillis()}",
                    isUser = false,
                    textEn = reply.replyEn,
                    translationPt = reply.translationPt,
                    correctionPt = reply.correctionPt
                )
                _lessonSession.update { st ->
                    st.copy(
                        roleplayMessages = st.roleplayMessages + aiMsg,
                        roleplayTurnCount = nextTurn,
                        isSendingRoleplay = false
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _lessonSession.update { st ->
                    st.copy(
                        isSendingRoleplay = false,
                        roleplayError = e.localizedMessage ?: "Falha de conexão no roleplay."
                    )
                }
            }
        }
    }

    fun finishRoleplayStage() {
        val s = _lessonSession.value
        if (s.roleplayTurnCount < REQUIRED_ROLEPLAY_TURNS) return
        completeLessonToCelebration(s)
    }

    private fun completeLessonToCelebration(session: LessonSessionState) {
        val lesson = session.lesson ?: return
        val bonus = if (session.wrongCount == 0) 15 else 0
        val totalXp = lesson.xpReward + bonus
        _lessonSession.value = session.copy(
            stage = LessonStage.CELEBRATION,
            xpEarned = totalXp,
            isSavingCompletion = true
        )
        val currentProfile = (profileState.value as? UiState.Success)?.data ?: UserProgress(userId = currentUserId)
        viewModelScope.launch {
            repository.completeLesson(
                userId = currentUserId,
                lessonId = lesson.id,
                xpEarned = totalXp,
                heartsRemaining = session.hearts,
                wordsRewardCount = lesson.wordsRewardCount,
                exercisesAnsweredDelta = session.lessonExercisesAnswered,
                exercisesCorrectDelta = session.lessonExercisesCorrect,
                currentProfile = currentProfile
            )
            _lessonSession.update { it.copy(isSavingCompletion = false) }
        }
    }

    private fun normalizeAnswer(raw: String): String =
        raw.trim()
            .lowercase()
            .replace(Regex("[.?!,;:\"'`]"), "")
            .replace(Regex("\\s+"), " ")

    // --- Level Final Certification Exam (25 Questions, 4 Blocks, >=80% & No Zeroed Block) ---
    fun startLevelExam(level: CefrLevel, profile: UserProgress) {
        val levelPrefix = "${level.code.lowercase()}_"
        val pendingRemediation = profile.remediationLessonIds.filter { it.startsWith(levelPrefix) }
        if (pendingRemediation.isNotEmpty()) {
            _bannerMessage.value = "Antes de refazer o Exame ${level.code}, conclua as ${pendingRemediation.size} aula(s) de revisão obrigatória destacadas na trilha."
            return
        }
        val questions = LevelExamRepository.questionsForLevel(level)
        speechManager.stop()
        _examSession.value = ExamSessionState(
            isActive = true,
            level = level,
            questions = questions,
            currentIndex = 0
        )
    }

    fun closeExam() {
        speechManager.stop()
        _examSession.value = ExamSessionState()
    }

    fun selectExamOption(questionId: String, optionIndex: Int) {
        _examSession.update { state ->
            state.copy(selectedOptions = state.selectedOptions + (questionId to optionIndex))
        }
    }

    fun updateExamWriting(questionId: String, text: String) {
        _examSession.update { state ->
            state.copy(writingInputs = state.writingInputs + (questionId to text))
        }
    }

    fun goToExamQuestion(index: Int) {
        _examSession.update { state ->
            if (index in state.questions.indices) state.copy(currentIndex = index) else state
        }
    }

    fun nextOrSubmitExam() {
        val state = _examSession.value
        if (state.isSubmitting || state.resultSummary != null) return
        val nextIdx = state.currentIndex + 1
        if (nextIdx < state.questions.size) {
            _examSession.update { it.copy(currentIndex = nextIdx) }
        } else {
            submitLevelExam()
        }
    }

    fun submitLevelExam() {
        val state = _examSession.value
        if (state.isSubmitting || state.questions.isEmpty()) return

        speechManager.stop()
        _examSession.update { it.copy(isSubmitting = true, submitError = null) }

        viewModelScope.launch {
            try {
                val writingQuestions = state.questions.filter { it.block == ExamBlockType.WRITING }
                var grammarScore = 0
                var readingScore = 0
                var listeningScore = 0
                val missedModules = mutableSetOf<Int>()

                state.questions.forEach { q ->
                    when (q.block) {
                        ExamBlockType.GRAMMAR -> {
                            if (state.selectedOptions[q.id] == q.correctIndex) grammarScore++
                            else missedModules.add(q.relatedModuleNumber)
                        }
                        ExamBlockType.READING -> {
                            if (state.selectedOptions[q.id] == q.correctIndex) readingScore++
                            else missedModules.add(q.relatedModuleNumber)
                        }
                        ExamBlockType.LISTENING -> {
                            if (state.selectedOptions[q.id] == q.correctIndex) listeningScore++
                            else missedModules.add(q.relatedModuleNumber)
                        }
                        ExamBlockType.WRITING -> Unit
                    }
                }

                val breakdown = "Gramática $grammarScore/8, Leitura $readingScore/6, Listening $listeningScore/6"
                val (writingEvals, diagnosticSummaryPt) = geminiService.evaluateExamWritingAndDiagnose(
                    level = state.level,
                    writingQuestions = writingQuestions,
                    userAnswers = state.writingInputs,
                    objectiveBreakdown = breakdown,
                    missedModules = missedModules.sorted()
                )

                val summary = LevelExamRepository.evaluateExam(
                    level = state.level,
                    selectedObjectiveOptions = state.selectedOptions,
                    writingEvaluations = writingEvals
                )

                val currentProfile = (profileState.value as? UiState.Success)?.data
                    ?: UserProgress(userId = currentUserId)
                repository.saveExamResult(
                    userId = currentUserId,
                    summary = summary,
                    diagnosticSummaryPt = diagnosticSummaryPt,
                    currentProfile = currentProfile
                )

                if (summary.passed) {
                    val nextIdx = state.level.ordinal + 1
                    if (nextIdx < CefrLevel.entries.size) {
                        val nextLvl = CefrLevel.entries[nextIdx]
                        _selectedPathLevel.value = nextLvl
                    }
                }

                _examSession.update {
                    it.copy(
                        isSubmitting = false,
                        resultSummary = summary,
                        diagnosticSummaryPt = diagnosticSummaryPt
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "Failed to submit exam", e)
                _examSession.update {
                    it.copy(
                        isSubmitting = false,
                        submitError = e.localizedMessage
                            ?: "Erro ao corrigir a etapa de escrita com a IA. Verifique a conexão e tente novamente."
                    )
                }
            }
        }
    }

    // --- Placement Test ---
    fun startPlacementTest() {
        _placementState.value = PlacementTestState(isActive = true)
    }

    fun closePlacementTest() {
        _placementState.value = PlacementTestState()
    }

    fun selectPlacementOption(index: Int) {
        _placementState.update { it.copy(selectedOptionIndex = index) }
    }

    fun submitPlacementAnswer() {
        val state = _placementState.value
        val questions = CurriculumRepository.placementQuestions
        val q = questions.getOrNull(state.questionIndex) ?: return
        val selected = state.selectedOptionIndex ?: return

        val updatedMap = state.correctByLevel.toMutableMap()
        if (selected == q.correctIndex) {
            updatedMap[q.targetLevel] = (updatedMap[q.targetLevel] ?: 0) + 1
        }

        val nextIdx = state.questionIndex + 1
        if (nextIdx < questions.size) {
            _placementState.update {
                it.copy(
                    questionIndex = nextIdx,
                    selectedOptionIndex = null,
                    correctByLevel = updatedMap
                )
            }
        } else {
            val placed = CurriculumRepository.evaluatePlacementLevel(updatedMap)
            _placementState.update {
                it.copy(
                    correctByLevel = updatedMap,
                    isFinished = true,
                    placedLevel = placed,
                    isSaving = true
                )
            }
            viewModelScope.launch {
                repository.applyPlacementResult(currentUserId, placed)
                _selectedPathLevel.value = placed
                _tutorChatState.update { it.copy(selectedLevel = placed) }
                _placementState.update { it.copy(isSaving = false) }
            }
        }
    }

    // --- Custom AI Lesson Generator ---
    fun openCustomLessonDialog(defaultLevel: CefrLevel) {
        _customLessonGenState.value = CustomLessonGenState(
            isDialogOpen = true,
            targetLevel = defaultLevel
        )
    }

    fun closeCustomLessonDialog() {
        if (_customLessonGenState.value.isGenerating) return
        _customLessonGenState.update { it.copy(isDialogOpen = false, errorMessage = null) }
    }

    fun updateCustomLessonTopic(topic: String) {
        _customLessonGenState.update { it.copy(topicInput = topic, errorMessage = null) }
    }

    fun updateCustomLessonLevel(level: CefrLevel) {
        _customLessonGenState.update { it.copy(targetLevel = level) }
    }

    fun generateAndSaveCustomLesson() {
        val st = _customLessonGenState.value
        val cleanTopic = st.topicInput.trim()
        if (cleanTopic.length < 3) {
            _customLessonGenState.update { it.copy(errorMessage = "Digite um tema (ex: Entrevista em TI, Viagem de Trem).") }
            return
        }
        _customLessonGenState.update { it.copy(isGenerating = true, errorMessage = null) }
        viewModelScope.launch {
            try {
                val lesson = geminiService.generateCustomLesson(st.targetLevel, cleanTopic)
                val saveRes = repository.saveCustomLesson(currentUserId, lesson)
                if (saveRes.isSuccess) {
                    lessonCacheRepository.cacheSingleLesson(lesson, currentUserId)
                    _customLessonGenState.value = CustomLessonGenState(isDialogOpen = false)
                    startLesson(lesson)
                } else {
                    _customLessonGenState.update {
                        it.copy(
                            isGenerating = false,
                            errorMessage = saveRes.exceptionOrNull()?.localizedMessage ?: "Erro ao salvar lição."
                        )
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _customLessonGenState.update {
                    it.copy(
                        isGenerating = false,
                        errorMessage = e.localizedMessage ?: "Não foi possível gerar a lição agora."
                    )
                }
            }
        }
    }

    fun deleteCustomLesson(lessonId: String) {
        viewModelScope.launch {
            repository.deleteCustomLesson(currentUserId, lessonId)
            lessonCacheRepository.removeCustomLesson(currentUserId, lessonId)
        }
    }

    // --- AI Tutor Conversation ---
    fun setTutorLevel(level: CefrLevel) {
        _tutorChatState.update { it.copy(selectedLevel = level) }
    }

    fun toggleTutorTranslation(messageId: String) {
        _tutorChatState.update { state ->
            val next = if (messageId in state.visibleTranslationIds) {
                state.visibleTranslationIds - messageId
            } else {
                state.visibleTranslationIds + messageId
            }
            state.copy(visibleTranslationIds = next)
        }
    }

    fun sendTutorMessage(rawMessage: String) {
        val message = rawMessage.trim()
        if (message.isBlank() || _tutorChatState.value.isSending) return
        val level = _tutorChatState.value.selectedLevel
        val history = (tutorMessagesState.value as? UiState.Success)?.data.orEmpty()

        _tutorChatState.update { it.copy(isSending = true, errorMessage = null) }
        viewModelScope.launch {
            try {
                repository.addTutorMessage(
                    userId = currentUserId,
                    cefrLevel = level,
                    role = "user",
                    text = message
                )
                val reply = geminiService.sendTutorMessage(level, history, message)
                repository.addTutorMessage(
                    userId = currentUserId,
                    cefrLevel = level,
                    role = "assistant",
                    text = reply.replyEn,
                    correction = reply.correctionPt,
                    translationPt = reply.translationPt
                )
                _tutorChatState.update { it.copy(isSending = false) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _tutorChatState.update {
                    it.copy(
                        isSending = false,
                        errorMessage = e.localizedMessage ?: "Erro ao conversar com o Tutor IA."
                    )
                }
            }
        }
    }

    fun clearTutorChat() {
        val ids = (tutorMessagesState.value as? UiState.Success)?.data?.map { it.id }.orEmpty()
        if (ids.isEmpty()) return
        viewModelScope.launch {
            repository.clearTutorMessages(currentUserId, ids)
        }
    }

    // --- SRS Smart Review ---
    fun revealSrsAnswer() {
        _srsSessionState.update { it.copy(isAnswerRevealed = true) }
    }

    fun answerSrsCard(item: SrsItem, remembered: Boolean, totalDueCount: Int) {
        srsExplainJob?.cancel()
        viewModelScope.launch {
            repository.updateSrsReviewResult(
                userId = currentUserId,
                itemId = item.id,
                remembered = remembered,
                currentBox = item.box
            )
            _srsSessionState.update {
                val nextIdx = if (totalDueCount <= 1) 0 else it.currentIndex % (totalDueCount - 1).coerceAtLeast(1)
                SrsSessionState(currentIndex = nextIdx)
            }
        }
    }

    fun explainSrsItemWithAi(item: SrsItem) {
        if (_srsSessionState.value.isExplainingAi) return
        srsExplainJob?.cancel()
        _srsSessionState.update {
            it.copy(isExplainingAi = true, streamingExplanation = "", errorMessage = null)
        }
        srsExplainJob = viewModelScope.launch {
            try {
                var finalText = ""
                geminiService.explainMistakeStream(
                    level = CefrLevel.fromCode(item.cefrLevel),
                    prompt = item.prompt,
                    correctAnswer = item.correctAnswer,
                    userAnswer = item.userWrongAnswer,
                    ruleSummary = item.ruleSummary
                ).collect { chunk ->
                    finalText = chunk
                    _srsSessionState.update { it.copy(streamingExplanation = chunk) }
                }
                if (finalText.isNotBlank()) {
                    repository.saveSrsAiExplanation(currentUserId, item.id, finalText)
                }
                _srsSessionState.update { it.copy(isExplainingAi = false) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _srsSessionState.update {
                    it.copy(
                        isExplainingAi = false,
                        errorMessage = e.localizedMessage ?: "Erro ao gerar explicação IA."
                    )
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        speechManager.shutdown()
        speechRecognizer.destroyRecognizer()
    }
}
