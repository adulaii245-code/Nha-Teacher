package com.example.data

import com.example.model.CefrLevel
import com.example.model.CurriculumUnit
import com.example.model.Lesson
import com.example.model.PlacementQuestion

object CurriculumRepository {

    val allUnits: List<CurriculumUnit> by lazy {
        CurriculumA1.units +
            CurriculumA2.units +
            CurriculumB1.units +
            CurriculumB2.units +
            CurriculumC1.units +
            CurriculumC2.units
    }

    val allLessons: List<Lesson> by lazy {
        allUnits.flatMap { it.lessons }
    }

    fun unitsForLevel(level: CefrLevel): List<CurriculumUnit> = when (level) {
        CefrLevel.A1 -> CurriculumA1.units
        CefrLevel.A2 -> CurriculumA2.units
        CefrLevel.B1 -> CurriculumB1.units
        CefrLevel.B2 -> CurriculumB2.units
        CefrLevel.C1 -> CurriculumC1.units
        CefrLevel.C2 -> CurriculumC2.units
    }

    fun findLessonById(lessonId: String, customLessons: List<Lesson> = emptyList()): Lesson? {
        val raw = allLessons.firstOrNull { it.id == lessonId }
            ?: customLessons.firstOrNull { it.id == lessonId }
            ?: return null
        return enrichWithBlueprint(raw)
    }

    fun enrichWithBlueprint(lesson: Lesson): Lesson {
        val bp = CurriculumCatalog.findBlueprintById(lesson.id)
        val defaultObjective = lesson.communicativeObjectivePt.ifBlank {
            bp?.let {
                "Ao fim da Aula ${it.lessonNumberInLevel}/200 (${it.cefrLevel.code}), você dominará: ${it.grammarFocusPt}."
            } ?: "Dominar '${lesson.title}' com confiança em situações reais (${lesson.cefrLevel.code})."
        }
        val defaultRoleplay = lesson.roleplayScenario ?: com.example.model.RoleplayScenario(
            titlePt = "Simulação Prática: ${lesson.title}",
            aiPersona = "Falante nativo amigável praticando ${lesson.title} no nível ${lesson.cefrLevel.code}",
            openingLineEn = when (lesson.cefrLevel) {
                CefrLevel.A1 -> "Hi! Nice to meet you! Let's practice '${lesson.title}'. How are you today?"
                CefrLevel.A2 -> "Hey there! Today we are practicing '${lesson.title}'. Could you tell me a quick example from your routine?"
                CefrLevel.B1 -> "Hello! Let's apply '${lesson.title}' in a real conversation. What's your experience with this topic?"
                CefrLevel.B2 -> "Welcome! Let's discuss '${lesson.title}' naturally. How would you approach a real-world situation involving this?"
                CefrLevel.C1 -> "Good to see you. Let's explore '${lesson.title}' in depth. What subtle point stands out most to you here?"
                CefrLevel.C2 -> "Splendid to speak with you. Let's put '${lesson.title}' to the test in nuanced dialogue—what's your candid take?"
            },
            openingTranslationPt = when (lesson.cefrLevel) {
                CefrLevel.A1 -> "Oi! Prazer em te conhecer! Vamos praticar '${lesson.title}'. Como você está hoje?"
                CefrLevel.A2 -> "Olá! Hoje estamos praticando '${lesson.title}'. Você pode me contar um exemplo rápido da sua rotina?"
                CefrLevel.B1 -> "Olá! Vamos aplicar '${lesson.title}' em uma conversa real. Qual é a sua experiência com este tema?"
                CefrLevel.B2 -> "Bem-vindo! Vamos conversar naturalmente sobre '${lesson.title}'. Como você abordaria uma situação real envolvendo isso?"
                CefrLevel.C1 -> "Que bom te ver. Vamos explorar '${lesson.title}' em profundidade. Que nuance mais se destaca para você aqui?"
                CefrLevel.C2 -> "Excelente conversar com você. Vamos testar '${lesson.title}' em diálogo refinado — qual a sua visão franca?"
            },
            suggestedPhrases = lesson.examples.take(3).map { it.en }
        )
        return lesson.copy(
            lessonNumberInLevel = if (lesson.lessonNumberInLevel > 0) lesson.lessonNumberInLevel else (bp?.lessonNumberInLevel ?: 0),
            moduleNumber = bp?.moduleNumber ?: lesson.moduleNumber,
            wordsRewardCount = bp?.wordsRewardCount ?: lesson.wordsRewardCount,
            communicativeObjectivePt = defaultObjective,
            roleplayScenario = defaultRoleplay
        )
    }

