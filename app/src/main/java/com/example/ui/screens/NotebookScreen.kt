package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumCatalog
import com.example.model.CefrLevel
import com.example.model.Lesson
import com.example.model.LessonBlueprint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@Composable
fun NotebookScreen(
    customLessons: List<Lesson>,
    cachedLessonIds: Set<String> = emptySet(),
    openedLesson: Lesson?,
    onOpenBlueprintLesson: (LessonBlueprint) -> Unit,
    onOpenLesson: (Lesson) -> Unit,
    onCloseOpenedLesson: () -> Unit,
    onSpeak: (text: String, slow: Boolean) -> Unit,
    onPracticeLesson: (Lesson) -> Unit,
    modifier: Modifier = Modifier
) {
    if (openedLesson != null) {
        BackHandler {
            onCloseOpenedLesson()
        }
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onCloseOpenedLesson,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("notebook_back_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Voltar ao Guia")
                        }
                        Text(
                            text = "Guia de Consulta",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Button(
                        onClick = { onPracticeLesson(openedLesson) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("notebook_practice_button")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Praticar")
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    TheoryContentView(lesson = openedLesson, onSpeak = onSpeak)
                }
            }
        }
        return
    }

    var searchQuery by remember { mutableStateOf("") }
    var filterLevel by remember { mutableStateOf<CefrLevel>(CefrLevel.A1) }

    val filteredBlueprints by produceState(
        initialValue = CurriculumCatalog.lessonsForLevel(filterLevel),
        key1 = searchQuery,
        key2 = filterLevel
    ) {
        if (searchQuery.isBlank()) {
            value = CurriculumCatalog.lessonsForLevel(filterLevel)
        } else {
            delay(100L)
            value = withContext(Dispatchers.Default) {
                CurriculumCatalog.searchBlueprints(searchQuery, filterLevel)
            }
        }
    }

    val filteredCustom = remember(customLessons, searchQuery, filterLevel) {
        val q = searchQuery.trim().lowercase()
        customLessons.filter { lesson ->
            val matchesLevel = q.isNotEmpty() || lesson.cefrLevel == filterLevel
            val matchesQuery = q.isEmpty() ||
                lesson.title.lowercase().contains(q) ||
                lesson.grammarTitle.lowercase().contains(q)
            matchesLevel && matchesQuery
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(key = "notebook_header", contentType = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Guia Completo de Gramática (1.200 Aulas)",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        text = "Consulte qualquer tópico de A1 a C2 a qualquer momento — explicações em português, armadilhas, áudios 1.0x/0.7x e exemplos.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "notebook_search", contentType = "search_bar") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    placeholder = { Text("Buscar em todas as 1.200 aulas (ex: Subjunctive, Phrasal)...") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("notebook_search_input")
                )
            }

            item(key = "notebook_filters", contentType = "level_chips") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CefrLevel.entries.forEach { lvl ->
                        FilterChip(
                            selected = filterLevel == lvl,
                            onClick = { filterLevel = lvl },
                            label = { Text("${lvl.code} (200)", fontWeight = FontWeight.Bold) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("notebook_filter_${lvl.code}")
                        )
                    }
                }
            }

            if (filteredCustom.isNotEmpty()) {
                item(key = "custom_header", contentType = "section_header") {
                    Text(
                        text = "Lições do Estúdio IA",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                items(
                    items = filteredCustom,
                    key = { "custom_${it.id}" },
                    contentType = { "custom_card" }
                ) { lesson ->
                    val lvlColor = Color(lesson.cefrLevel.badgeColorHex)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenLesson(lesson) }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(lesson.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${lesson.cefrLevel.code} • ${lesson.grammarTitle}", style = MaterialTheme.typography.bodySmall, color = lvlColor)
                            }
                        }
                    }
                }
            }

            items(
                items = filteredBlueprints,
                key = { it.id },
                contentType = { "blueprint_card" }
            ) { bp ->
                val lvlColor = Color(bp.cefrLevel.badgeColorHex)
                val isCached = bp.id in cachedLessonIds || bp.preloadedLessonId != null
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenBlueprintLesson(bp) }
                        .testTag("notebook_lesson_${bp.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = lvlColor.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${bp.cefrLevel.code} #${bp.lessonNumberInLevel}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = lvlColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = bp.moduleTitlePt,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (isCached) {
                                Icon(
                                    imageVector = Icons.Rounded.OfflinePin,
                                    contentDescription = "Disponível offline",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = bp.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${bp.grammarFocusPt} • +${bp.wordsRewardCount} palavras",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
