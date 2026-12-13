package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.IgnoreExtraProperties

@Keep
@IgnoreExtraProperties
data class UserProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Aluno",
    val currentLevel: String = "A1",
    val xp: Long = 0L,
    val streakDays: Long = 0L,
    val hearts: Long = 5L,
    val lastPracticeDay: String = "",
    val completedLessonIds: List<String> = emptyList(),
    val unlockedLevels: List<String> = listOf("A1"),
    val placementTaken: Boolean = false,
    val darkModePref: String = "system",
    val masteredWordsCount: Long = 0L,
    val totalExercisesAnswered: Long = 0L,
    val totalExercisesCorrect: Long = 0L,
    val certifiedLevels: List<String> = emptyList(),
    val remediationLessonIds: List<String> = emptyList(),
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> = mapOf(
        "userId" to userId,
        "displayName" to displayName.take(80).ifBlank { "Aluno" },
        "currentLevel" to currentLevel,
        "xp" to xp.coerceIn(0L, 10_000_000L),
        "streakDays" to streakDays.coerceIn(0L, 10_000L),
        "hearts" to hearts.coerceIn(0L, 5L),
        "lastPracticeDay" to lastPracticeDay.take(20),
        "completedLessonIds" to completedLessonIds.take(1500),
        "unlockedLevels" to unlockedLevels.ifEmpty { listOf("A1") }.take(6),
        "placementTaken" to placementTaken,
        "darkModePref" to if (darkModePref in listOf("system", "light", "dark")) darkModePref else "system",
        "masteredWordsCount" to masteredWordsCount.coerceIn(0L, 100_000L),
        "totalExercisesAnswered" to totalExercisesAnswered.coerceIn(0L, 1_000_000L),
        "totalExercisesCorrect" to totalExercisesCorrect.coerceIn(0L, 1_000_000L),
        "certifiedLevels" to certifiedLevels.take(6),
        "remediationLessonIds" to remediationLessonIds.take(20),
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp()
    )
}

@Keep
@IgnoreExtraProperties
data class SrsItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val lessonId: String = "",
    val cefrLevel: String = "A1",
    val prompt: String = "",
    val correctAnswer: String = "",
    val userWrongAnswer: String = "",
    val ruleSummary: String = "",
    val aiExplanation: String? = null,
    val box: Long = 1L,
    val nextReviewAtMillis: Long = 0L,
    val errorCount: Long = 1L,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> = mapOf(
        "userId" to userId,
        "lessonId" to lessonId.take(128),
        "cefrLevel" to cefrLevel,
        "prompt" to prompt.take(600),
        "correctAnswer" to correctAnswer.take(400),
        "userWrongAnswer" to userWrongAnswer.take(400),
        "ruleSummary" to ruleSummary.take(1000),
        "aiExplanation" to aiExplanation?.take(2500),
        "box" to box.coerceIn(1L, 5L),
        "nextReviewAtMillis" to nextReviewAtMillis.coerceAtLeast(0L),
        "errorCount" to errorCount.coerceIn(1L, 10_000L),
        "createdAt" to FieldValue.serverTimestamp(),
        "updatedAt" to FieldValue.serverTimestamp()
    ).filterValues { it != null } as Map<String, Any>
}

