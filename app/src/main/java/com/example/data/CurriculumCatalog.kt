package com.example.data

import com.example.model.CefrLevel
import com.example.model.LessonBlueprint
import com.example.model.ModuleBlueprint

object CurriculumCatalog {

    private data class SearchEntry(
        val blueprint: LessonBlueprint,
        val searchBlobLower: String
    )

    val allModules: List<ModuleBlueprint> by lazy {
        CurriculumCatalogPart1.a1Modules +
            CurriculumCatalogPart1.a2Modules +
            CurriculumCatalogPart1.b1Modules +
            CurriculumCatalogPart2.b2Modules +
            CurriculumCatalogPart2.c1Modules +
            CurriculumCatalogPart2.c2Modules
    }

    val allBlueprints: List<LessonBlueprint> by lazy {
        allModules.flatMap { it.lessons }
    }

    private val modulesByLevelMap: Map<CefrLevel, List<ModuleBlueprint>> by lazy {
        mapOf(
            CefrLevel.A1 to CurriculumCatalogPart1.a1Modules,
            CefrLevel.A2 to CurriculumCatalogPart1.a2Modules,
            CefrLevel.B1 to CurriculumCatalogPart1.b1Modules,
            CefrLevel.B2 to CurriculumCatalogPart2.b2Modules,
            CefrLevel.C1 to CurriculumCatalogPart2.c1Modules,
            CefrLevel.C2 to CurriculumCatalogPart2.c2Modules
        )
    }

    private val lessonsByLevelMap: Map<CefrLevel, List<LessonBlueprint>> by lazy {
        modulesByLevelMap.mapValues { (_, modules) -> modules.flatMap { it.lessons } }
    }

    private val blueprintByIdMap: Map<String, LessonBlueprint> by lazy {
        allBlueprints.associateBy { it.id }
    }

    private val blueprintByLevelAndNumberMap: Map<CefrLevel, Map<Int, LessonBlueprint>> by lazy {
        lessonsByLevelMap.mapValues { (_, lessons) -> lessons.associateBy { it.lessonNumberInLevel } }
    }

    private val searchEntries: List<SearchEntry> by lazy {
        allBlueprints.map { bp ->
            SearchEntry(
                blueprint = bp,
                searchBlobLower = "${bp.title} ${bp.grammarFocusPt} ${bp.moduleTitlePt}".lowercase()
            )
        }
    }

    fun warmUp() {
        allModules
        blueprintByIdMap
        blueprintByLevelAndNumberMap
        searchEntries
    }

    fun modulesForLevel(level: CefrLevel): List<ModuleBlueprint> =
        modulesByLevelMap[level].orEmpty()

    fun lessonsForLevel(level: CefrLevel): List<LessonBlueprint> =
        lessonsByLevelMap[level].orEmpty()

    fun findBlueprintById(id: String): LessonBlueprint? =
        blueprintByIdMap[id]

    fun completedCountForLevel(level: CefrLevel, completedLessonIds: Set<String>): Int {
        var count = 0
        val lessons = lessonsForLevel(level)
        for (i in lessons.indices) {
            if (lessons[i].id in completedLessonIds) count++
        }
        return count
    }

    fun nextRecommendedBlueprint(level: CefrLevel, completedLessonIds: Set<String>): LessonBlueprint? =
        lessonsForLevel(level).firstOrNull { it.id !in completedLessonIds }

    fun isBlueprintUnlocked(blueprint: LessonBlueprint, completedLessonIds: Set<String>): Boolean {
        if (blueprint.lessonNumberInLevel <= 1) return true
        val prevLesson = blueprintByLevelAndNumberMap[blueprint.cefrLevel]?.get(blueprint.lessonNumberInLevel - 1)
        return prevLesson == null || prevLesson.id in completedLessonIds
    }

    fun masteredWordsForLevel(level: CefrLevel, completedLessonIds: Set<String>): Int {
        var total = 0
        val lessons = lessonsForLevel(level)
        for (i in lessons.indices) {
            val bp = lessons[i]
            if (bp.id in completedLessonIds) total += bp.wordsRewardCount
        }
        return total
    }

    fun searchBlueprints(query: String, fallbackLevel: CefrLevel): List<LessonBlueprint> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return lessonsForLevel(fallbackLevel)
        val result = ArrayList<LessonBlueprint>(64)
        for (i in searchEntries.indices) {
            val entry = searchEntries[i]
            if (entry.searchBlobLower.contains(q)) {
                result.add(entry.blueprint)
            }
        }
        return result
    }
}
