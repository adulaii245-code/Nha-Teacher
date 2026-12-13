package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.RoleplayScenario
import com.example.speech.SpeechUiState
import com.example.ui.LessonSessionState
import com.example.ui.LessonStage
import com.example.ui.RoleplayMessage
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.theme.CoralError
import com.example.ui.theme.GoldAccent

@Composable
fun LessonScreen(
    session: LessonSessionState,
    speechUiState: SpeechUiState,
    onClose: () -> Unit,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onStartPractice: () -> Unit,
    onSelectOption: (String) -> Unit,
    onAddWordToken: (String) -> Unit,
    onRemoveWordTokenAt: (Int) -> Unit,
    onSelectMatchLeft: (String) -> Unit,
    onSelectMatchRight: (String) -> Unit,
    onUpdateErrorInput: (String) -> Unit,
    onStartSpeech: (String) -> Unit,
    onStopSpeech: () -> Unit,
    onConfirmSpeakingResult: (Boolean, String) -> Unit,
    onSkipSpeaking: () -> Unit,
    onSubmitExercise: () -> Unit,
    onExplainMistakeAi: () -> Unit,
    onNextExercise: () -> Unit,
    onSendRoleplayMessage: (String) -> Unit,
    onToggleRoleplayTranslation: (String) -> Unit,
    onFinishRoleplay: () -> Unit
) {
    val lesson = session.lesson ?: return

    BackHandler {
        onClose()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("close_lesson_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = "Fechar lição")
                }

                val progress = when (session.stage) {
                    LessonStage.THEORY -> 0.1f
                    LessonStage.PRACTICE -> {
                        val total = session.practiceQueue.size.coerceAtLeast(1)
                        0.15f + (0.55f * (session.exerciseIndex.toFloat() / total.toFloat()))
                    }
                    LessonStage.ROLEPLAY -> {
                        0.72f + (0.25f * (session.roleplayTurnCount.coerceAtMost(3) / 3f))
                    }
                    LessonStage.CELEBRATION -> 1f
                }

                LinearProgressIndicator(
                    progress = { progress },
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(999.dp))
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(end = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = "Vidas restantes",
                        tint = CoralError,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "${session.hearts}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = CoralError
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .navigationBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            when (session.stage) {
                LessonStage.THEORY -> {
                    Column(
                        modifier = Modifier
                            .widthIn(max = 720.dp)
                            .fillMaxSize()
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.padding(bottom = 12.dp)
                            ) {
                                Text(
                                    text = "ETAPA 1 DE 4 • AULA TEÓRICA COMPLETA",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            TheoryContentView(lesson = lesson, onSpeak = onSpeak)
                        }

                        Surface(
                            tonalElevation = 4.dp,
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = onStartPractice,
                                enabled = lesson.exercises.isNotEmpty(),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .height(54.dp)
                                    .testTag("start_practice_button")
                            ) {
                                Text(
                                    text = "Ir para Treino (${lesson.exercises.size} exercícios)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.width(8.dp))
                                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                            }
                        }
                    }
                }

                LessonStage.PRACTICE -> {
                    val exercise = session.currentExercise ?: return@Box
                    PracticeStageContent(
                        session = session,
                        exercise = exercise,
                        totalExercises = session.practiceQueue.size,
                        hasRoleplayNext = lesson.roleplayScenario != null,
                        speechUiState = speechUiState,
                        onSpeak = onSpeak,
                        onSelectOption = onSelectOption,
                        onAddWordToken = onAddWordToken,
                        onRemoveWordTokenAt = onRemoveWordTokenAt,
                        onSelectMatchLeft = onSelectMatchLeft,
                        onSelectMatchRight = onSelectMatchRight,
                        onUpdateErrorInput = onUpdateErrorInput,
                        onStartSpeech = onStartSpeech,
                        onStopSpeech = onStopSpeech,
                        onConfirmSpeakingResult = onConfirmSpeakingResult,
                        onSkipSpeaking = onSkipSpeaking,
                        onSubmitExercise = onSubmitExercise,
                        onExplainMistakeAi = onExplainMistakeAi,
                        onNextExercise = onNextExercise
                    )
                }

                LessonStage.ROLEPLAY -> {
                    RoleplayStageContent(
                        lessonTitle = lesson.title,
                        scenario = lesson.roleplayScenario,
                        messages = session.roleplayMessages,
                        turnCount = session.roleplayTurnCount,
                        isSending = session.isSendingRoleplay,
                        errorMessage = session.roleplayError,
                        visibleTranslationIds = session.visibleRoleplayTranslationIds,
                        onSpeak = onSpeak,
                        onSendMessage = onSendRoleplayMessage,
                        onToggleTranslation = onToggleRoleplayTranslation,
                        onFinishRoleplay = onFinishRoleplay
                    )
                }

                LessonStage.CELEBRATION -> {
                    CelebrationStageContent(
                        lessonTitle = lesson.title,
                        xpEarned = session.xpEarned,
                        wordsEarned = lesson.wordsRewardCount,
                        exercisesAnswered = session.lessonExercisesAnswered,
                        exercisesCorrect = session.lessonExercisesCorrect,
                        heartsRemaining = session.hearts,
                        wrongCount = session.wrongCount,
                        isSaving = session.isSavingCompletion,
                        onFinish = onClose
                    )
                }
            }
        }
    }
}

