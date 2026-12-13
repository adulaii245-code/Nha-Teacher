package com.example.model

import androidx.compose.runtime.Immutable

@Immutable
enum class CefrLevel(
    val code: String,
    val titlePt: String,
    val subtitlePt: String,
    val badgeColorHex: Long,
    val wordGoal: Int
) {
    A1("A1", "Iniciante", "Sobrevivência e estruturas básicas", 0xFF10B981, 1000),
    A2("A2", "Básico", "Rotinas, passado e futuro simples", 0xFF06B6D4, 2000),
    B1("B1", "Intermediário", "Experiências, condicionais e voz passiva", 0xFF4F46E5, 3500),
    B2("B2", "Intermediário Sup.", "Fluência argumentativa e negócios", 0xFF8B5CF6, 6000),
    C1("C1", "Avançado", "Inversões, subjuntivo e precisão formal", 0xFFF59E0B, 9000),
    C2("C2", "Proficiente", "Maestria estilística, retórica e sutilezas", 0xFFF43F5E, 15000);

    companion object {
        fun fromCode(code: String): CefrLevel =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: A1
    }
}

@Immutable
data class VocabItem(
    val word: String,
    val phonetic: String,
    val translationPt: String,
    val exampleEn: String,
    val examplePt: String
)

@Immutable
data class ExampleSentence(
    val en: String,
    val pt: String,
    val highlight: String = ""
)

@Immutable
enum class ExerciseType(val labelPt: String) {
    MULTIPLE_CHOICE("Múltipla Escolha"),
    WORD_BANK("Ordenar Frase"),
    LISTENING("Compreensão Auditiva"),
    MATCH_PAIRS("Pares Correspondentes"),
    SPEAKING("Prática de Pronúncia"),
    ERROR_CORRECTION("Correção de Erro")
}

@Immutable
data class MatchPair(
    val english: String,
    val portuguese: String
)

@Immutable
data class Exercise(
    val id: String,
    val type: ExerciseType,
    val instructionPt: String,
    val prompt: String,
    val promptPt: String = "",
    val options: List<String> = emptyList(),
    val wordBankTokens: List<String> = emptyList(),
    val matchPairs: List<MatchPair> = emptyList(),
    val correctAnswer: String,
    val acceptableAnswers: List<String> = emptyList(),
    val audioText: String = "",
    val explanationPt: String,
    val grammarRuleRef: String
)

@Immutable
data class RoleplayScenario(
    val titlePt: String,
    val aiPersona: String,
    val openingLineEn: String,
    val openingTranslationPt: String,
    val suggestedPhrases: List<String> = emptyList()
)

@Immutable
data class Lesson(
    val id: String,
    val cefrLevel: CefrLevel,
    val unitId: String,
    val unitTitle: String,
    val orderInUnit: Int,
    val title: String,
    val subtitle: String,
    val xpReward: Int = 40,
    val isAiGenerated: Boolean = false,
    val lessonNumberInLevel: Int = 0,
    val moduleNumber: Int = 1,
    val wordsRewardCount: Int = 5,
    val communicativeObjectivePt: String = "",
    // Etapa 1: Imersão e Aula Teórica Profunda
    val grammarTitle: String,
    val grammarExplanationPt: String,
    val grammarTable: List<List<String>> = emptyList(),
    val portugueseComparisonPt: String,
    val vocabulary: List<VocabItem>,
    val examples: List<ExampleSentence>,
    val culturalPronunciationTipPt: String,
    // Etapa 2: Treino Interativo Estilo Duolingo
    val exercises: List<Exercise>,
    // Etapa 3: Roleplay Guiado
    val roleplayScenario: RoleplayScenario? = null
)

@Immutable
data class CurriculumUnit(
    val id: String,
    val cefrLevel: CefrLevel,
    val order: Int,
    val titlePt: String,
    val descriptionPt: String,
    val lessons: List<Lesson>
)

@Immutable
data class LessonBlueprint(
    val id: String,
    val cefrLevel: CefrLevel,
    val moduleNumber: Int,
    val lessonNumberInModule: Int,
    val lessonNumberInLevel: Int,
    val moduleTitlePt: String,
    val title: String,
    val grammarFocusPt: String,
    val wordsRewardCount: Int,
    val preloadedLessonId: String? = null
)

@Immutable
data class ModuleBlueprint(
    val id: String,
    val cefrLevel: CefrLevel,
    val moduleNumber: Int,
    val titlePt: String,
    val descriptionPt: String,
    val lessons: List<LessonBlueprint>
)

@Immutable
data class PlacementQuestion(
    val id: String,
    val targetLevel: CefrLevel,
    val questionPt: String,
    val sentenceEn: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationPt: String
)

@Immutable
enum class ExamBlockType(val labelPt: String, val maxScore: Int) {
    GRAMMAR("Bloco 1: Gramática e Estrutura", 8),
    READING("Bloco 2: Interpretação de Texto e Diálogos", 6),
    LISTENING("Bloco 3: Compreensão Auditiva (Listening)", 6),
    WRITING("Bloco 4: Produção Escrita / Comunicação Livre", 5)
}

@Immutable
data class ExamQuestion(
    val id: String,
    val block: ExamBlockType,
    val promptPt: String,
    val contextEn: String = "",
    val audioText: String = "",
    val options: List<String> = emptyList(),
    val correctIndex: Int = -1,
    val rubricPt: String = "",
    val relatedModuleNumber: Int = 1
)

@Immutable
data class WritingEvaluationResult(
    val questionId: String,
    val scorePoint: Int, // 0 or 1
    val feedbackPt: String
)
