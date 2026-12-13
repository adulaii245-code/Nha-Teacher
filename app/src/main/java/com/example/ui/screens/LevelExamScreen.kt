package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumCatalog
import com.example.data.ExamEvaluationSummary
import com.example.model.CefrLevel
import com.example.model.ExamBlockType
import com.example.ui.ExamSessionState
import com.example.ui.theme.CoralError
import com.example.ui.theme.GoldAccent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LevelExamScreen(
    state: ExamSessionState,
    learnerName: String,
    onClose: () -> Unit,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onSelectOption: (questionId: String, optionIndex: Int) -> Unit,
    onUpdateWriting: (questionId: String, text: String) -> Unit,
    onGoToQuestion: (Int) -> Unit,
    onNextOrSubmit: () -> Unit,
    onRetrySubmit: () -> Unit,
    onOpenRemediationLesson: (String) -> Unit
) {
    var confirmExitDialog by remember { mutableStateOf(false) }

    BackHandler {
        if (state.resultSummary != null) {
            onClose()
        } else if (!state.isSubmitting) {
            confirmExitDialog = true
        }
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
                    onClick = {
                        if (state.resultSummary != null) onClose()
                        else if (!state.isSubmitting) confirmExitDialog = true
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("close_exam_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = "Fechar exame")
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Exame Oficial CEFR ${state.level.code}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    val total = state.questions.size.coerceAtLeast(1)
                    val progress = if (state.resultSummary != null) 1f else (state.currentIndex + 1).toFloat() / total.toFloat()
                    LinearProgressIndicator(
                        progress = { progress },
                        color = Color(state.level.badgeColorHex),
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .height(8.dp)
                            .clip(RoundedCornerShape(999.dp))
                    )
                }

                Surface(
                    color = Color(state.level.badgeColorHex).copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = if (state.resultSummary != null) "Concluído"
                        else "${state.currentIndex + 1}/${state.questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(state.level.badgeColorHex),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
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
            val summary = state.resultSummary
            if (summary != null) {
                ExamResultView(
                    summary = summary,
                    diagnosticSummaryPt = state.diagnosticSummaryPt,
                    learnerName = learnerName,
                    onOpenRemediationLesson = { lessonId ->
                        onClose()
                        onOpenRemediationLesson(lessonId)
                    },
                    onClose = onClose
                )
                return@Box
            }

            if (state.isSubmitting) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 540.dp)
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(52.dp), strokeWidth = 4.dp)
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = "Avaliando Exame ${state.level.code}...",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "O examinador IA está corrigindo suas 5 respostas escritas e gerando o relatório diagnóstico por competência.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
                return@Box
            }

            val q = state.currentQuestion ?: return@Box
            val isLast = state.currentIndex == state.questions.lastIndex
            val hasCurrentAnswer = when (q.block) {
                ExamBlockType.WRITING -> !state.writingInputs[q.id].isNullOrBlank()
                else -> state.selectedOptions.containsKey(q.id)
            }

            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize()
            ) {
                // Quick question navigator strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    state.questions.forEachIndexed { idx, item ->
                        val answered = if (item.block == ExamBlockType.WRITING) {
                            !state.writingInputs[item.id].isNullOrBlank()
                        } else {
                            state.selectedOptions.containsKey(item.id)
                        }
                        val isCurrent = idx == state.currentIndex
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCurrent -> Color(state.level.badgeColorHex)
                                        answered -> MaterialTheme.colorScheme.primaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                )
                                .clickable { onGoToQuestion(idx) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = when {
                                    isCurrent -> Color.White
                                    answered -> MaterialTheme.colorScheme.onPrimaryContainer
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = q.block.labelPt,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }

                    Text(
                        text = q.promptPt,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )

                    if (q.block == ExamBlockType.LISTENING) {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                            ),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "Modo Exame (Sem legenda): ouça com atenção e escolha a resposta correta.",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Button(
                                        onClick = { onSpeak(q.audioText, false) },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("exam_listen_1x")
                                    ) {
                                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("Ouvir 1.0x", fontWeight = FontWeight.Bold)
                                    }
                                    OutlinedButton(
                                        onClick = { onSpeak(q.audioText, true) },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .testTag("exam_listen_07x")
                                    ) {
                                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("Ouvir 0.7x", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    } else if (q.contextEn.isNotBlank()) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = q.contextEn,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    if (q.block == ExamBlockType.WRITING) {
                        val currentText = state.writingInputs[q.id].orEmpty()
                        OutlinedTextField(
                            value = currentText,
                            onValueChange = { onUpdateWriting(q.id, it) },
                            label = { Text("Sua resposta em inglês (Nível ${state.level.code})") },
                            placeholder = { Text("Escreva sua resposta completa em inglês...") },
                            minLines = 4,
                            maxLines = 8,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("exam_writing_input")
                        )
                        Text(
                            text = "Critério de aprovação: responda em inglês usando a estrutura adequada ao nível ${state.level.code}.",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val selectedOpt = state.selectedOptions[q.id]
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            q.options.forEachIndexed { optIdx, optText ->
                                val isSelected = selectedOpt == optIdx
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (isSelected) MaterialTheme.colorScheme.secondaryContainer
                                        else MaterialTheme.colorScheme.surface
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(
                                        if (isSelected) 2.dp else 1.dp,
                                        if (isSelected) MaterialTheme.colorScheme.secondary
                                        else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSelectOption(q.id, optIdx) }
                                        .testTag("exam_option_$optIdx")
                                ) {
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (state.submitError != null) {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = state.submitError,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                                OutlinedButton(
                                    onClick = onRetrySubmit,
                                    modifier = Modifier.height(48.dp)
                                ) {
                                    Text("Reenviar para Correção IA")
                                }
                            }
                        }
                    }
                }

                // Bottom navigation bar
                Surface(
                    tonalElevation = 6.dp,
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (state.currentIndex > 0) {
                            OutlinedButton(
                                onClick = { onGoToQuestion(state.currentIndex - 1) },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.height(52.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Anterior")
                            }
                        }
                        Button(
                            onClick = onNextOrSubmit,
                            enabled = hasCurrentAnswer || !isLast,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .testTag("exam_next_or_submit_button")
                        ) {
                            Text(
                                text = if (isLast) "Finalizar e Corrigir Exame" else "Próxima Questão",
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                        }
                    }
                }
            }
        }
    }

    if (confirmExitDialog) {
        AlertDialog(
            onDismissRequest = { confirmExitDialog = false },
            title = { Text("Sair do Exame Final?", fontWeight = FontWeight.Bold) },
            text = { Text("Seu progresso atual nesta tentativa não será salvo se você sair agora.") },
            confirmButton = {
                Button(
                    onClick = {
                        confirmExitDialog = false
                        onClose()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralError),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Sair mesmo assim")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { confirmExitDialog = false },
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Continuar Exame")
                }
            }
        )
    }
}

