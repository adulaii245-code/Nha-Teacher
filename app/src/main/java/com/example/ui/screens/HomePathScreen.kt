package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumCatalog
import com.example.data.CurriculumRepository
import com.example.model.CefrLevel
import com.example.model.Lesson
import com.example.model.LessonBlueprint
import com.example.model.ModuleBlueprint
import com.example.model.UserProgress
import com.example.ui.CustomLessonGenState
import com.example.ui.components.AsyncDrawableImage
import com.example.ui.theme.CoralError
import com.example.ui.theme.GoldAccent

@Composable
fun HomePathScreen(
    profile: UserProgress,
    selectedLevel: CefrLevel,
    customLessons: List<Lesson>,
    customGenState: CustomLessonGenState,
    dueSrsCount: Int,
    cachedLessonIds: Set<String>,
    isCachingOffline: Boolean,
    isOfflineMode: Boolean,
    onSelectLevel: (CefrLevel) -> Unit,
    onStartBlueprintLesson: (LessonBlueprint) -> Unit,
    onStartLesson: (Lesson) -> Unit,
    onStartLevelExam: (CefrLevel) -> Unit,
    onOpenPlacementTest: () -> Unit,
    onOpenCustomLessonDialog: () -> Unit,
    onCloseCustomLessonDialog: () -> Unit,
    onUpdateCustomTopic: (String) -> Unit,
    onUpdateCustomLevel: (CefrLevel) -> Unit,
    onGenerateCustomLesson: () -> Unit,
    onDeleteCustomLesson: (String) -> Unit,
    onToggleLevelOfflineCache: (CefrLevel, Boolean) -> Unit,
    onCacheAllOffline: () -> Unit,
    onOpenSrsTab: () -> Unit,
    onCycleDarkMode: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    val modulesForSelected = remember(selectedLevel) { CurriculumCatalog.modulesForLevel(selectedLevel) }
    val completedSet = remember(profile.completedLessonIds) { profile.completedLessonIds.toSet() }
    val unlockedSet = remember(profile.unlockedLevels) { profile.unlockedLevels.toSet().ifEmpty { setOf("A1") } }
    val certifiedSet = remember(profile.certifiedLevels) { profile.certifiedLevels.toSet() }
    val remediationSet = remember(profile.remediationLessonIds) { profile.remediationLessonIds.toSet() }

    val isLevelUnlocked = selectedLevel.code in unlockedSet
    val isLevelCertified = selectedLevel.code in certifiedSet

    val completedInLevel = remember(selectedLevel, completedSet) {
        CurriculumCatalog.completedCountForLevel(selectedLevel, completedSet)
    }
    val levelPercent = ((completedInLevel / 200f) * 100f).toInt().coerceIn(0, 100)
    val wordsInLevel = remember(selectedLevel, completedSet) {
        CurriculumCatalog.masteredWordsForLevel(selectedLevel, completedSet)
    }
    val nextBlueprint = remember(selectedLevel, completedSet) {
        CurriculumCatalog.nextRecommendedBlueprint(selectedLevel, completedSet)
    }

    val levelPrefix = "${selectedLevel.code.lowercase()}_"
    val pendingRemediation = remember(profile.remediationLessonIds, levelPrefix) {
        profile.remediationLessonIds.filter { it.startsWith(levelPrefix) }
    }

    val expandedModules = remember(selectedLevel) {
        mutableStateMapOf<Int, Boolean>().apply {
            put(nextBlueprint?.moduleNumber ?: 1, true)
        }
    }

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
            // Top Gamification Bar
            item(key = "gamification_bar", contentType = "header_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Olá, ${profile.displayName}!",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "FluencyMaster AI • Trilha 1.200 Aulas CEFR",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row {
                                IconButton(
                                    onClick = onCycleDarkMode,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("toggle_theme_button")
                                ) {
                                    Icon(
                                        imageVector = if (profile.darkModePref == "dark") Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                        contentDescription = "Alternar tema claro/escuro"
                                    )
                                }
                                IconButton(
                                    onClick = onSignOut,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("sign_out_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Logout,
                                        contentDescription = "Sair da conta",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StatPill(
                                icon = Icons.Rounded.LocalFireDepartment,
                                tint = Color(0xFFF97316),
                                label = "${profile.streakDays}d",
                                sub = "Ofensiva",
                                modifier = Modifier.weight(1f)
                            )
                            StatPill(
                                icon = Icons.Rounded.Bolt,
                                tint = GoldAccent,
                                label = "${profile.xp}",
                                sub = "XP Total",
                                modifier = Modifier.weight(1f)
                            )
                            StatPill(
                                icon = Icons.Rounded.Favorite,
                                tint = CoralError,
                                label = "${profile.hearts}/5",
                                sub = "Vidas",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Hero + Placement Test / AI Studio Banner
            item(key = "hero_banner", contentType = "hero_card") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(126.dp)
                        ) {
                            AsyncDrawableImage(
                                resId = R.drawable.img_hero_learning_1797192192254,
                                contentDescription = "Banner FluencyMaster AI",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.44f))
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = if (profile.placementTaken) "Trilha Completa A1–C2" else "Já sabe um pouco de inglês?",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    text = "200 aulas por nível em 4 etapas + Exame Final de Certificação.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onOpenPlacementTest,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("open_placement_test_button")
                            ) {
                                Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Nivelamento", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Button(
                                onClick = onOpenCustomLessonDialog,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("open_ai_lesson_generator_button")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Estúdio IA", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }

            // Due SRS quick callout
            if (dueSrsCount > 0) {
                item(key = "srs_banner", contentType = "srs_callout") {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenSrsTab)
                            .testTag("home_srs_banner")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "$dueSrsCount itens aguardando Revisão SRS",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Text(
                                    text = "Reforce as regras em que você errou antes.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                            Text(
                                text = "Revisar",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }

            // CEFR Level Selector Strip (A1 -> C2)
            item(key = "level_selector", contentType = "level_strip") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Níveis CEFR (200 Aulas por Nível)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CefrLevel.entries.forEach { lvl ->
                            val unlocked = lvl.code in unlockedSet
                            val certified = lvl.code in certifiedSet
                            val isSelected = lvl == selectedLevel
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectLevel(lvl) },
                                label = {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        if (certified) {
                                            Icon(
                                                imageVector = Icons.Rounded.Verified,
                                                contentDescription = "Certificado",
                                                tint = GoldAccent,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        } else if (!unlocked) {
                                            Icon(
                                                imageVector = Icons.Rounded.Lock,
                                                contentDescription = "Bloqueado",
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                        Text("${lvl.code} • ${lvl.titlePt}", fontWeight = FontWeight.Bold)
                                    }
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(lvl.badgeColorHex).copy(alpha = 0.2f),
                                    selectedLabelColor = Color(lvl.badgeColorHex)
                                ),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("cefr_chip_${lvl.code}")
                            )
                        }
                    }
                }
            }

            // Selected Level Summary & Official Exam Gate
            item(key = "level_summary", contentType = "level_summary") {
                val lvlColor = Color(selectedLevel.badgeColorHex)
                val starterIds = remember(selectedLevel) {
                    CurriculumRepository.unitsForLevel(selectedLevel).flatMap { it.lessons }.map { it.id }
                }
                val allStarterCached = starterIds.isNotEmpty() && starterIds.all { it in cachedLessonIds }

                Card(
                    colors = CardDefaults.cardColors(containerColor = lvlColor.copy(alpha = 0.11f)),
                    shape = RoundedCornerShape(20.dp),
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Nível ${selectedLevel.code} — ${selectedLevel.titlePt}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = lvlColor
                                )
                                Text(
                                    text = "Aula $completedInLevel de 200 — $levelPercent% • Meta: $wordsInLevel / ${selectedLevel.wordGoal} palavras",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { (completedInLevel / 200f).coerceIn(0f, 1f) },
                            color = lvlColor,
                            trackColor = lvlColor.copy(alpha = 0.2f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(999.dp))
                        )

                        if (!isLevelUnlocked) {
                            Text(
                                text = "Nível bloqueado: seja aprovado com 80%+ no Exame Final do nível anterior (ou faça o Teste de Nivelamento) para desbloquear!",
                                style = MaterialTheme.typography.labelMedium,
                                color = CoralError,
                                fontWeight = FontWeight.SemiBold
                            )
                        } else {
                            if (pendingRemediation.isNotEmpty()) {
                                Surface(
                                    color = CoralError.copy(alpha = 0.14f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = CoralError)
                                        Text(
                                            text = "Revisão obrigatória pendente (${pendingRemediation.size} aulas): conclua as aulas marcadas em 'REVISAR' antes de refazer o Exame ${selectedLevel.code}.",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = CoralError
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = { onStartLevelExam(selectedLevel) },
                                enabled = pendingRemediation.isEmpty(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isLevelCertified) GoldAccent else lvlColor
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("start_level_exam_${selectedLevel.code}")
                            ) {
                                Icon(
                                    imageVector = if (isLevelCertified) Icons.Rounded.Verified else Icons.Rounded.School,
                                    contentDescription = null
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = when {
                                        pendingRemediation.isNotEmpty() -> "Exame ${selectedLevel.code} Bloqueado (Revisão Pendente)"
                                        isLevelCertified -> "Nível ${selectedLevel.code} Certificado • Refazer Exame"
                                        else -> "Exame Final ${selectedLevel.code} (Desbloqueia Próximo Nível)"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = { onToggleLevelOfflineCache(selectedLevel, allStarterCached) },
                                enabled = !isCachingOffline,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("toggle_offline_module_button")
                            ) {
                                if (isCachingOffline) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                } else {
                                    Icon(
                                        imageVector = if (allStarterCached) Icons.Rounded.OfflinePin else Icons.Rounded.DownloadForOffline,
                                        contentDescription = null,
                                        tint = if (allStarterCached) MaterialTheme.colorScheme.primary else lvlColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = if (allStarterCached) "Iniciais offline (${selectedLevel.code})" else "Salvar iniciais ${selectedLevel.code}",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                            TextButton(
                                onClick = onCacheAllOffline,
                                enabled = !isCachingOffline,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("cache_all_levels_button")
                            ) {
                                Text("Baixar A1–C2", style = MaterialTheme.typography.labelMedium)
                            }
                        }

                        if (isOfflineMode) {
                            Text(
                                text = "Modo offline ativo (Room): estude todas as aulas em cache sem internet.",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // 20 Expandable Modules x 10 Numbered Lessons (200 Lessons) — flattened for smooth LazyColumn recycling
            modulesForSelected.forEach { module ->
                val isExpanded = expandedModules[module.moduleNumber] == true
                item(key = module.id, contentType = "module_header") {
                    ModuleHeaderCard(
                        module = module,
                        isExpanded = isExpanded,
                        completedIds = completedSet,
                        remediationIds = remediationSet,
                        onToggleExpand = {
                            expandedModules[module.moduleNumber] = !isExpanded
                        }
                    )
                }
                if (isExpanded) {
                    items(
                        items = module.lessons,
                        key = { it.id },
                        contentType = { "lesson_node" }
                    ) { bp ->
                        val isCompleted = bp.id in completedSet
                        val isRemediation = bp.id in remediationSet
                        val isUnlocked = isLevelUnlocked &&
                            (isCompleted || isRemediation || CurriculumCatalog.isBlueprintUnlocked(bp, completedSet))
                        val isNext = bp.id == nextBlueprint?.id && isUnlocked
                        val isCached = bp.id in cachedLessonIds || bp.preloadedLessonId != null

                        Box(modifier = Modifier.padding(start = 10.dp)) {
                            BlueprintLessonNodeCard(
                                blueprint = bp,
                                isCompleted = isCompleted,
                                isUnlocked = isUnlocked,
                                isNext = isNext,
                                isRemediation = isRemediation,
                                isCachedOffline = isCached,
                                onClick = { if (isUnlocked) onStartBlueprintLesson(bp) }
                            )
                        }
                    }
                }
            }

            // Custom AI Generated Lessons Section
            if (customLessons.isNotEmpty()) {
                item(key = "custom_lessons_header", contentType = "section_header") {
                    Text(
                        text = "Suas Lições Personalizadas (Estúdio IA)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(
                    items = customLessons,
                    key = { "custom_${it.id}" },
                    contentType = { "custom_lesson" }
                ) { lesson ->
                    val isDone = lesson.id in completedSet
                    CustomLessonNodeCard(
                        lesson = lesson,
                        isCompleted = isDone,
                        isCachedOffline = lesson.id in cachedLessonIds,
                        onClick = { onStartLesson(lesson) },
                        onDelete = { onDeleteCustomLesson(lesson.id) }
                    )
                }
            }

            item(key = "bottom_spacer", contentType = "spacer") { Spacer(Modifier.height(16.dp)) }
        }
    }

    // Custom AI Lesson Generator Dialog
    if (customGenState.isDialogOpen) {
        AlertDialog(
            onDismissRequest = onCloseCustomLessonDialog,
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Text("Gerar Lição com IA", fontWeight = FontWeight.Bold)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Escolha o nível CEFR e qualquer tema para criar uma aula completa com 4 etapas (teoria, treino, roleplay e conquista).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CefrLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = customGenState.targetLevel == lvl,
                                onClick = { onUpdateCustomLevel(lvl) },
                                enabled = !customGenState.isGenerating,
                                label = { Text(lvl.code) },
                                modifier = Modifier.height(48.dp)
                            )
                        }
                    }
                    OutlinedTextField(
                        value = customGenState.topicInput,
                        onValueChange = onUpdateCustomTopic,
                        enabled = !customGenState.isGenerating,
                        label = { Text("Tema da lição") },
                        placeholder = { Text("Ex: Entrevista para vaga de tecnologia") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_lesson_topic_input")
                    )
                    if (customGenState.errorMessage != null) {
                        Text(
                            text = customGenState.errorMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                    if (customGenState.isGenerating) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.5.dp)
                            Text(
                                text = "Criando teoria, exercícios e cenário de roleplay...",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = onGenerateCustomLesson,
                    enabled = !customGenState.isGenerating,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("confirm_generate_ai_lesson")
                ) {
                    Text("Gerar Lição")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = onCloseCustomLessonDialog,
                    enabled = !customGenState.isGenerating,
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun StatPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    label: String,
    sub: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = tint.copy(alpha = 0.11f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = sub, tint = tint, modifier = Modifier.size(20.dp))
            Column {
                Text(label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold)
                Text(sub, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun ModuleHeaderCard(
    module: ModuleBlueprint,
    isExpanded: Boolean,
    completedIds: Set<String>,
    remediationIds: Set<String>,
    onToggleExpand: () -> Unit
) {
    val accent = Color(module.cefrLevel.badgeColorHex)
    val doneCount = remember(module.id, completedIds) {
        module.lessons.count { it.id in completedIds }
    }
    val hasRemediation = remember(module.id, remediationIds) {
        module.lessons.any { it.id in remediationIds }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = if (hasRemediation) 1.5.dp else 1.dp,
            color = if (hasRemediation) CoralError.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggleExpand)
                .padding(14.dp)
                .testTag("module_header_${module.id}"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(if (doneCount == module.lessons.size) MaterialTheme.colorScheme.primary else accent),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${module.moduleNumber}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = module.titlePt,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "$doneCount/${module.lessons.size} aulas • ${module.descriptionPt}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = if (isExpanded) "Recolher módulo" else "Expandir módulo",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun BlueprintLessonNodeCard(
    blueprint: LessonBlueprint,
    isCompleted: Boolean,
    isUnlocked: Boolean,
    isNext: Boolean,
    isRemediation: Boolean,
    isCachedOffline: Boolean,
    onClick: () -> Unit
) {
    val levelColor = Color(blueprint.cefrLevel.badgeColorHex)
    val borderColor = when {
        isRemediation -> CoralError
        isNext -> levelColor
        isCompleted -> MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.32f)
            else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.16f)
        ),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(if (isNext || isRemediation) 1.5.dp else 1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = isUnlocked, onClick = onClick)
            .testTag("lesson_card_${blueprint.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            isRemediation -> CoralError
                            isCompleted -> MaterialTheme.colorScheme.primary
                            isNext -> levelColor
                            isUnlocked -> levelColor.copy(alpha = 0.78f)
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isCompleted && !isRemediation -> Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = "Aula concluída",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                    isUnlocked -> Text(
                        text = "${blueprint.lessonNumberInLevel}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    else -> Icon(
                        Icons.Rounded.Lock,
                        contentDescription = "Aula bloqueada",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "Aula ${blueprint.lessonNumberInLevel}: ${blueprint.title}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = blueprint.grammarFocusPt,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "+${blueprint.wordsRewardCount} palavras • 4 etapas",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isCompleted) MaterialTheme.colorScheme.primary else levelColor
                    )
                    if (isRemediation) {
                        Surface(color = CoralError.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = "REVISAR",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = CoralError,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    } else if (isNext) {
                        Surface(color = levelColor.copy(alpha = 0.16f), shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = "PRÓXIMA",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = levelColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (isCachedOffline) {
                        Icon(
                            imageVector = Icons.Rounded.OfflinePin,
                            contentDescription = "Disponível offline",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomLessonNodeCard(
    lesson: Lesson,
    isCompleted: Boolean,
    isCachedOffline: Boolean,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val levelColor = Color(lesson.cefrLevel.badgeColorHex)
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("lesson_card_${lesson.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(if (isCompleted) MaterialTheme.colorScheme.primary else levelColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                    contentDescription = if (isCompleted) "Concluída" else "Iniciar",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(lesson.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(
                    lesson.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${lesson.cefrLevel.code} • +${lesson.xpReward} XP",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = levelColor
                    )
                    if (isCachedOffline) {
                        Icon(
                            imageVector = Icons.Rounded.OfflinePin,
                            contentDescription = "Salvo offline",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(48.dp)) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = "Remover lição personalizada",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
