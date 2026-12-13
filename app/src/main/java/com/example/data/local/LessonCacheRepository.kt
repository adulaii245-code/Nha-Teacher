package com.example.data.local

import com.example.data.CurriculumRepository
import com.example.model.CefrLevel
import com.example.model.Lesson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class LessonCacheRepository(
    private val dao: LessonCacheDao
) {
    fun observeCachedLessonIds(userId: String): Flow<Set<String>> =
        dao.observeCachedLessonIds(userId).map { it.toSet() }

    fun observeCachedCustomLessons(userId: String): Flow<List<Lesson>> =
        dao.observeCachedCustomLessons(userId).map { entities ->
            entities.map { it.toDomainLesson() }
        }

    fun observeAvailableLessons(userId: String): Flow<List<Lesson>> =
        dao.observeAvailableLessons(userId).map { entities ->
            entities.map { it.toDomainLesson() }
        }

    suspend fun getCachedLessonById(lessonId: String): Lesson? = withContext(Dispatchers.IO) {
        dao.getLessonById(lessonId)?.toDomainLesson()
    }

    suspend fun ensureStarterOfflineCache() = withContext(Dispatchers.IO) {
        if (dao.countCachedLessons() == 0) {
            val starter = CurriculumRepository.unitsForLevel(CefrLevel.A1)
                .flatMap { it.lessons }
                .map { CurriculumRepository.enrichWithBlueprint(it).toCachedEntity(ownerUserId = "bundled") }
            if (starter.isNotEmpty()) {
                dao.upsertLessons(starter)
            }
        }
    }

    suspend fun cacheLevelLessons(level: CefrLevel) = withContext(Dispatchers.IO) {
        val entities = CurriculumRepository.unitsForLevel(level)
            .flatMap { it.lessons }
            .map { CurriculumRepository.enrichWithBlueprint(it).toCachedEntity(ownerUserId = "bundled") }
        if (entities.isNotEmpty()) {
            dao.upsertLessons(entities)
        }
    }

    suspend fun cacheAllCurriculumLessons() = withContext(Dispatchers.IO) {
        val entities = CefrLevel.entries
            .flatMap { CurriculumRepository.unitsForLevel(it) }
            .flatMap { it.lessons }
            .map { CurriculumRepository.enrichWithBlueprint(it).toCachedEntity(ownerUserId = "bundled") }
        if (entities.isNotEmpty()) {
            dao.upsertLessons(entities)
        }
    }

    suspend fun removeLevelCache(level: CefrLevel) = withContext(Dispatchers.IO) {
        dao.deleteBundledLevelCache(level.code)
    }

    suspend fun cacheSingleLesson(lesson: Lesson, userId: String) = withContext(Dispatchers.IO) {
        val owner = if (lesson.isAiGenerated) userId else "bundled"
        dao.upsertLesson(CurriculumRepository.enrichWithBlueprint(lesson).toCachedEntity(ownerUserId = owner))
    }

    suspend fun syncCustomLessonsCache(userId: String, lessons: List<Lesson>) = withContext(Dispatchers.IO) {
        if (lessons.isEmpty()) return@withContext
        val entities = lessons.map { it.toCachedEntity(ownerUserId = userId) }
        dao.upsertLessons(entities)
    }

    suspend fun removeCustomLesson(userId: String, lessonId: String) = withContext(Dispatchers.IO) {
        dao.deleteCustomLessonCache(lessonId = lessonId, userId = userId)
    }

    suspend fun markStudied(lessonId: String) = withContext(Dispatchers.IO) {
        dao.markLessonStudied(lessonId, System.currentTimeMillis())
    }
}