    val placementQuestions: List<PlacementQuestion> = listOf(
        // A1 (2 questions)
        PlacementQuestion(
            id = "pl_1",
            targetLevel = CefrLevel.A1,
            questionPt = "Escolha a frase correta para dizer sua idade e origem:",
            sentenceEn = "___ 25 years old and ___ from Brazil.",
            options = listOf("I am / I am", "I have / I am", "I am / I have", "Have / Is"),
            correctIndex = 0,
            explanationPt = "Idade e origem usam o verbo To Be ('I am 25 years old')."
        ),
        PlacementQuestion(
            id = "pl_2",
            targetLevel = CefrLevel.A1,
            questionPt = "Complete com as preposições corretas:",
            sentenceEn = "The class starts ___ Monday ___ 8:00 a.m. ___ London.",
            options = listOf("on / at / in", "in / at / on", "at / on / in", "on / in / at"),
            correctIndex = 0,
            explanationPt = "Dias -> on, horários -> at, cidades -> in."
        ),
        // A2 (2 questions)
        PlacementQuestion(
            id = "pl_3",
            targetLevel = CefrLevel.A2,
            questionPt = "Complete no Simple Past:",
            sentenceEn = "Yesterday I ___ to the mall, but I ___ anything.",
            options = listOf("went / didn't buy", "goed / didn't bought", "went / didn't bought", "go / wasn't buy"),
            correctIndex = 0,
            explanationPt = "Na negativa com 'didn't', o verbo volta para a forma base ('buy')."
        ),
        PlacementQuestion(
            id = "pl_4",
            targetLevel = CefrLevel.A2,
            questionPt = "Escolha o modal e substantivo corretos:",
            sentenceEn = "Could you give me ___? You ___ skip this step.",
            options = listOf("some advice / shouldn't", "an advice / shouldn't to", "many advices / don't should", "some advices / mustn't to"),
            correctIndex = 0,
            explanationPt = "'Advice' é incontável e modais não levam 'to'."
        ),
        // B1 (2 questions)
        PlacementQuestion(
            id = "pl_5",
            targetLevel = CefrLevel.B1,
            questionPt = "Contraste Present Perfect e Simple Past:",
            sentenceEn = "I ___ in Dublin since 2022, and I ___ my degree last year.",
            options = listOf("have lived / finished", "live / finished", "lived / have finished", "am living / finished"),
            correctIndex = 0,
            explanationPt = "'Since 2022' exige Present Perfect ('have lived'); 'last year' pede Simple Past ('finished')."
        ),
        PlacementQuestion(
            id = "pl_6",
            targetLevel = CefrLevel.B1,
            questionPt = "Complete a Second Conditional e a preposição correta:",
            sentenceEn = "If I ___ more time, I would look forward to ___ you.",
            options = listOf("had / meeting", "would have / meet", "had / meet", "have / meeting"),
            correctIndex = 0,
            explanationPt = "2nd Conditional usa Simple Past após 'if', e 'look forward to' pede verbo no -ing."
        ),
        // B2 (2 questions)
        PlacementQuestion(
            id = "pl_7",
            targetLevel = CefrLevel.B2,
            questionPt = "Aplique Mixed Conditional (passado afetando o presente):",
            sentenceEn = "If she had accepted that offer in 2021, she ___ leading the team today.",
            options = listOf("would be", "would have been", "will be", "is being"),
            correctIndex = 0,
            explanationPt = "Condição passada ('had accepted') com consequência presente ('today') -> 'would be'."
        ),
        PlacementQuestion(
            id = "pl_8",
            targetLevel = CefrLevel.B2,
            questionPt = "Escolha o modal perfeito de dedução negativa:",
            sentenceEn = "She ___ forgotten the call — I just reminded her five minutes ago!",
            options = listOf("can't have", "mustn't have", "shouldn't have", "didn't have"),
            correctIndex = 0,
            explanationPt = "O oposto lógico de 'must have' em deduções é 'can't have'."
        ),
        // C1 (2 questions)
        PlacementQuestion(
            id = "pl_9",
            targetLevel = CefrLevel.C1,
            questionPt = "Complete a inversão negativa enfática:",
                            sentenceEn = "No sooner had we launched the update ___ traffic doubled.",
            options = listOf("than", "when", "that", "then"),
            correctIndex = 0,
            explanationPt = "'No sooner' forma par correlativo obrigatório com 'than'."
        ),
        PlacementQuestion(
            id = "c1_pl_10",
            targetLevel = CefrLevel.C1,
            questionPt = "Aplique o Subjuntivo Mandativo formal:",
            sentenceEn = "The board insisted that the audit ___ completed before Friday.",
            options = listOf("be", "is", "will be", "was being"),
            correctIndex = 0,
            explanationPt = "O subjuntivo mandativo usa o verbo na forma base pura ('be')."
        ),
        // C2 (2 questions)
        PlacementQuestion(
            id = "pl_11",
            targetLevel = CefrLevel.C2,
            questionPt = "Complete a concessão estilística C2:",
            sentenceEn = "___ the task may appear, we have the expertise to prevail.",
            options = listOf("Daunting though", "Though daunting", "Despite daunting", "Albeit daunting"),
            correctIndex = 0,
            explanationPt = "A inversão concessiva culta segue 'Adjetivo + though/as + sujeito + verbo'."
        ),
        PlacementQuestion(
            id = "pl_12",
            targetLevel = CefrLevel.C2,
            questionPt = "Escolha o par semântico exato para um mediador imparcial e dedução:",
            sentenceEn = "A ___ mediator listens carefully before ___ any conclusion.",
            options = listOf("disinterested / inferring", "uninterested / implying", "disinterested / implying", "uninterested / inferring"),
            correctIndex = 0,
            explanationPt = "'Disinterested' = imparcial; quem analisa os fatos 'infers' (deduz)."
        )
    )

    fun evaluatePlacementLevel(correctByLevel: Map<CefrLevel, Int>): CefrLevel {
        val levels = CefrLevel.entries
        var highestUnlocked = CefrLevel.A1
        for (level in levels) {
            val score = correctByLevel[level] ?: 0
            if (level == CefrLevel.A1) {
                highestUnlocked = CefrLevel.A1
            } else if (score >= 2) {
                highestUnlocked = level
            } else if (score == 1 && level.ordinal == highestUnlocked.ordinal + 1 && level <= CefrLevel.B1) {
                // Allow partial credit at A2/B1 if previous level passed cleanly
                highestUnlocked = level
                break
            } else {
                break
            }
        }
        return highestUnlocked
    }
}
