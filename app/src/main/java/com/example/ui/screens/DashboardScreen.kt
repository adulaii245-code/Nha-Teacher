package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.model.CefrLevel
import com.example.model.ExamAttemptDoc
import com.example.model.UserProgress
import com.example.ui.theme.CoralError
import com.example.ui.theme.GoldAccent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DashboardScreen(
    profile: UserProgress,
    selectedLevel: CefrLevel,
    examAttempts: List<ExamAttemptDoc>,
    dueSrsCount: Int,
    onStartLevelExam: (CefrLevel) -> Unit,
    onOpenLessonById: (String) -> Unit,
    onSelectPathLevel: (CefrLevel) -> Unit,
    modifier: Modifier = Modifier
) {
    val completedSet = remember(profile.completedLessonIds) { profile.completedLessonIds.toSet() }
    val certifiedSet = remember(profile.certifiedLevels) { profile.certifiedLevels.toSet() }
    val unlockedSet = remember(profile.unlockedLevels) { profile.unlockedLevels.toSet().ifEmpty { setOf("A1") } }

    val completedInSelected = remember(selectedLevel, completedSet) {
        CurriculumCatalog.completedCountForLevel(selectedLevel, completedSet)
    }
    val selectedPercent = ((completedInSelected / 200f) * 100f).toInt().coerceIn(0, 100)
    val wordsInSelected = remember(selectedLevel, completedSet) {
        CurriculumCatalog.masteredWordsForLevel(selectedLevel, completedSet)
    }
    val totalCompletedGlobal = remember(completedSet) {
        CefrLevel.entries.sumOf { CurriculumCatalog.completedCountForLevel(it, completedSet) }
    }
    val accuracyPercent = if (profile.totalExercisesAnswered > 0L) {
        ((profile.totalExercisesCorrect.toFloat() / profile.totalExercisesAnswered.toFloat()) * 100f)
            .toInt().coerceIn(0, 100)
    } else {
        100
    }

    var selectedCertificateAttempt by remember { mutableStateOf<ExamAttemptDoc?>(null) }
    var selectedCertificateLevelOnly by remember { mutableStateOf<CefrLevel?>(null) }

    val levelPrefix = "${selectedLevel.code.lowercase()}_"
    val pendingRemediationForLevel = profile.remediationLessonIds.filter { it.startsWith(levelPrefix) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoGraph,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Painel de Fluência CEFR",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        text = "Acompanhe suas 1.200 aulas, vocabulário acumulado, precisão e certificações oficiais.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Active Level Progress Card ("Aula X de 200 — Y%")
            item {
                val lvlColor = Color(selectedLevel.badgeColorHex)
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.5.dp, lvlColor.copy(alpha = 0.45f)),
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Nível ${selectedLevel.code} • ${selectedLevel.titlePt}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = lvlColor
                                )
                                Text(
                                    text = "Aula $completedInSelected de 200 — $selectedPercent%",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            if (selectedLevel.code in certifiedSet) {
                                Surface(
                                    color = GoldAccent.copy(alpha = 0.18f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            Icons.Rounded.Verified,
                                            contentDescription = "Certificado",
                                            tint = GoldAccent,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "Certificado",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = GoldAccent
                                        )
                                    }
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { (completedInSelected / 200f).coerceIn(0f, 1f) },
                            color = lvlColor,
                            trackColor = lvlColor.copy(alpha = 0.18f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(999.dp))
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Vocabulário do nível: $wordsInSelected / ${selectedLevel.wordGoal} palavras",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "$totalCompletedGlobal/1.200 total",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (pendingRemediationForLevel.isNotEmpty()) {
                            Surface(
                                color = CoralError.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = CoralError)
                                    Text(
                                        text = "Exame ${selectedLevel.code} bloqueado até concluir ${pendingRemediationForLevel.size} aula(s) de revisão obrigatória abaixo.",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = CoralError
                                    )
                                }
                            }
                        } else if (selectedLevel.code in unlockedSet) {
                            Button(
                                onClick = { onStartLevelExam(selectedLevel) },
                                colors = ButtonDefaults.buttonColors(containerColor = lvlColor),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("dashboard_start_exam_button")
                            ) {
                                Icon(Icons.Rounded.School, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = if (selectedLevel.code in certifiedSet) {
                                        "Refazer Exame de Certificação ${selectedLevel.code}"
                                    } else {
                                        "Fazer Exame Final ${selectedLevel.code} (25 questões)"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Key Metrics Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        DashboardMetricCard(
                            icon = Icons.Rounded.MenuBook,
                            tint = MaterialTheme.colorScheme.primary,
                            value = "${maxOf(profile.masteredWordsCount, wordsInSelected.toLong())}",
                            label = "Palavras Dominadas",
                            modifier = Modifier.weight(1f)
                        )
                        DashboardMetricCard(
                            icon = Icons.Rounded.CheckCircle,
                            tint = MaterialTheme.colorScheme.secondary,
                            value = if (profile.totalExercisesAnswered > 0) "$accuracyPercent%" else "—",
                            label = "Taxa de Acerto",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        DashboardMetricCard(
                            icon = Icons.Rounded.LocalFireDepartment,
                            tint = Color(0xFFF97316),
                            value = "${profile.streakDays} dias",
                            label = "Ofensiva Atual",
                            modifier = Modifier.weight(1f)
                        )
                        DashboardMetricCard(
                            icon = Icons.Rounded.Bolt,
                            tint = GoldAccent,
                            value = "${profile.xp} XP",
                            label = "SRS pendentes: $dueSrsCount",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Pending Mandatory Remediation Lessons (if exam failed)
            if (profile.remediationLessonIds.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, CoralError.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = CoralError)
                                Text(
                                    text = "Plano de Revisão Obrigatória (${profile.remediationLessonIds.size})",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = CoralError
                                )
                            }
                            Text(
                                text = "Complete estas lições identificadas pelo seu último exame para liberar uma nova tentativa de certificação:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            profile.remediationLessonIds.forEach { lessonId ->
                                val bp = CurriculumCatalog.findBlueprintById(lessonId)
                                OutlinedButton(
                                    onClick = { onOpenLessonById(lessonId) },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("remediation_lesson_$lessonId")
                                ) {
                                    Text(
                                        text = bp?.let { "Aula ${it.lessonNumberInLevel} (${it.cefrLevel.code}): ${it.title}" }
                                            ?: "Revisar Lição $lessonId",
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // All 6 CEFR Levels Overview + Certificates
            item {
                Text(
                    text = "Mapa de Certificação (A1 ao C2)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    CefrLevel.entries.forEach { lvl ->
                        val lvlColor = Color(lvl.badgeColorHex)
                        val done = CurriculumCatalog.completedCountForLevel(lvl, completedSet)
                        val words = CurriculumCatalog.masteredWordsForLevel(lvl, completedSet)
                        val isUnlocked = lvl.code in unlockedSet
                        val isCertified = lvl.code in certifiedSet
                        val latestAttempt = examAttempts.firstOrNull { it.cefrLevel == lvl.code }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(
                                1.dp,
                                if (isCertified) GoldAccent.copy(alpha = 0.6f)
                                else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectPathLevel(lvl) }
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (isCertified) GoldAccent
                                                    else if (isUnlocked) lvlColor
                                                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (isCertified) {
                                                Icon(Icons.Rounded.EmojiEvents, contentDescription = "Certificado", tint = Color.White, modifier = Modifier.size(20.dp))
                                            } else if (!isUnlocked) {
                                                Icon(Icons.Rounded.Lock, contentDescription = "Bloqueado", tint = Color.White, modifier = Modifier.size(18.dp))
                                            } else {
                                                Text(lvl.code, color = Color.White, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.labelLarge)
                                            }
                                        }
                                        Column {
                                            Text(
                                                text = "${lvl.code} • ${lvl.titlePt}",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "Aulas: $done/200 • Meta: $words/${lvl.wordGoal} palavras",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    if (isCertified) {
                                        TextButton(
                                            onClick = {
                                                val passedAttempt = examAttempts.firstOrNull { it.cefrLevel == lvl.code && it.passed }
                                                if (passedAttempt != null) {
                                                    selectedCertificateAttempt = passedAttempt
                                                } else {
                                                    selectedCertificateLevelOnly = lvl
                                                }
                                            },
                                            modifier = Modifier
                                                .height(48.dp)
                                                .testTag("view_certificate_${lvl.code}")
                                        ) {
                                            Text("Ver Certificado", fontWeight = FontWeight.Bold, color = GoldAccent)
                                        }
                                    }
                                }

                                LinearProgressIndicator(
                                    progress = { (done / 200f).coerceIn(0f, 1f) },
                                    color = lvlColor,
                                    trackColor = lvlColor.copy(alpha = 0.16f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                )

                                if (latestAttempt != null) {
                                    Text(
                                        text = "Último exame: ${latestAttempt.overallPercent}% (${if (latestAttempt.passed) "Aprovado" else "Em revisão"}) • Gram ${latestAttempt.grammarScore}/8 • Leit ${latestAttempt.readingScore}/6 • Ouv ${latestAttempt.listeningScore}/6 • Escr ${latestAttempt.writingScore}/5",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (latestAttempt.passed) MaterialTheme.colorScheme.primary else CoralError
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Recent Exam Diagnostic Reports
            if (examAttempts.isNotEmpty()) {
                item {
                    Text(
                        text = "Histórico de Exames & Diagnósticos",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        examAttempts.take(5).forEach { attempt ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                shape = RoundedCornerShape(18.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Exame ${attempt.cefrLevel} • ${attempt.overallPercent}%",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (attempt.passed) MaterialTheme.colorScheme.primary else CoralError
                                        )
                                        Surface(
                                            color = if (attempt.passed) MaterialTheme.colorScheme.primaryContainer else CoralError.copy(alpha = 0.14f),
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(
                                                text = if (attempt.passed) "APROVADO" else "REVISAR",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (attempt.passed) MaterialTheme.colorScheme.primary else CoralError,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = attempt.diagnosticSummaryPt,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (attempt.passed) {
                                        TextButton(
                                            onClick = { selectedCertificateAttempt = attempt },
                                            modifier = Modifier.height(48.dp)
                                        ) {
                                            Icon(Icons.Rounded.Verified, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Abrir Certificado Digital", color = GoldAccent, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    // Digital Certificate Modal
    val certAttempt = selectedCertificateAttempt
    val certLevel = certAttempt?.let { CefrLevel.fromCode(it.cefrLevel) } ?: selectedCertificateLevelOnly
    if (certLevel != null) {
        val dateText = remember(certAttempt) {
            val date = certAttempt?.createdAt?.toDate() ?: Date()
            SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("pt-BR")).format(date)
        }
        AlertDialog(
            onDismissRequest = {
                selectedCertificateAttempt = null
                selectedCertificateLevelOnly = null
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = GoldAccent)
                    Text("Certificado Digital Oficial", fontWeight = FontWeight.ExtraBold)
                }
            },
            text = {
                Card(
                    colors = CardDefaults.cardColors(containerColor = GoldAccent.copy(alpha = 0.08f)),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.5.dp, GoldAccent),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "FLUENCYMASTER AI",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = GoldAccent
                        )
                        Text(
                            text = "Certificamos que",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = profile.displayName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "concluiu com êxito o Exame de Proficiência CEFR",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center
                        )
                        Surface(
                            color = Color(certLevel.badgeColorHex).copy(alpha = 0.18f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = "NÍVEL ${certLevel.code} — ${certLevel.titlePt.uppercase()}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(certLevel.badgeColorHex),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        if (certAttempt != null) {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                            Text(
                                text = "Nota Final: ${certAttempt.overallPercent}%",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Gramática ${certAttempt.grammarScore}/8 • Leitura ${certAttempt.readingScore}/6 • Listening ${certAttempt.listeningScore}/6 • Escrita ${certAttempt.writingScore}/5",
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Emitido em $dateText",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        selectedCertificateAttempt = null
                        selectedCertificateLevelOnly = null
                    },
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Fechar")
                }
            }
        )
    }
}

@Composable
private fun DashboardMetricCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(22.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
