package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonCacheDao {

    @Query("SELECT * FROM cached_lessons WHERE ownerUserId = :ownerId OR ownerUserId = 'bundled' ORDER BY cefrLevel ASC, orderInUnit ASC")
    fun observeAvailableLessons(ownerId: String): Flow<List<CachedLessonEntity>>

    @Query("SELECT * FROM cached_lessons WHERE isAiGenerated = 1 AND ownerUserId = :userId ORDER BY cachedAtMillis DESC")
    fun observeCachedCustomLessons(userId: String): Flow<List<CachedLessonEntity>>

    @Query("SELECT id FROM cached_lessons WHERE ownerUserId = :ownerId OR ownerUserId = 'bundled'")
    fun observeCachedLessonIds(ownerId: String): Flow<List<String>>

    @Query("SELECT * FROM cached_lessons WHERE id = :lessonId LIMIT 1")
    suspend fun getLessonById(lessonId: String): CachedLessonEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessons(lessons: List<CachedLessonEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLesson(lesson: CachedLessonEntity)

    @Query("DELETE FROM cached_lessons WHERE cefrLevel = :cefrLevel AND ownerUserId = 'bundled'")
    suspend fun deleteBundledLevelCache(cefrLevel: String)

    @Query("DELETE FROM cached_lessons WHERE id = :lessonId AND ownerUserId = :userId")
    suspend fun deleteCustomLessonCache(lessonId: String, userId: String)

    @Query("UPDATE cached_lessons SET lastStudiedAtMillis = :timestamp WHERE id = :lessonId")
    suspend fun markLessonStudied(lessonId: String, timestamp: Long)

    @Query("SELECT COUNT(*) FROM cached_lessons")
    suspend fun countCachedLessons(): Int
}
