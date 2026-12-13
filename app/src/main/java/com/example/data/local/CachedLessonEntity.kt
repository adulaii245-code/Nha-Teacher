package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.CefrLevel
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.Lesson
import com.example.model.MatchPair
import com.example.model.RoleplayScenario
import com.example.model.VocabItem
import org.json.JSONArray
import org.json.JSONObject

@Entity(tableName = "cached_lessons")
data class CachedLessonEntity(
    @PrimaryKey val id: String,
    val ownerUserId: String,
    val cefrLevel: String,
    val unitId: String,
    val unitTitle: String,
    val orderInUnit: Int,
    val lessonNumberInLevel: Int = 0,
    val moduleNumber: Int = 1,
    val wordsRewardCount: Int = 5,
    val communicativeObjectivePt: String = "",
    val title: String,
    val subtitle: String,
    val xpReward: Int,
    val isAiGenerated: Boolean,
    val grammarTitle: String,
    val grammarExplanationPt: String,
    val grammarTableJson: String,
    val portugueseComparisonPt: String,
    val vocabularyJson: String,
    val examplesJson: String,
    val culturalPronunciationTipPt: String,
    val exercisesJson: String,
    val roleplayJson: String = "",
    val cachedAtMillis: Long = System.currentTimeMillis(),
    val lastStudiedAtMillis: Long = 0L
)

fun Lesson.toCachedEntity(
    ownerUserId: String = if (isAiGenerated) "" else "bundled",
    cachedAtMillis: Long = System.currentTimeMillis()
): CachedLessonEntity {
    val safeOwner = ownerUserId.ifBlank { "bundled" }

    val tableArr = JSONArray().apply {
        grammarTable.forEach { row ->
            put(JSONArray().apply { row.forEach { put(it) } })
        }
    }

    val vocabArr = JSONArray().apply {
        vocabulary.forEach { v ->
            put(JSONObject().apply {
                put("word", v.word)
                put("phonetic", v.phonetic)
                put("translationPt", v.translationPt)
                put("exampleEn", v.exampleEn)
                put("examplePt", v.examplePt)
            })
        }
    }

    val examplesArr = JSONArray().apply {
        examples.forEach { ex ->
            put(JSONObject().apply {
                put("en", ex.en)
                put("pt", ex.pt)
                put("highlight", ex.highlight)
            })
        }
    }

    val exercisesArr = JSONArray().apply {
        exercises.forEach { ex ->
            put(JSONObject().apply {
                put("id", ex.id)
                put("type", ex.type.name)
                put("instructionPt", ex.instructionPt)
                put("prompt", ex.prompt)
                put("promptPt", ex.promptPt)
                put("options", JSONArray().apply { ex.options.forEach { put(it) } })
                put("wordBankTokens", JSONArray().apply { ex.wordBankTokens.forEach { put(it) } })
                put("matchPairs", JSONArray().apply {
                    ex.matchPairs.forEach { p ->
                        put(JSONObject().apply {
                            put("english", p.english)
                            put("portuguese", p.portuguese)
                        })
                    }
                })
                put("correctAnswer", ex.correctAnswer)
                put("acceptableAnswers", JSONArray().apply { ex.acceptableAnswers.forEach { put(it) } })
                put("audioText", ex.audioText)
                put("explanationPt", ex.explanationPt)
                put("grammarRuleRef", ex.grammarRuleRef)
            })
        }
    }

    val roleplayStr = roleplayScenario?.let { rp ->
        JSONObject().apply {
            put("titlePt", rp.titlePt)
            put("aiPersona", rp.aiPersona)
            put("openingLineEn", rp.openingLineEn)
            put("openingTranslationPt", rp.openingTranslationPt)
            put("suggestedPhrases", JSONArray().apply { rp.suggestedPhrases.forEach { put(it) } })
        }.toString()
    }.orEmpty()

    return CachedLessonEntity(
        id = id,
        ownerUserId = safeOwner,
        cefrLevel = cefrLevel.code,
        unitId = unitId,
        unitTitle = unitTitle,
        orderInUnit = orderInUnit,
        lessonNumberInLevel = lessonNumberInLevel,
        moduleNumber = moduleNumber,
        wordsRewardCount = wordsRewardCount,
        communicativeObjectivePt = communicativeObjectivePt,
        title = title,
        subtitle = subtitle,
        xpReward = xpReward,
        isAiGenerated = isAiGenerated,
        grammarTitle = grammarTitle,
        grammarExplanationPt = grammarExplanationPt,
        grammarTableJson = tableArr.toString(),
        portugueseComparisonPt = portugueseComparisonPt,
        vocabularyJson = vocabArr.toString(),
        examplesJson = examplesArr.toString(),
        culturalPronunciationTipPt = culturalPronunciationTipPt,
        exercisesJson = exercisesArr.toString(),
        roleplayJson = roleplayStr,
        cachedAtMillis = cachedAtMillis
    )
}