@Keep
@IgnoreExtraProperties
data class CustomLessonDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val cefrLevel: String = "A1",
    val unitTitle: String = "Estúdio IA",
    val title: String = "",
    val subtitle: String = "",
    val grammarExplanation: String = "",
    val portugueseComparison: String = "",
    val culturalPronunciationTip: String = "",
    val vocabulary: List<Map<String, Any>> = emptyList(),
    val examples: List<Map<String, Any>> = emptyList(),
    val exercises: List<Map<String, Any>> = emptyList(),
    val xpReward: Long = 50L,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
) {
    fun toDomainLesson(): Lesson {
        val level = CefrLevel.fromCode(cefrLevel)
        val vocabList = vocabulary.map { m ->
            VocabItem(
                word = m["word"]?.toString().orEmpty(),
                phonetic = m["phonetic"]?.toString().orEmpty(),
                translationPt = m["translationPt"]?.toString().orEmpty(),
                exampleEn = m["exampleEn"]?.toString().orEmpty(),
                examplePt = m["examplePt"]?.toString().orEmpty()
            )
        }
        val exampleList = examples.map { m ->
            ExampleSentence(
                en = m["en"]?.toString().orEmpty(),
                pt = m["pt"]?.toString().orEmpty(),
                highlight = m["highlight"]?.toString().orEmpty()
            )
        }
        val exerciseList = exercises.mapIndexed { idx, m ->
            val rawType = m["type"]?.toString().orEmpty()
            val exType = ExerciseType.entries.firstOrNull { it.name == rawType } ?: ExerciseType.MULTIPLE_CHOICE
            val opts = (m["options"] as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList()
            val tokens = (m["wordBankTokens"] as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList()
            val pairs = (m["matchPairs"] as? List<*>)?.mapNotNull { entry ->
                val pm = entry as? Map<*, *> ?: return@mapNotNull null
                MatchPair(
                    english = pm["english"]?.toString().orEmpty(),
                    portuguese = pm["portuguese"]?.toString().orEmpty()
                )
            } ?: emptyList()
            Exercise(
                id = "${id}_ex_$idx",
                type = exType,
                instructionPt = m["instructionPt"]?.toString().orEmpty().ifBlank { "Responda ao exercício:" },
                prompt = m["prompt"]?.toString().orEmpty(),
                promptPt = m["promptPt"]?.toString().orEmpty(),
                options = opts,
                wordBankTokens = tokens,
                matchPairs = pairs,
                correctAnswer = m["correctAnswer"]?.toString().orEmpty(),
                acceptableAnswers = (m["acceptableAnswers"] as? List<*>)?.mapNotNull { it?.toString() } ?: emptyList(),
                audioText = m["audioText"]?.toString().orEmpty(),
                explanationPt = m["explanationPt"]?.toString().orEmpty(),
                grammarRuleRef = m["grammarRuleRef"]?.toString().orEmpty()
            )
        }
        return Lesson(
            id = id.ifBlank { "ai_${title.hashCode()}" },
            cefrLevel = level,
            unitId = "ai_unit_${level.code}",
            unitTitle = unitTitle.ifBlank { "Estúdio IA" },
            orderInUnit = 99,
            title = title,
            subtitle = subtitle,
            xpReward = xpReward.toInt().coerceIn(10, 500),
            isAiGenerated = true,
            grammarTitle = title,
            grammarExplanationPt = grammarExplanation,
            grammarTable = emptyList(),
            portugueseComparisonPt = portugueseComparison,
            vocabulary = vocabList,
            examples = exampleList,
            culturalPronunciationTipPt = culturalPronunciationTip,
            exercises = exerciseList
        )
    }

    companion object {
        fun fromDomainLesson(userId: String, lesson: Lesson): Map<String, Any> = mapOf(
            "userId" to userId,
            "cefrLevel" to lesson.cefrLevel.code,
            "unitTitle" to lesson.unitTitle.take(120),
            "title" to lesson.title.take(120),
            "subtitle" to lesson.subtitle.take(240),
            "grammarExplanation" to lesson.grammarExplanationPt.take(6000),
            "portugueseComparison" to lesson.portugueseComparisonPt.take(4000),
            "culturalPronunciationTip" to lesson.culturalPronunciationTipPt.take(2000),
            "vocabulary" to lesson.vocabulary.take(20).map { v ->
                mapOf(
                    "word" to v.word,
                    "phonetic" to v.phonetic,
                    "translationPt" to v.translationPt,
                    "exampleEn" to v.exampleEn,
                    "examplePt" to v.examplePt
                )
            },
            "examples" to lesson.examples.take(15).map { ex ->
                mapOf(
                    "en" to ex.en,
                    "pt" to ex.pt,
                    "highlight" to ex.highlight
                )
            },
            "exercises" to lesson.exercises.take(15).map { ex ->
                mapOf(
                    "type" to ex.type.name,
                    "instructionPt" to ex.instructionPt,
                    "prompt" to ex.prompt,
                    "promptPt" to ex.promptPt,
                    "options" to ex.options,
                    "wordBankTokens" to ex.wordBankTokens,
                    "matchPairs" to ex.matchPairs.map { p ->
                        mapOf("english" to p.english, "portuguese" to p.portuguese)
                    },
                    "correctAnswer" to ex.correctAnswer,
                    "acceptableAnswers" to ex.acceptableAnswers,
                    "audioText" to ex.audioText,
                    "explanationPt" to ex.explanationPt,
                    "grammarRuleRef" to ex.grammarRuleRef
                )
            },
            "xpReward" to lesson.xpReward.toLong().coerceIn(10L, 500L),
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp()
        )
    }
}

@Keep
@IgnoreExtraProperties
data class TutorMessageDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val cefrLevel: String = "A1",
    val role: String = "assistant",
    val text: String = "",
    val correction: String? = null,
    val translationPt: String? = null,
    val createdAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> = mapOf(
        "userId" to userId,
        "cefrLevel" to cefrLevel,
        "role" to if (role == "user") "user" else "assistant",
        "text" to text.take(4000),
        "correction" to correction?.take(1500),
        "translationPt" to translationPt?.take(2000),
        "createdAt" to FieldValue.serverTimestamp()
    ).filterValues { it != null } as Map<String, Any>
}

@Keep
@IgnoreExtraProperties
data class ExamAttemptDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val cefrLevel: String = "A1",
    val overallPercent: Long = 0L,
    val grammarScore: Long = 0L,
    val readingScore: Long = 0L,
    val listeningScore: Long = 0L,
    val writingScore: Long = 0L,
    val passed: Boolean = false,
    val diagnosticSummaryPt: String = "",
    val remediationLessonIds: List<String> = emptyList(),
    val createdAt: Timestamp? = null
) {
    fun toCreateMap(): Map<String, Any> = mapOf(
        "userId" to userId,
        "cefrLevel" to cefrLevel,
        "overallPercent" to overallPercent.coerceIn(0L, 100L),
        "grammarScore" to grammarScore.coerceIn(0L, 8L),
        "readingScore" to readingScore.coerceIn(0L, 6L),
        "listeningScore" to listeningScore.coerceIn(0L, 6L),
        "writingScore" to writingScore.coerceIn(0L, 5L),
        "passed" to passed,
        "diagnosticSummaryPt" to diagnosticSummaryPt.take(4000).ifBlank { "Resultado registrado." },
        "remediationLessonIds" to remediationLessonIds.take(20),
        "createdAt" to FieldValue.serverTimestamp()
    )
}