@Composable
private fun ExamResultView(
    summary: ExamEvaluationSummary,
    diagnosticSummaryPt: String,
    learnerName: String,
    onOpenRemediationLesson: (String) -> Unit,
    onClose: () -> Unit
) {
    val dateText = remember {
        SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("pt-BR")).format(Date())
    }
    Column(
        modifier = Modifier
            .widthIn(max = 680.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (summary.passed) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = "Aprovado",
                tint = GoldAccent,
                modifier = Modifier.size(64.dp)
            )
            Text(
                text = "Aprovado no Exame ${summary.level.code}!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            // Digital Certificate Card
            Card(
                colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.09f)),
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(2.dp, GoldAccent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = GoldAccent)
                        Text(
                            text = "CERTIFICADO DIGITAL CEFR",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldAccent
                        )
                    }
                    Text(
                        text = learnerName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Nível ${summary.level.code} — ${summary.level.titlePt} • Nota ${summary.overallPercent}%",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(summary.level.badgeColorHex)
                    )
                    Text(
                        text = "Emitido em $dateText • Próximo nível CEFR desbloqueado!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Icon(
                imageVector = Icons.Rounded.ErrorOutline,
                contentDescription = "Revisão necessária",
                tint = CoralError,
                modifier = Modifier.size(60.dp)
            )
            Text(
                text = "Exame ${summary.level.code}: Não Aprovado (${summary.overallPercent}%)",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = CoralError,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (summary.hasZeroedBlock) {
                    "Regra de certificação: é obrigatório acertar pelo menos 80% no total e não zerar nenhum dos 4 blocos."
                } else {
                    "Nota mínima para desbloquear o próximo nível: 80% (20 de 25 pontos) sem zerar nenhum bloco."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }

        // 4-Block Breakdown Card
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Desempenho por Habilidade", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                ExamScoreRow("Bloco 1: Gramática", summary.grammarScore, 8)
                ExamScoreRow("Bloco 2: Leitura e Diálogos", summary.readingScore, 6)
                ExamScoreRow("Bloco 3: Listening", summary.listeningScore, 6)
                ExamScoreRow("Bloco 4: Escrita Livre (IA)", summary.writingScore, 5)
            }
        }

        // AI Diagnostic Report + Writing Feedback
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Relatório Diagnóstico",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = diagnosticSummaryPt,
                    style = MaterialTheme.typography.bodyMedium
                )
                if (summary.writingFeedbacks.isNotEmpty()) {
                    HorizontalDivider()
                    Text(
                        text = "Correção das Questões de Escrita:",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                    summary.writingFeedbacks.forEachIndexed { idx, wf ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = if (wf.scorePoint > 0) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = if (wf.scorePoint > 0) MaterialTheme.colorScheme.primary else CoralError,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Escrita ${idx + 1} (${wf.scorePoint}/1): ${wf.feedbackPt}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        // Personalized Remediation Checklist if failed
        if (!summary.passed && summary.remediationLessonIds.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, CoralError.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Revisão Obrigatória Antes de Refazer o Exame",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = CoralError
                    )
                    Text(
                        text = "Para liberar a próxima tentativa, estude estas aulas recomendadas para os módulos onde houve erros:",
                        style = MaterialTheme.typography.bodySmall
                    )
                    summary.remediationLessonIds.forEach { lessonId ->
                        val bp = CurriculumCatalog.findBlueprintById(lessonId)
                        OutlinedButton(
                            onClick = { onOpenRemediationLesson(lessonId) },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text(
                                text = bp?.let { "Revisar Aula ${it.lessonNumberInLevel}: ${it.title}" }
                                    ?: "Revisar $lessonId",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onClose,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("exam_done_button")
        ) {
            Text("Voltar para a Trilha", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun ExamScoreRow(label: String, score: Int, max: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium)
        Text(
            text = "$score / $max",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.ExtraBold,
            color = if (score == 0) CoralError else MaterialTheme.colorScheme.primary
        )
    }
}
