package com.example.data

import android.content.Context
import com.example.R
import com.example.model.CefrLevel
import com.example.model.CustomLessonDoc
import com.example.model.ExamAttemptDoc
import com.example.model.Lesson
import com.example.model.SrsItem
import com.example.model.TutorMessageDoc
import com.example.model.UserProgress
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class UserProgressRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("Usuário deve estar autenticado com Google antes de acessar o Firestore.")

    private fun sanitizeId(raw: String): String =
        raw.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120).ifBlank { "item_${System.currentTimeMillis()}" }

    fun observeProfile(userId: String): Flow<UserProgress?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Usuário autenticado divergente." }
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObject(UserProgress::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeSrsItems(userId: String): Flow<List<SrsItem>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Usuário autenticado divergente." }
        val path = "users/$uid/srs_items"
        emitAll(
            db.collection("users").document(uid).collection("srs_items")
                .snapshots()
                .map { snap ->
                    snap.toObjects(SrsItem::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedBy { it.nextReviewAtMillis }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeCustomLessons(userId: String): Flow<List<Lesson>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Usuário autenticado divergente." }
        val path = "users/$uid/custom_lessons"
        emitAll(
            db.collection("users").document(uid).collection("custom_lessons")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(CustomLessonDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { it.toDomainLesson() }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeTutorMessages(userId: String): Flow<List<TutorMessageDoc>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Usuário autenticado divergente." }
        val path = "users/$uid/tutor_messages"
        emitAll(
            db.collection("users").document(uid).collection("tutor_messages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(TutorMessageDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeExamAttempts(userId: String): Flow<List<ExamAttemptDoc>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Usuário autenticado divergente." }
        val path = "users/$uid/exam_attempts"
        emitAll(
            db.collection("users").document(uid).collection("exam_attempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snap ->
                    snap.toObjects(ExamAttemptDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exToLog = firestoreError ?: (error as? Exception)
                    if (exToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, displayName: String?): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid)
            val existing = docRef.get().await()
            if (!existing.exists()) {
                val safeName = displayName?.take(80)?.ifBlank { "Aluno" } ?: "Aluno"
                val initial = UserProgress(
                    userId = uid,
                    displayName = safeName,
                    currentLevel = "A1",
                    xp = 0L,
                    streakDays = 0L,
                    hearts = 5L,
                    lastPracticeDay = "",
                    completedLessonIds = emptyList(),
                    unlockedLevels = listOf("A1"),
                    placementTaken = false,
                    darkModePref = "system"
                )
                docRef.set(initial.toCreateMap()).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun completeLesson(
        userId: String,
        lessonId: String,
        xpEarned: Int,
        heartsRemaining: Int,
        wordsRewardCount: Int,
        exercisesAnsweredDelta: Int,
        exercisesCorrectDelta: Int,
        currentProfile: UserProgress
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val today = todayIso()
            val yesterday = yesterdayIso()
            val newStreak = when (currentProfile.lastPracticeDay) {
                today -> currentProfile.streakDays.coerceAtLeast(1L)
                yesterday -> currentProfile.streakDays + 1L
                else -> 1L
            }
            val alreadyCompleted = lessonId in currentProfile.completedLessonIds
            val updatedCompleted = (currentProfile.completedLessonIds + lessonId).distinct().take(1500)
            val updatedWords = if (alreadyCompleted) {
                currentProfile.masteredWordsCount
            } else {
                (currentProfile.masteredWordsCount + wordsRewardCount.toLong()).coerceIn(0L, 100_000L)
            }
            val updatedAnswered = (currentProfile.totalExercisesAnswered + exercisesAnsweredDelta.coerceAtLeast(0).toLong())
                .coerceIn(0L, 1_000_000L)
            val updatedCorrect = (currentProfile.totalExercisesCorrect + exercisesCorrectDelta.coerceAtLeast(0).toLong())
                .coerceIn(0L, updatedAnswered)
            val updatedRemediation = currentProfile.remediationLessonIds.filterNot { it == lessonId }.take(20)

            // Restore at least 1 heart upon completion or keep >= 1
            val safeHearts = heartsRemaining.toLong().coerceIn(1L, 5L)
            val newXp = (currentProfile.xp + xpEarned.toLong()).coerceIn(0L, 10_000_000L)

            db.collection("users").document(uid).update(
                mapOf(
                    "xp" to newXp,
                    "streakDays" to newStreak.coerceIn(0L, 10_000L),
                    "hearts" to safeHearts,
                    "lastPracticeDay" to today,
                    "completedLessonIds" to updatedCompleted,
                    "masteredWordsCount" to updatedWords,
                    "totalExercisesAnswered" to updatedAnswered,
                    "totalExercisesCorrect" to updatedCorrect,
                    "remediationLessonIds" to updatedRemediation,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveExamResult(
        userId: String,
        summary: ExamEvaluationSummary,
        diagnosticSummaryPt: String,
        currentProfile: UserProgress
    ): Result<Unit> {
        val attemptId = "exam_${summary.level.code.lowercase()}_${System.currentTimeMillis()}"
        val attemptPath = "users/$userId/exam_attempts/$attemptId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val attempt = ExamAttemptDoc(
                userId = uid,
                cefrLevel = summary.level.code,
                overallPercent = summary.overallPercent.toLong(),
                grammarScore = summary.grammarScore.toLong(),
                readingScore = summary.readingScore.toLong(),
                listeningScore = summary.listeningScore.toLong(),
                writingScore = summary.writingScore.toLong(),
                passed = summary.passed,
                diagnosticSummaryPt = diagnosticSummaryPt,
                remediationLessonIds = summary.remediationLessonIds
            )
            db.collection("users").document(uid).collection("exam_attempts").document(attemptId)
                .set(attempt.toCreateMap()).await()

            val updatedUnlocked = currentProfile.unlockedLevels.toMutableList()
            val updatedCertified = currentProfile.certifiedLevels.toMutableList()
            val updatedRemediation: List<String>

            if (summary.passed) {
                if (summary.level.code !in updatedCertified) {
                    updatedCertified.add(summary.level.code)
                }
                val nextIdx = summary.level.ordinal + 1
                if (nextIdx < CefrLevel.entries.size) {
                    val nextCode = CefrLevel.entries[nextIdx].code
                    if (nextCode !in updatedUnlocked) updatedUnlocked.add(nextCode)
                }
                val levelPrefix = "${summary.level.code.lowercase()}_"
                updatedRemediation = currentProfile.remediationLessonIds
                    .filterNot { it.startsWith(levelPrefix) }
                    .take(20)
            } else {
                updatedRemediation = summary.remediationLessonIds.take(20)
            }

            val bonusXp = if (summary.passed) 200L else 40L
            val nextXp = (currentProfile.xp + bonusXp).coerceIn(0L, 10_000_000L)

            db.collection("users").document(uid).update(
                mapOf(
                    "xp" to nextXp,
                    "unlockedLevels" to updatedUnlocked.distinct().ifEmpty { listOf("A1") }.take(6),
                    "certifiedLevels" to updatedCertified.distinct().take(6),
                    "remediationLessonIds" to updatedRemediation,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, attemptPath)
            Result.failure(e)
        }
    }

    suspend fun updateHearts(userId: String, hearts: Int): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "hearts" to hearts.toLong().coerceIn(0L, 5L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun applyPlacementResult(userId: String, placedLevel: CefrLevel): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val unlocked = CefrLevel.entries
                .filter { it.ordinal <= placedLevel.ordinal }
                .map { it.code }
                .ifEmpty { listOf("A1") }
            db.collection("users").document(uid).update(
                mapOf(
                    "currentLevel" to placedLevel.code,
                    "unlockedLevels" to unlocked.take(6),
                    "placementTaken" to true,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun setCurrentLevel(userId: String, level: CefrLevel): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).update(
                mapOf(
                    "currentLevel" to level.code,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun setDarkModePref(userId: String, pref: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val validPref = if (pref in listOf("system", "light", "dark")) pref else "system"
            db.collection("users").document(uid).update(
                mapOf(
                    "darkModePref" to validPref,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun recordMistakeForSrs(
        userId: String,
        exerciseId: String,
        lessonId: String,
        cefrLevel: CefrLevel,
        prompt: String,
        correctAnswer: String,
        userWrongAnswer: String,
        ruleSummary: String
    ): Result<Unit> {
        val safeDocId = sanitizeId("srs_$exerciseId")
        val path = "users/$userId/srs_items/$safeDocId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("srs_items").document(safeDocId)
            val existing = docRef.get().await()
            if (existing.exists()) {
                val prevCount = existing.getLong("errorCount") ?: 1L
                docRef.update(
                    mapOf(
                        "userWrongAnswer" to userWrongAnswer.take(400),
                        "ruleSummary" to ruleSummary.take(1000).ifBlank { "Revise a estrutura correta." },
                        "box" to 1L,
                        "nextReviewAtMillis" to System.currentTimeMillis(),
                        "errorCount" to (prevCount + 1L).coerceIn(1L, 10_000L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val item = SrsItem(
                    userId = uid,
                    lessonId = lessonId.take(128).ifBlank { "lesson" },
                    cefrLevel = cefrLevel.code,
                    prompt = prompt.take(600).ifBlank { "Exercício" },
                    correctAnswer = correctAnswer.take(400).ifBlank { "-" },
                    userWrongAnswer = userWrongAnswer.take(400),
                    ruleSummary = ruleSummary.take(1000).ifBlank { "Revise a regra desta lição." },
                    box = 1L,
                    nextReviewAtMillis = System.currentTimeMillis(),
                    errorCount = 1L
                )
                docRef.set(item.toCreateMap()).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun updateSrsReviewResult(userId: String, itemId: String, remembered: Boolean, currentBox: Long): Result<Unit> {
        val safeId = sanitizeId(itemId)
        val path = "users/$userId/srs_items/$safeId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val docRef = db.collection("users").document(uid).collection("srs_items").document(safeId)
            if (remembered && currentBox >= 5L) {
                docRef.delete().await()
            } else {
                val nextBox = if (remembered) (currentBox + 1L).coerceIn(1L, 5L) else 1L
                val intervalDays = when (nextBox) {
                    1L -> 0L
                    2L -> 1L
                    3L -> 3L
                    4L -> 7L
                    else -> 14L
                }
                val nextMillis = System.currentTimeMillis() + intervalDays * 86_400_000L
                docRef.update(
                    mapOf(
                        "box" to nextBox,
                        "nextReviewAtMillis" to nextMillis,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveSrsAiExplanation(userId: String, itemId: String, explanation: String): Result<Unit> {
        val safeId = sanitizeId(itemId)
        val path = "users/$userId/srs_items/$safeId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).collection("srs_items").document(safeId)
                .update(
                    mapOf(
                        "aiExplanation" to explanation.take(2500),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveCustomLesson(userId: String, lesson: Lesson): Result<Unit> {
        val safeId = sanitizeId(lesson.id)
        val path = "users/$userId/custom_lessons/$safeId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val payload = CustomLessonDoc.fromDomainLesson(uid, lesson)
            db.collection("users").document(uid).collection("custom_lessons").document(safeId)
                .set(payload)
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomLesson(userId: String, lessonId: String): Result<Unit> {
        val safeId = sanitizeId(lessonId)
        val path = "users/$userId/custom_lessons/$safeId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.collection("users").document(uid).collection("custom_lessons").document(safeId)
                .delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun addTutorMessage(
        userId: String,
        cefrLevel: CefrLevel,
        role: String,
        text: String,
        correction: String? = null,
        translationPt: String? = null
    ): Result<String> {
        val docId = "msg_${System.currentTimeMillis()}_${(100..999).random()}"
        val path = "users/$userId/tutor_messages/$docId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val msg = TutorMessageDoc(
                userId = uid,
                cefrLevel = cefrLevel.code,
                role = if (role == "user") "user" else "assistant",
                text = text.take(4000).ifBlank { "..." },
                correction = correction?.take(1500),
                translationPt = translationPt?.take(2000)
            )
            db.collection("users").document(uid).collection("tutor_messages").document(docId)
                .set(msg.toCreateMap()).await()
            Result.success(docId)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun clearTutorMessages(userId: String, messageIds: List<String>): Result<Unit> {
        val path = "users/$userId/tutor_messages"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val col = db.collection("users").document(uid).collection("tutor_messages")
            for (id in messageIds) {
                col.document(sanitizeId(id)).delete().await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    private fun todayIso(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun yesterdayIso(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }
}