fun CachedLessonEntity.toDomainLesson(): Lesson {
    val parsedTable = runCatching {
        val arr = JSONArray(grammarTableJson)
        (0 until arr.length()).map { r ->
            val row = arr.getJSONArray(r)
            (0 until row.length()).map { c -> row.optString(c) }
        }
    }.getOrDefault(emptyList())

    val parsedVocab = runCatching {
        val arr = JSONArray(vocabularyJson)
        (0 until arr.length()).map { i ->
            val obj = arr.getJSONObject(i)
            VocabItem(
                word = obj.optString("word"),
                phonetic = obj.optString("phonetic"),
                translationPt = obj.optString("translationPt"),
                exampleEn = obj.optString("exampleEn"),
                examplePt = obj.optString("examplePt")
            )
        }
    }.getOrDefault(emptyList())

    val parsedExamples = runCatching {
        val arr = JSONArray(examplesJson)
        (0 until arr.length()).map { i ->
            val obj = arr.getJSONObject(i)
            ExampleSentence(
                en = obj.optString("en"),
                pt = obj.optString("pt"),
                highlight = obj.optString("highlight")
            )
        }
    }.getOrDefault(emptyList())

    val parsedExercises = runCatching {
        val arr = JSONArray(exercisesJson)
        (0 until arr.length()).map { i ->
            val obj = arr.getJSONObject(i)
            val typeName = obj.optString("type", ExerciseType.MULTIPLE_CHOICE.name)
            val type = ExerciseType.entries.firstOrNull { it.name == typeName } ?: ExerciseType.MULTIPLE_CHOICE

            val optsArr = obj.optJSONArray("options")
            val opts = if (optsArr != null) (0 until optsArr.length()).map { optsArr.optString(it) } else emptyList()

            val tokensArr = obj.optJSONArray("wordBankTokens")
            val tokens = if (tokensArr != null) (0 until tokensArr.length()).map { tokensArr.optString(it) } else emptyList()

            val pairsArr = obj.optJSONArray("matchPairs")
            val pairs = if (pairsArr != null) {
                (0 until pairsArr.length()).map { pIdx ->
                    val pObj = pairsArr.getJSONObject(pIdx)
                    MatchPair(pObj.optString("english"), pObj.optString("portuguese"))
                }
            } else emptyList()

            val accArr = obj.optJSONArray("acceptableAnswers")
            val acceptable = if (accArr != null) (0 until accArr.length()).map { accArr.optString(it) } else emptyList()

            Exercise(
                id = obj.optString("id", "${id}_ex_$i"),
                type = type,
                instructionPt = obj.optString("instructionPt"),
                prompt = obj.optString("prompt"),
                promptPt = obj.optString("promptPt"),
                options = opts,
                wordBankTokens = tokens,
                matchPairs = pairs,
                correctAnswer = obj.optString("correctAnswer"),
                acceptableAnswers = acceptable,
                audioText = obj.optString("audioText"),
                explanationPt = obj.optString("explanationPt"),
                grammarRuleRef = obj.optString("grammarRuleRef")
            )
        }
    }.getOrDefault(emptyList())

    val parsedRoleplay = if (roleplayJson.isNotBlank()) {
        runCatching {
            val rp = JSONObject(roleplayJson)
            val phrasesArr = rp.optJSONArray("suggestedPhrases")
            val phrases = if (phrasesArr != null) (0 until phrasesArr.length()).map { phrasesArr.optString(it) } else emptyList()
            RoleplayScenario(
                titlePt = rp.optString("titlePt"),
                aiPersona = rp.optString("aiPersona"),
                openingLineEn = rp.optString("openingLineEn"),
                openingTranslationPt = rp.optString("openingTranslationPt"),
                suggestedPhrases = phrases
            )
        }.getOrNull()
    } else null

    return Lesson(
        id = id,
        cefrLevel = CefrLevel.fromCode(cefrLevel),
        unitId = unitId,
        unitTitle = unitTitle,
        orderInUnit = orderInUnit,
        title = title,
        subtitle = subtitle,
        xpReward = xpReward,
        isAiGenerated = isAiGenerated,
        lessonNumberInLevel = lessonNumberInLevel,
        moduleNumber = moduleNumber,
        wordsRewardCount = wordsRewardCount,
        communicativeObjectivePt = communicativeObjectivePt,
        grammarTitle = grammarTitle,
        grammarExplanationPt = grammarExplanationPt,
        grammarTable = parsedTable,
        portugueseComparisonPt = portugueseComparisonPt,
        vocabulary = parsedVocab,
        examples = parsedExamples,
        culturalPronunciationTipPt = culturalPronunciationTipPt,
        exercises = parsedExercises,
        roleplayScenario = parsedRoleplay
    )
}
