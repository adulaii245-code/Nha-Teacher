package com.example.ai

import android.util.Log
import com.example.model.CefrLevel
import com.example.model.ExampleSentence
import com.example.model.Exercise
import com.example.model.ExerciseType
import com.example.model.ExamQuestion
import com.example.model.Lesson
import com.example.model.LessonBlueprint
import com.example.model.MatchPair
import com.example.model.RoleplayScenario
import com.example.model.TutorMessageDoc
import com.example.model.VocabItem
import com.example.model.WritingEvaluationResult
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiTutorService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

data class TutorReply(
    val replyEn: String,
    val correctionPt: String?,
    val translationPt: String
)

class GeminiTutorService {

    private val lessonSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string("Short engaging lesson title in Portuguese/English"),
            "subtitle" to Schema.string("Short subtitle in Portuguese"),
            "communicativeObjectivePt" to Schema.string("Clear communicative objective in Portuguese for this lesson"),
            "grammarTitle" to Schema.string("Grammar topic header in Portuguese"),
            "grammarExplanationPt" to Schema.string("Detailed grammar explanation in Portuguese covering affirmative, negative, interrogative and rules"),
            "grammarTable" to Schema.array(
                items = Schema.array(Schema.string()),
                description = "Compact 3-4 row conjugation/structure table where row 0 is headers"
            ),
            "portugueseComparisonPt" to Schema.string("Armadilhas para Brasileiros: direct comparison with Portuguese highlighting false cognates and common Lusophone mistakes"),
            "culturalPronunciationTipPt" to Schema.string("Natural pronunciation / connected speech / cultural note in Portuguese"),
            "vocabulary" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "word" to Schema.string(),
                        "phonetic" to Schema.string("IPA or simplified phonetic transcription"),
                        "translationPt" to Schema.string(),
                        "exampleEn" to Schema.string(),
                        "examplePt" to Schema.string()
                    )
                ),
                description = "6 key vocabulary items"
            ),
            "examples" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "en" to Schema.string(),
                        "pt" to Schema.string(),
                        "highlight" to Schema.string()
                    )
                ),
                description = "8 real example sentences"
            ),
            "exercises" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "type" to Schema.enumeration(
                            listOf("MULTIPLE_CHOICE", "WORD_BANK", "LISTENING", "MATCH_PAIRS", "SPEAKING", "ERROR_CORRECTION")
                        ),
                        "instructionPt" to Schema.string(),
                        "prompt" to Schema.string(),
                        "options" to Schema.array(Schema.string()),
                        "wordBankTokens" to Schema.array(Schema.string()),
                        "matchPairs" to Schema.array(
                            Schema.obj(
                                properties = mapOf(
                                    "english" to Schema.string(),
                                    "portuguese" to Schema.string()
                                )
                            )
                        ),
                        "correctAnswer" to Schema.string(),
                        "audioText" to Schema.string(),
                        "explanationPt" to Schema.string("Why the answer is right and common pitfall in Portuguese"),
                        "grammarRuleRef" to Schema.string()
                    ),
                    optionalProperties = listOf("options", "wordBankTokens", "matchPairs", "audioText")
                ),
                description = "10 varied progressive exercises"
            ),
            "roleplayScenario" to Schema.obj(
                properties = mapOf(
                    "titlePt" to Schema.string("Short roleplay situation title in Portuguese"),
                    "aiPersona" to Schema.string("Who the AI plays in this roleplay"),
                    "openingLineEn" to Schema.string("Friendly opening line in English tailored to the lesson"),
                    "openingTranslationPt" to Schema.string("Portuguese translation of openingLineEn"),
                    "suggestedPhrases" to Schema.array(Schema.string())
                )
            )
        ),
        optionalProperties = listOf("communicativeObjectivePt", "grammarTable", "roleplayScenario")
    )

    private val tutorReplySchema = Schema.obj(
        properties = mapOf(
            "replyEn" to Schema.string("Natural conversational reply in English tailored to the learner's CEFR level, ending with an engaging follow-up question."),
            "correctionPt" to Schema.string("If the user made any grammar/vocabulary/spelling mistake, explain the correction kindly in Portuguese with the corrected English version. If flawless, return empty string."),
            "translationPt" to Schema.string("Accurate natural Portuguese translation of replyEn.")
        )
    )

    private val examWritingSchema = Schema.obj(
        properties = mapOf(
            "evaluations" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionId" to Schema.string(),
                        "scorePoint" to Schema.integer("1 if the learner's response meets the communicative and grammatical rubric for this CEFR level, otherwise 0"),
                        "feedbackPt" to Schema.string("Specific diagnostic feedback in Portuguese (1-2 sentences) explaining strengths or errors")
                    )
                )
            ),
            "diagnosticSummaryPt" to Schema.string("Concise overall Portuguese diagnostic report across grammar, reading, listening, and writing with clear study recommendations.")
        )
    )

    private val primaryTextModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    private val fallbackTextModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private val primaryLessonModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = lessonSchema
                maxOutputTokens = 8192
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    private val fallbackLessonModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = lessonSchema
                maxOutputTokens = 8192
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private val primaryTutorModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = tutorReplySchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    private val fallbackTutorModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = tutorReplySchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private val primaryExamModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = examWritingSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            }
        )
    }

    private val fallbackExamModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = examWritingSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            }
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun generateBlueprintLesson(blueprint: LessonBlueprint): Lesson {
        val prompt = """
            Você é um especialista em Linguística Aplicada e Designer Instrucional da plataforma FluencyMaster AI (CEFR / Cambridge).
            Gere a lição oficial completa do currículo estruturado para falantes de português:
            - Nível CEFR: ${blueprint.cefrLevel.code} (${blueprint.cefrLevel.titlePt})
            - Módulo ${blueprint.moduleNumber}: ${blueprint.moduleTitlePt}
            - Aula ${blueprint.lessonNumberInLevel} de 200: "${blueprint.title}"
            - Foco gramatical e comunicativo: ${blueprint.grammarFocusPt}

            Requisitos pedagógicos obrigatórios:
            1. `communicativeObjectivePt`: 1 frase objetiva em português explicando o que o aluno conseguirá fazer ao concluir esta aula.
            2. `grammarExplanationPt`: explicação didática em português cobrindo estruturas Afirmativa, Negativa e Interrogativa e regras de uso.
            3. `grammarTable`: tabela com 3 a 4 linhas (linha 0 = cabeçalhos, ex: ["Forma", "Estrutura / Exemplo", "Tradução"]).
            4. `portugueseComparisonPt`: seção "Armadilhas para Brasileiros" alertando sobre falsos cognatos e transferência do português.
            5. `vocabulary`: exatamente 6 palavras/expressões essenciais com transcrição fonética IPA/simplificada, tradução e exemplo real.
            6. `examples`: 8 frases reais em inglês com tradução e destaque (`highlight`) rigorosamente no nível ${blueprint.cefrLevel.code}.
            7. `exercises`: 10 exercícios progressivos misturando `MULTIPLE_CHOICE`, `WORD_BANK`, `LISTENING` (`audioText` em inglês e 4 `options` em português), `MATCH_PAIRS` (4 pares com `correctAnswer="4/4"`), `SPEAKING` (`audioText` e `prompt` iguais em inglês) e ${if (blueprint.cefrLevel >= CefrLevel.B1) "ERROR_CORRECTION" else "MULTIPLE_CHOICE"}.
               - Para `WORD_BANK`, forneça `wordBankTokens` com as palavras corretas + 2 distratores e `correctAnswer` igual à frase correta.
               - Cada exercício deve ter `explanationPt` clara e `grammarRuleRef`.
            8. `roleplayScenario`: simulação realista de diálogo ligada exatamente ao tema "${blueprint.title}" com `titlePt`, `aiPersona`, `openingLineEn`, `openingTranslationPt` e 3 `suggestedPhrases` em inglês.
        """.trimIndent()

        val jsonString = runWithFallback(primaryLessonModel, fallbackLessonModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        return parseLessonFromJson(
            jsonString = jsonString,
            lessonId = blueprint.id,
            level = blueprint.cefrLevel,
            unitId = "mod_${blueprint.cefrLevel.code.lowercase()}_${blueprint.moduleNumber}",
            unitTitle = "Módulo ${blueprint.moduleNumber}: ${blueprint.moduleTitlePt}",
            orderInUnit = blueprint.lessonNumberInModule,
            lessonNumberInLevel = blueprint.lessonNumberInLevel,
            moduleNumber = blueprint.moduleNumber,
            wordsRewardCount = blueprint.wordsRewardCount,
            fallbackTitle = blueprint.title,
            fallbackSubtitle = blueprint.grammarFocusPt,
            xpReward = 40 + (blueprint.cefrLevel.ordinal * 10),
            isAiGenerated = false
        )
    }

    suspend fun generateCustomLesson(level: CefrLevel, topic: String): Lesson {
        val prompt = """
            Você é um designer instrucional especialista em aquisição de inglês para falantes de português.
            Crie uma lição completa e profundamente didática de nível CEFR ${level.code} (${level.titlePt}) sobre o tópico: "$topic".
            Requisitos obrigatórios:
            - `communicativeObjectivePt`: objetivo comunicativo claro em português.
            - Explicações gramaticais e culturais em português claro e envolvente, mais `grammarTable` com 3-4 linhas.
            - Comparação explícita com o português (Armadilhas para Brasileiros, falsos cognatos e erros comuns).
            - Exatamente 6 itens de vocabulário com transcrição fonética IPA, tradução e frase de exemplo.
            - Exatamente 8 exemplos reais com destaque da estrutura.
            - Exatamente 10 exercícios variados misturando MULTIPLE_CHOICE, WORD_BANK, LISTENING (preencha audioText em inglês e 4 options em PT), MATCH_PAIRS (4 pares com correctAnswer="4/4"), SPEAKING (audioText e prompt iguais em inglês) e ${if (level >= CefrLevel.B1) "ERROR_CORRECTION" else "MULTIPLE_CHOICE"}.
            - Para WORD_BANK: forneça wordBankTokens com as palavras corretas mais 2 distratores, e correctAnswer exatamente igual à frase correta em inglês.
            - `roleplayScenario` com situação prática sobre "$topic", `openingLineEn`, `openingTranslationPt` e 3 `suggestedPhrases`.
        """.trimIndent()

        val jsonString = runWithFallback(primaryLessonModel, fallbackLessonModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        val lessonId = "ai_${level.code.lowercase()}_${System.currentTimeMillis()}"
        return parseLessonFromJson(
            jsonString = jsonString,
            lessonId = lessonId,
            level = level,
            unitId = "ai_unit_${level.code}",
            unitTitle = "Estúdio IA (${level.code})",
            orderInUnit = 99,
            lessonNumberInLevel = 0,
            moduleNumber = 1,
            wordsRewardCount = 6,
            fallbackTitle = topic,
            fallbackSubtitle = "Lição personalizada gerada por IA",
            xpReward = 50 + (level.ordinal * 10),
            isAiGenerated = true
        )
    }

    private fun parseLessonFromJson(
        jsonString: String,
        lessonId: String,
        level: CefrLevel,
        unitId: String,
        unitTitle: String,
        orderInUnit: Int,
        lessonNumberInLevel: Int,
        moduleNumber: Int,
        wordsRewardCount: Int,
        fallbackTitle: String,
        fallbackSubtitle: String,
        xpReward: Int,
        isAiGenerated: Boolean
    ): Lesson {
        if (jsonString.isBlank()) {
            throw IllegalStateException("O modelo retornou uma resposta vazia ao gerar a lição.")
        }

        val root = JSONObject(jsonString)

        val grammarTableArr = root.optJSONArray("grammarTable")
        val grammarTable = if (grammarTableArr != null) {
            (0 until grammarTableArr.length()).mapNotNull { r ->
                val rowArr = grammarTableArr.optJSONArray(r) ?: return@mapNotNull null
                (0 until rowArr.length()).map { c -> rowArr.optString(c) }
            }
        } else emptyList()

        val vocabJson = root.getJSONArray("vocabulary")
        val vocabList = (0 until vocabJson.length()).map { i ->
            val obj = vocabJson.getJSONObject(i)
            VocabItem(
                word = obj.optString("word"),
                phonetic = obj.optString("phonetic"),
                translationPt = obj.optString("translationPt"),
                exampleEn = obj.optString("exampleEn"),
                examplePt = obj.optString("examplePt")
            )
        }

        val examplesJson = root.getJSONArray("examples")
        val exampleList = (0 until examplesJson.length()).map { i ->
            val obj = examplesJson.getJSONObject(i)
            ExampleSentence(
                en = obj.optString("en"),
                pt = obj.optString("pt"),
                highlight = obj.optString("highlight")
            )
        }

        val exJson = root.getJSONArray("exercises")
        val exerciseList = (0 until exJson.length()).map { i ->
            val obj = exJson.getJSONObject(i)
            val typeName = obj.optString("type", "MULTIPLE_CHOICE")
            val exType = ExerciseType.entries.firstOrNull { it.name == typeName } ?: ExerciseType.MULTIPLE_CHOICE

            val optsArr = obj.optJSONArray("options")
            val options = if (optsArr != null) (0 until optsArr.length()).map { optsArr.getString(it) } else emptyList()

            val tokensArr = obj.optJSONArray("wordBankTokens")
            val tokens = if (tokensArr != null) (0 until tokensArr.length()).map { tokensArr.getString(it) } else emptyList()

            val pairsArr = obj.optJSONArray("matchPairs")
            val pairs = if (pairsArr != null) {
                (0 until pairsArr.length()).map { pIdx ->
                    val po = pairsArr.getJSONObject(pIdx)
                    MatchPair(po.optString("english"), po.optString("portuguese"))
                }
            } else emptyList()

            Exercise(
                id = "${lessonId}_e${i + 1}",
                type = exType,
                instructionPt = obj.optString("instructionPt", "Responda ao exercício:"),
                prompt = obj.optString("prompt"),
                options = options,
                wordBankTokens = tokens,
                matchPairs = pairs,
                correctAnswer = obj.optString("correctAnswer"),
                audioText = obj.optString("audioText"),
                explanationPt = obj.optString("explanationPt"),
                grammarRuleRef = obj.optString("grammarRuleRef")
            )
        }

        val roleplayObj = root.optJSONObject("roleplayScenario")
        val roleplayScenario = if (roleplayObj != null) {
            val sugArr = roleplayObj.optJSONArray("suggestedPhrases")
            val suggestions = if (sugArr != null) (0 until sugArr.length()).map { sugArr.optString(it) }.filter { it.isNotBlank() } else emptyList()
            RoleplayScenario(
                titlePt = roleplayObj.optString("titlePt", "Simulação Prática: $fallbackTitle"),
                aiPersona = roleplayObj.optString("aiPersona", "Parceiro nativo de conversação"),
                openingLineEn = roleplayObj.optString("openingLineEn", "Hi! Let's practice '$fallbackTitle'. How would you start?"),
                openingTranslationPt = roleplayObj.optString("openingTranslationPt", "Oi! Vamos praticar '$fallbackTitle'. Como você começaria?"),
                suggestedPhrases = suggestions.ifEmpty { exampleList.take(3).map { it.en } }
            )
        } else null

        return Lesson(
            id = lessonId,
            cefrLevel = level,
            unitId = unitId,
            unitTitle = unitTitle,
            orderInUnit = orderInUnit,
            title = root.optString("title", fallbackTitle).ifBlank { fallbackTitle },
            subtitle = root.optString("subtitle", fallbackSubtitle).ifBlank { fallbackSubtitle },
            xpReward = xpReward,
            isAiGenerated = isAiGenerated,
            lessonNumberInLevel = lessonNumberInLevel,
            moduleNumber = moduleNumber,
            wordsRewardCount = wordsRewardCount,
            communicativeObjectivePt = root.optString("communicativeObjectivePt")
                .ifBlank { "Dominar '$fallbackTitle' em situações reais de comunicação (${level.code})." },
            grammarTitle = root.optString("grammarTitle", fallbackTitle).ifBlank { fallbackTitle },
            grammarExplanationPt = root.optString("grammarExplanationPt")
                .ifBlank { "Explicação estrutural do tópico $fallbackTitle em nível ${level.code}." },
            grammarTable = grammarTable,
            portugueseComparisonPt = root.optString("portugueseComparisonPt")
                .ifBlank { "Compare sempre a ordem das palavras e o uso de auxiliares com o português." },
            vocabulary = vocabList,
            examples = exampleList,
            culturalPronunciationTipPt = root.optString("culturalPronunciationTipPt")
                .ifBlank { "Pratique ouvindo as frases em velocidade normal e lenta para internalizar o ritmo." },
            exercises = exerciseList,
            roleplayScenario = roleplayScenario
        )
    }

    suspend fun sendRoleplayTurn(
        lesson: Lesson,
        history: List<Pair<String, String>>,
        userMessage: String,
        turnNumber: Int
    ): TutorReply {
        val scenario = lesson.roleplayScenario
        val systemPrompt = """
            Você está conduzindo a Etapa 3 (Roleplay Prático de 3 turnos) da aula "${lesson.title}" (nível ${lesson.cefrLevel.code}) do FluencyMaster AI.
            Cenário: ${scenario?.titlePt ?: lesson.title}
            Seu papel: ${scenario?.aiPersona ?: "Falante nativo amigável"}
            Tópico alvo que o aluno deve praticar: ${lesson.grammarTitle}
            Turno atual do aluno: $turnNumber de 3.
            Regras:
            1. Em `replyEn`: responda naturalmente ao que o aluno disse em inglês adequado ao nível ${lesson.cefrLevel.code} (1-2 frases). ${if (turnNumber >= 3) "Como este é o 3º turno, elogie a conversa e conclua o diálogo de forma natural." else "Termine com uma pergunta curta incentivando o aluno a usar a estrutura da aula."}
            2. Em `correctionPt`: se houver qualquer erro de gramática, vocabulário ou ortografia na fala do aluno, corrija gentilmente em português mostrando a frase ideal em inglês. Se estiver correta, retorne "".
            3. Em `translationPt`: tradução natural em português de `replyEn`.
        """.trimIndent()

        val recentHistory = history.takeLast(8).map { (role, text) ->
            content(if (role == "user") "user" else "model") {
                text(text)
            }
        }

        val jsonString = runWithFallback(primaryTutorModel, fallbackTutorModel) { model ->
            val fullHistory = listOf(
                content("user") { text(systemPrompt) },
                content("model") {
                    text("""{"replyEn":"Ready for this roleplay!","correctionPt":"","translationPt":"Pronto para este roleplay!"}""")
                }
            ) + recentHistory
            val chat = model.startChat(history = fullHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("O tutor não retornou resposta no roleplay.")
        }

        val json = JSONObject(jsonString)
        return TutorReply(
            replyEn = json.optString("replyEn", "Great job! Could you tell me a little more?"),
            correctionPt = json.optString("correctionPt").takeIf { it.isNotBlank() },
            translationPt = json.optString("translationPt", "")
        )
    }

    suspend fun evaluateExamWritingAndDiagnose(
        level: CefrLevel,
        writingQuestions: List<ExamQuestion>,
        userAnswers: Map<String, String>,
        objectiveBreakdown: String,
        missedModules: List<Int>
    ): Pair<List<WritingEvaluationResult>, String> {
        val promptsText = writingQuestions.joinToString("\n\n") { q ->
            val ans = userAnswers[q.id].orEmpty().trim().ifBlank { "(em branco)" }
            """
            ID: ${q.id}
            Módulo relacionado: ${q.relatedModuleNumber}
            Enunciado: ${q.promptPt}
            Contexto: ${q.contextEn}
            Rubrica: ${q.rubricPt}
            Resposta do aluno: "$ans"
            """.trimIndent()
        }

        val prompt = """
            Você é examinador oficial de certificação CEFR da plataforma FluencyMaster AI avaliando o Exame Final do nível ${level.code} (${level.titlePt}).
            Desempenho nos blocos objetivos anteriores: $objectiveBreakdown.
            Módulos com erros nos blocos objetivos: ${if (missedModules.isEmpty()) "Nenhum" else missedModules.joinToString(", ")}.

            Avalie rigorosamente cada uma das 5 respostas escritas abaixo (Bloco 4 - Produção Escrita):
            $promptsText

            Critérios de pontuação por questão (`scorePoint`):
            - Retorne 1 se a resposta for escrita em inglês compreensível, responder adequadamente à proposta e demonstrar domínio compatível com o nível ${level.code}.
            - Retorne 0 se estiver em branco, em português quando exigido inglês, incompreensível ou falhar gravemente na estrutura solicitada pela rubrica.
            - Em `feedbackPt`, dê um retorno objetivo e construtivo em português (1-2 frases).
            - Em `diagnosticSummaryPt`, gere um Relatório Diagnóstico consolidado em português (3-4 frases) comentando pontos fortes, fragilidades e o plano de revisão recomendado.
        """.trimIndent()

        val jsonString = runWithFallback(primaryExamModel, fallbackExamModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("Não foi possível concluir a correção da escrita pela IA.")
        }

        val root = JSONObject(jsonString)
        val evalArr = root.optJSONArray("evaluations")
        val rawMap = mutableMapOf<String, WritingEvaluationResult>()
        if (evalArr != null) {
            for (i in 0 until evalArr.length()) {
                val obj = evalArr.getJSONObject(i)
                val qId = obj.optString("questionId")
                if (qId.isNotBlank()) {
                    rawMap[qId] = WritingEvaluationResult(
                        questionId = qId,
                        scorePoint = obj.optInt("scorePoint", 0).coerceIn(0, 1),
                        feedbackPt = obj.optString("feedbackPt", "Avaliação registrada.")
                    )
                }
            }
        }

        val orderedResults = writingQuestions.map { q ->
            val answered = userAnswers[q.id].orEmpty().trim()
            if (answered.isBlank()) {
                WritingEvaluationResult(
                    questionId = q.id,
                    scorePoint = 0,
                    feedbackPt = "Questão deixada em branco."
                )
            } else {
                rawMap[q.id] ?: WritingEvaluationResult(
                    questionId = q.id,
                    scorePoint = 0,
                    feedbackPt = "Resposta não validada pela rubrica."
                )
            }
        }

        val summary = root.optString("diagnosticSummaryPt")
            .ifBlank { "Avaliação do Exame ${level.code} concluída. Confira sua nota por habilidade e as lições recomendadas." }

        return orderedResults to summary
    }

    suspend fun sendTutorMessage(
        level: CefrLevel,
        history: List<TutorMessageDoc>,
        userMessage: String
    ): TutorReply {
        val systemPrompt = """
            Você é o Tutor de Conversação de Inglês do FluencyMaster AI, conversando com um aluno falante de português no nível CEFR ${level.code} (${level.titlePt}).
            Regras:
            1. Responda em inglês natural adequado rigorosamente ao nível ${level.code} em `replyEn` (curto, 2-3 frases, terminando com uma pergunta envolvente).
            2. Se o aluno cometeu qualquer erro gramatical, lexical ou de ortografia na mensagem dele, escreva em `correctionPt` uma correção gentil em português mostrando a forma natural em inglês. Se a mensagem estiver perfeita ou for em português pedindo ajuda, ajude em `correctionPt` (ou deixe "" se estiver 100% correta).
            3. Em `translationPt`, forneça a tradução natural em português da sua resposta `replyEn`.
        """.trimIndent()

        val recentHistory = history.takeLast(12).map { msg ->
            content(if (msg.role == "user") "user" else "model") {
                text(msg.text)
            }
        }

        val jsonString = runWithFallback(primaryTutorModel, fallbackTutorModel) { model ->
            val fullHistory = listOf(
                content("user") { text(systemPrompt) },
                content("model") { text("""{"replyEn":"Got it! Ready to chat at ${level.code} level.","correctionPt":"","translationPt":"Entendido! Pronto para conversar no nível ${level.code}."}""") }
            ) + recentHistory
            val chat = model.startChat(history = fullHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("O tutor não retornou resposta.")
        }

        val json = JSONObject(jsonString)
        return TutorReply(
            replyEn = json.optString("replyEn", "Could you repeat that, please?"),
            correctionPt = json.optString("correctionPt").takeIf { it.isNotBlank() },
            translationPt = json.optString("translationPt", "")
        )
    }

    fun explainMistakeStream(
        level: CefrLevel,
        prompt: String,
        correctAnswer: String,
        userAnswer: String,
        ruleSummary: String
    ): Flow<String> = flow {
        val aiPrompt = """
            Um estudante brasileiro de inglês nível ${level.code} clicou em "Não entendi por que errei".
            Questão: "$prompt"
            Resposta do aluno: "${userAnswer.ifBlank { "(em branco)" }}"
            Resposta correta: "$correctAnswer"
            Regra resumida: "$ruleSummary"

            Explique em português de forma acolhedora, cristalina e didática (máximo 4 frases curtas):
            1) Por que a resposta do aluno não funciona nesse contexto (mencione interferência do português se aplicável).
            2) Como lembrar facilmente da forma correta com um mini-exemplo extra.
        """.trimIndent()

        val buffer = StringBuilder()
        var emittedAny = false
        try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                primaryTextModel.generateContentStream(aiPrompt).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        emittedAny = true
                        buffer.append(delta)
                        emit(buffer.toString())
                    }
                }
            }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            if (!emittedAny) {
                Log.w(TAG, "Primary mistake explainer timed out; falling back", e)
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    fallbackTextModel.generateContentStream(aiPrompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            emit(buffer.toString())
                        }
                    }
                }
            } else throw e
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!emittedAny && isTransientAiFailure(e)) {
                Log.w(TAG, "Primary mistake explainer transient error; falling back", e)
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    fallbackTextModel.generateContentStream(aiPrompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            emit(buffer.toString())
                        }
                    }
                }
            } else throw e
        }
    }
}