@Composable
private fun PracticeStageContent(
    session: LessonSessionState,
    exercise: Exercise,
    totalExercises: Int,
    hasRoleplayNext: Boolean,
    speechUiState: SpeechUiState,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onSelectOption: (String) -> Unit,
    onAddWordToken: (String) -> Unit,
    onRemoveWordTokenAt: (Int) -> Unit,
    onSelectMatchLeft: (String) -> Unit,
    onSelectMatchRight: (String) -> Unit,
    onUpdateErrorInput: (String) -> Unit,
    onStartSpeech: (String) -> Unit,
    onStopSpeech: () -> Unit,
    onConfirmSpeakingResult: (Boolean, String) -> Unit,
    onSkipSpeaking: () -> Unit,
    onSubmitExercise: () -> Unit,
    onExplainMistakeAi: () -> Unit,
    onNextExercise: () -> Unit
) {
    // Auto-play listening audio when entering a LISTENING exercise
    LaunchedEffect(exercise.id, session.exerciseIndex) {
        if (exercise.type == ExerciseType.LISTENING && exercise.audioText.isNotBlank()) {
            onSpeak(exercise.audioText, false)
        }
    }

    Column(
        modifier = Modifier
            .widthIn(max = 720.dp)
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "ETAPA 2 DE 4 • ${exercise.type.labelPt}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = "Exercício ${session.exerciseIndex + 1} de $totalExercises",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (session.exerciseIndex >= session.initialExerciseCount) {
                Surface(
                    color = GoldAccent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Questão reenviada para fixação — responda corretamente para avançar.",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = GoldAccent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Text(
                text = exercise.instructionPt,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            when (exercise.type) {
                ExerciseType.MULTIPLE_CHOICE -> {
                    PromptCard(
                        prompt = exercise.prompt,
                        audioText = exercise.audioText.ifBlank { null },
                        onSpeak = onSpeak
                    )
                    OptionsList(
                        options = exercise.options,
                        selectedOption = session.selectedOption,
                        answerChecked = session.answerChecked,
                        correctAnswer = exercise.correctAnswer,
                        onSelectOption = onSelectOption
                    )
                }

                ExerciseType.LISTENING -> {
                    ListeningAudioCard(
                        audioText = exercise.audioText.ifBlank { exercise.prompt },
                        onSpeak = onSpeak
                    )
                    if (exercise.prompt.isNotBlank()) {
                        Text(
                            text = exercise.prompt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    OptionsList(
                        options = exercise.options,
                        selectedOption = session.selectedOption,
                        answerChecked = session.answerChecked,
                        correctAnswer = exercise.correctAnswer,
                        onSelectOption = onSelectOption
                    )
                }

                ExerciseType.WORD_BANK -> {
                    PromptCard(
                        prompt = exercise.prompt,
                        audioText = exercise.audioText.ifBlank { null },
                        onSpeak = onSpeak
                    )
                    WordBankBuilder(
                        shuffledTokens = session.shuffledWordBank,
                        selectedTokens = session.wordBankSelected,
                        answerChecked = session.answerChecked,
                        onAddToken = onAddWordToken,
                        onRemoveWordTokenAt = onRemoveWordTokenAt
                    )
                }

                ExerciseType.MATCH_PAIRS -> {
                    MatchPairsBoard(
                        exercise = exercise,
                        matchLeftSelected = session.matchLeftSelected,
                        matchedPairs = session.matchedPairs,
                        shuffledRight = session.matchRightShuffled,
                        wrongFlash = session.matchWrongPairFlash,
                        onSelectLeft = onSelectMatchLeft,
                        onSelectRight = onSelectMatchRight
                    )
                }

                ExerciseType.SPEAKING -> {
                    SpeakingExerciseView(
                        phrase = exercise.audioText.ifBlank { exercise.correctAnswer },
                        promptPt = exercise.prompt,
                        speechUiState = speechUiState,
                        answerChecked = session.answerChecked,
                        onSpeak = onSpeak,
                        onStartSpeech = onStartSpeech,
                        onStopSpeech = onStopSpeech,
                        onConfirmResult = onConfirmSpeakingResult,
                        onSkipSpeaking = onSkipSpeaking
                    )
                }

                ExerciseType.ERROR_CORRECTION -> {
                    PromptCard(
                        prompt = exercise.prompt,
                        audioText = null,
                        onSpeak = onSpeak
                    )
                    if (exercise.options.isNotEmpty()) {
                        OptionsList(
                            options = exercise.options,
                            selectedOption = session.selectedOption,
                            answerChecked = session.answerChecked,
                            correctAnswer = exercise.correctAnswer,
                            onSelectOption = onSelectOption
                        )
                    } else {
                        OutlinedTextField(
                            value = session.errorCorrectionInput,
                            onValueChange = onUpdateErrorInput,
                            enabled = !session.answerChecked,
                            label = { Text("Digite a frase corrigida em inglês") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("error_correction_input")
                        )
                    }
                }
            }

            // Stage 3 Feedback Card when checked
            AnimatedVisibility(visible = session.answerChecked) {
                FeedbackExplanationCard(
                    isCorrect = session.lastAnswerCorrect,
                    correctAnswer = exercise.correctAnswer,
                    explanationPt = exercise.explanationPt,
                    aiExplanation = session.aiMistakeExplanation,
                    isExplainingAi = session.isExplainingMistake,
                    aiExplainError = session.mistakeExplainError,
                    onRequestAiExplain = onExplainMistakeAi
                )
            }
        }

        // Bottom Check / Continue Bar
        Surface(
            tonalElevation = 6.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                if (session.answerChecked) {
                    Button(
                        onClick = onNextExercise,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (session.lastAnswerCorrect) MaterialTheme.colorScheme.primary else CoralError
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("next_exercise_button")
                    ) {
                        Text(
                            text = when {
                                !session.lastAnswerCorrect -> "Continuar (voltará no final)"
                                session.exerciseIndex + 1 < totalExercises -> "Continuar"
                                hasRoleplayNext -> "Ir para Roleplay IA (Etapa 3)"
                                else -> "Concluir Lição"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                } else {
                    val canCheck = when (exercise.type) {
                        ExerciseType.MULTIPLE_CHOICE, ExerciseType.LISTENING -> session.selectedOption != null
                        ExerciseType.WORD_BANK -> session.wordBankSelected.isNotEmpty()
                        ExerciseType.ERROR_CORRECTION ->
                            if (exercise.options.isNotEmpty()) session.selectedOption != null else session.errorCorrectionInput.isNotBlank()
                        ExerciseType.MATCH_PAIRS -> session.matchedPairs.size == exercise.matchPairs.size
                        ExerciseType.SPEAKING -> speechUiState is SpeechUiState.Result
                    }
                    if (exercise.type != ExerciseType.MATCH_PAIRS) {
                        Button(
                            onClick = onSubmitExercise,
                            enabled = canCheck,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("check_answer_button")
                        ) {
                            Text(
                                text = "Verificar Resposta",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PromptCard(
    prompt: String,
    audioText: String?,
    onSpeak: (String, Boolean) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = prompt,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            if (audioText != null) {
                IconButton(
                    onClick = { onSpeak(audioText, false) },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "Ouvir enunciado",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
private fun ListeningAudioCard(
    audioText: String,
    onSpeak: (String, Boolean) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
        ),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { onSpeak(audioText, false) },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("listening_play_normal")
            ) {
                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Ouvir Normal", fontWeight = FontWeight.Bold)
            }
            OutlinedButton(
                onClick = { onSpeak(audioText, true) },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("listening_play_slow")
            ) {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Devagar", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun OptionsList(
    options: List<String>,
    selectedOption: String?,
    answerChecked: Boolean,
    correctAnswer: String,
    onSelectOption: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        options.forEachIndexed { idx, opt ->
            val isSelected = selectedOption == opt
            val isRight = opt.trim().equals(correctAnswer.trim(), ignoreCase = true)
            val bgColor = when {
                answerChecked && isRight -> MaterialTheme.colorScheme.primaryContainer
                answerChecked && isSelected && !isRight -> MaterialTheme.colorScheme.errorContainer
                isSelected -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surface
            }
            val borderColor = when {
                answerChecked && isRight -> MaterialTheme.colorScheme.primary
                answerChecked && isSelected && !isRight -> CoralError
                isSelected -> MaterialTheme.colorScheme.secondary
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = bgColor),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(if (isSelected || (answerChecked && isRight)) 2.dp else 1.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !answerChecked) { onSelectOption(opt) }
                    .testTag("option_item_$idx")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = opt,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    if (answerChecked && isRight) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "Correta", tint = MaterialTheme.colorScheme.primary)
                    } else if (answerChecked && isSelected && !isRight) {
                        Icon(Icons.Rounded.ErrorOutline, contentDescription = "Incorreta", tint = CoralError)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankBuilder(
    shuffledTokens: List<String>,
    selectedTokens: List<String>,
    answerChecked: Boolean,
    onAddToken: (String) -> Unit,
    onRemoveWordTokenAt: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Answer tray
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                if (selectedTokens.isEmpty()) {
                    Text(
                        text = "Toque nos blocos abaixo para montar a frase...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedTokens.forEachIndexed { idx, token ->
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
                                modifier = Modifier
                                    .clickable(enabled = !answerChecked) { onRemoveWordTokenAt(idx) }
                                    .testTag("selected_token_$idx")
                            ) {
                                Text(
                                    text = token,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Available pool
        val remainingCounts = mutableMapOf<String, Int>()
        shuffledTokens.forEach { t -> remainingCounts[t] = (remainingCounts[t] ?: 0) + 1 }
        selectedTokens.forEach { t -> remainingCounts[t] = ((remainingCounts[t] ?: 0) - 1).coerceAtLeast(0) }
        val consumedTracker = mutableMapOf<String, Int>()

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            shuffledTokens.forEachIndexed { idx, token ->
                val usedSoFar = selectedTokens.count { it == token }
                val seenInPool = (consumedTracker[token] ?: 0) + 1
                consumedTracker[token] = seenInPool
                val isUsed = seenInPool <= usedSoFar

                Surface(
                    color = if (isUsed) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = if (isUsed) 0.2f else 0.6f)),
                    modifier = Modifier
                        .clickable(enabled = !isUsed && !answerChecked) { onAddToken(token) }
                        .testTag("bank_token_$idx")
                ) {
                    Text(
                        text = token,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isUsed) Color.Transparent else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MatchPairsBoard(
    exercise: Exercise,
    matchLeftSelected: String?,
    matchedPairs: Set<String>,
    shuffledRight: List<String>,
    wrongFlash: Boolean,
    onSelectLeft: (String) -> Unit,
    onSelectRight: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (wrongFlash) {
            Text(
                text = "Ops! Esse par não corresponde — tente novamente.",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = CoralError
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                exercise.matchPairs.forEachIndexed { idx, pair ->
                    val isMatched = pair.english in matchedPairs
                    val isSelected = matchLeftSelected == pair.english
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                isMatched -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                isSelected -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            if (isSelected) 2.dp else 1.dp,
                            when {
                                isMatched -> MaterialTheme.colorScheme.primary
                                isSelected -> MaterialTheme.colorScheme.secondary
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isMatched) { onSelectLeft(pair.english) }
                            .testTag("match_left_$idx")
                    ) {
                        Text(
                            text = pair.english,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                shuffledRight.forEachIndexed { idx, ptText ->
                    val matchedOwner = exercise.matchPairs.firstOrNull { it.portuguese == ptText }?.english
                    val isMatched = matchedOwner != null && matchedOwner in matchedPairs
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isMatched) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            1.dp,
                            if (isMatched) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isMatched && matchLeftSelected != null) {
                                onSelectRight(ptText)
                            }
                            .testTag("match_right_$idx")
                    ) {
                        Text(
                            text = ptText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SpeakingExerciseView(
    phrase: String,
    promptPt: String,
    speechUiState: SpeechUiState,
    answerChecked: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onStartSpeech: (String) -> Unit,
    onStopSpeech: () -> Unit,
    onConfirmResult: (Boolean, String) -> Unit,
    onSkipSpeaking: () -> Unit
) {
    val context = LocalContext.current
    var permissionDeniedMsg by remember { mutableStateOf<String?>(null) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            permissionDeniedMsg = null
            onStartSpeech(phrase)
        } else {
            permissionDeniedMsg = "Permissão de microfone negada. Use 'Não posso falar agora' para continuar."
        }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = promptPt,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Text(
                text = "“$phrase”",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { onSpeak(phrase, false) },
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Ouvir Modelo")
                }
                OutlinedButton(
                    onClick = { onSpeak(phrase, true) },
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Devagar")
                }
            }

            if (!answerChecked) {
                val isListening = speechUiState is SpeechUiState.Listening
                Button(
                    onClick = {
                        if (isListening) {
                            onStopSpeech()
                        } else {
                            val hasPerm = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.RECORD_AUDIO
                            ) == PackageManager.PERMISSION_GRANTED
                            if (hasPerm) {
                                permissionDeniedMsg = null
                                onStartSpeech(phrase)
                            } else {
                                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        }
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) CoralError else MaterialTheme.colorScheme.secondary
                    ),
                    modifier = Modifier
                        .size(72.dp)
                        .testTag("speaking_mic_button")
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = if (isListening) "Parar gravação" else "Falar frase em inglês",
                        modifier = Modifier.size(30.dp)
                    )
                }

                when (speechUiState) {
                    SpeechUiState.Idle -> Text(
                        text = "Toque no microfone e fale em inglês",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SpeechUiState.Listening -> Text(
                        text = "Ouvindo sua pronúncia em inglês...",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = CoralError
                    )
                    is SpeechUiState.Result -> {
                        Surface(
                            color = if (speechUiState.passed) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Você disse: \"${speechUiState.transcript}\" (${speechUiState.matchPercent}% de precisão)",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold
                                )
                                TextButton(
                                    onClick = { onConfirmResult(speechUiState.passed, speechUiState.transcript) },
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Text("Validar esta tentativa")
                                }
                            }
                        }
                    }
                    is SpeechUiState.Error -> Text(
                        text = speechUiState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = CoralError,
                        textAlign = TextAlign.Center
                    )
                }

                if (permissionDeniedMsg != null) {
                    Text(
                        text = permissionDeniedMsg.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = CoralError,
                        textAlign = TextAlign.Center
                    )
                }

                TextButton(
                    onClick = onSkipSpeaking,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("skip_speaking_button")
                ) {
                    Text("Não posso falar agora")
                }
            }
        }
    }
}

@Composable
private fun FeedbackExplanationCard(
    isCorrect: Boolean,
    correctAnswer: String,
    explanationPt: String,
    aiExplanation: String,
    isExplainingAi: Boolean,
    aiExplainError: String?,
    onRequestAiExplain: () -> Unit
) {
    val container = if (isCorrect) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer
    val content = if (isCorrect) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onErrorContainer

    Card(
        colors = CardDefaults.cardColors(containerColor = container),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                    contentDescription = null,
                    tint = if (isCorrect) MaterialTheme.colorScheme.primary else CoralError
                )
                Text(
                    text = if (isCorrect) "Excelente! Resposta certa." else "Quase lá! Veja o porquê:",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = content
                )
            }

            if (!isCorrect) {
                Text(
                    text = "Resposta correta: $correctAnswer",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = content
                )
            }

            Text(
                text = explanationPt,
                style = MaterialTheme.typography.bodyMedium,
                color = content
            )

            if (!isCorrect) {
                if (aiExplanation.isBlank() && !isExplainingAi) {
                    OutlinedButton(
                        onClick = onRequestAiExplain,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("explain_mistake_ai_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Não entendi por que errei (Explicação IA)")
                    }
                }

                if (isExplainingAi && aiExplanation.isBlank()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text("Tutor analisando seu erro...", style = MaterialTheme.typography.bodySmall, color = content)
                    }
                }

                if (aiExplanation.isNotBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Explicação Personalizada do Tutor IA",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = aiExplanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                if (aiExplainError != null) {
                    Text(
                        text = aiExplainError,
                        style = MaterialTheme.typography.labelSmall,
                        color = CoralError
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RoleplayStageContent(
    lessonTitle: String,
    scenario: RoleplayScenario?,
    messages: List<RoleplayMessage>,
    turnCount: Int,
    isSending: Boolean,
    errorMessage: String?,
    visibleTranslationIds: Set<String>,
    onSpeak: (String, Boolean) -> Unit,
    onSendMessage: (String) -> Unit,
    onToggleTranslation: (String) -> Unit,
    onFinishRoleplay: () -> Unit
) {
    var draft by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    LaunchedEffect(messages.size) {
        scrollState.animateScrollTo(scrollState.maxValue)
    }

    Column(
        modifier = Modifier
            .widthIn(max = 720.dp)
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "ETAPA 3 DE 4 • ROLEPLAY COM IA",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
                Surface(
                    color = if (turnCount >= 3) MaterialTheme.colorScheme.primaryContainer else GoldAccent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "$turnCount / 3 turnos",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (turnCount >= 3) MaterialTheme.colorScheme.primary else GoldAccent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            if (scenario != null) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.ChatBubbleOutline, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = scenario.titlePt,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Text(
                            text = "Papel do Tutor: ${scenario.aiPersona}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (scenario.suggestedPhrases.isNotEmpty() && turnCount < 3) {
                            Text(
                                text = "Sugestões para você usar (toque para preencher):",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                scenario.suggestedPhrases.forEach { phrase ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                                        modifier = Modifier.clickable { draft = phrase }
                                    ) {
                                        Text(
                                            text = phrase,
                                            style = MaterialTheme.typography.labelMedium,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Text(
                    text = "Pratique '$lessonTitle' em inglês por 3 turnos!",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            messages.forEach { msg ->
                val isTranslationVisible = msg.id in visibleTranslationIds
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
                ) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (msg.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
                        ),
                        shape = RoundedCornerShape(18.dp),
                        border = if (msg.isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
                        modifier = Modifier.widthIn(max = 560.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = msg.textEn,
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (msg.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                            if (!msg.isUser) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    TextButton(
                                        onClick = { onSpeak(msg.textEn, false) },
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Ouvir 1.0x", modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("1.0x")
                                    }
                                    TextButton(
                                        onClick = { onSpeak(msg.textEn, true) },
                                        modifier = Modifier.height(48.dp)
                                    ) {
                                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Ouvir 0.7x", modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("0.7x")
                                    }
                                    if (msg.translationPt.isNotBlank()) {
                                        TextButton(
                                            onClick = { onToggleTranslation(msg.id) },
                                            modifier = Modifier.height(48.dp)
                                        ) {
                                            Icon(Icons.Rounded.Translate, contentDescription = "Traduzir", modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (isTranslationVisible) "Ocultar" else "Traduzir")
                                        }
                                    }
                                }
                                if (isTranslationVisible && msg.translationPt.isNotBlank()) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = msg.translationPt,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (!msg.isUser && !msg.correctionPt.isNullOrBlank()) {
                        Spacer(Modifier.height(6.dp))
                        Surface(
                            color = GoldAccent.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.45f)),
                            modifier = Modifier.widthIn(max = 560.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "Dica & Correção do Tutor",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = GoldAccent
                                )
                                Text(
                                    text = msg.correctionPt,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            if (isSending) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                    Text("Tutor IA respondendo...", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = CoralError
                )
            }
        }

        Surface(
            tonalElevation = 6.dp,
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (turnCount >= 3) {
                    Button(
                        onClick = onFinishRoleplay,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("finish_roleplay_button")
                    ) {
                        Icon(Icons.Rounded.Verified, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Concluir Roleplay & Receber Recompensa", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = draft,
                            onValueChange = { draft = it },
                            enabled = !isSending,
                            placeholder = { Text("Responda em inglês (turno ${turnCount + 1}/3)...") },
                            maxLines = 3,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("roleplay_input")
                        )
                        Button(
                            onClick = {
                                val msg = draft.trim()
                                if (msg.isNotEmpty()) {
                                    draft = ""
                                    onSendMessage(msg)
                                }
                            },
                            enabled = !isSending && draft.isNotBlank(),
                            shape = CircleShape,
                            modifier = Modifier
                                .size(52.dp)
                                .testTag("roleplay_send_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Enviar resposta no roleplay")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CelebrationStageContent(
    lessonTitle: String,
    xpEarned: Int,
    wordsEarned: Int,
    exercisesAnswered: Int,
    exercisesCorrect: Int,
    heartsRemaining: Int,
    wrongCount: Int,
    isSaving: Boolean,
    onFinish: () -> Unit
) {
    val accuracy = if (exercisesAnswered > 0) {
        ((exercisesCorrect.toFloat() / exercisesAnswered.toFloat()) * 100f).toInt().coerceIn(0, 100)
    } else 100

    Column(
        modifier = Modifier
            .widthIn(max = 560.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncDrawableImage(
            resId = R.drawable.img_celebration_trophy_1797192193513,
            contentDescription = "Troféu de conclusão da lição",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(RoundedCornerShape(24.dp))
        )

        Spacer(Modifier.height(16.dp))

        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                text = "ETAPA 4 DE 4 • LIÇÃO CONCLUÍDA!",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = lessonTitle,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.16f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.Bolt, contentDescription = null, tint = GoldAccent)
                    Text("+$xpEarned XP", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(
                        text = if (wrongCount == 0) "+15 XP perfeito!" else "XP ganho",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text("+$wordsEarned", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(
                        text = "Palavras dominadas",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text("$accuracy%", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(
                        text = "Precisão no treino",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = CoralError.copy(alpha = 0.12f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.Favorite, contentDescription = null, tint = CoralError)
                    Text("$heartsRemaining/5", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text(
                        text = "Vidas preservadas",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onFinish,
            enabled = !isSaving,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("finish_lesson_button")
        ) {
            if (isSaving) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
            } else {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Desbloquear Próxima Aula", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}
