package com.example.data

import com.example.model.CefrLevel
import com.example.model.ExamBlockType
import com.example.model.ExamQuestion
import com.example.model.WritingEvaluationResult

data class ExamEvaluationSummary(
    val level: CefrLevel,
    val grammarScore: Int,
    val readingScore: Int,
    val listeningScore: Int,
    val writingScore: Int,
    val totalCorrect: Int,
    val totalQuestions: Int,
    val overallPercent: Int,
    val hasZeroedBlock: Boolean,
    val passed: Boolean,
    val weakModules: List<Int>,
    val remediationLessonIds: List<String>,
    val writingFeedbacks: List<WritingEvaluationResult>
)

object LevelExamRepository {

    fun questionsForLevel(level: CefrLevel): List<ExamQuestion> = when (level) {
        CefrLevel.A1 -> LevelExamQuestionsPart1.a1Exam
        CefrLevel.A2 -> LevelExamQuestionsPart1.a2Exam
        CefrLevel.B1 -> LevelExamQuestionsPart1.b1Exam
        CefrLevel.B2 -> LevelExamQuestionsPart2.b2Exam
        CefrLevel.C1 -> LevelExamQuestionsPart2.c1Exam
        CefrLevel.C2 -> LevelExamQuestionsPart2.c2Exam
    }

    fun evaluateExam(
        level: CefrLevel,
        selectedObjectiveOptions: Map<String, Int>,
        writingEvaluations: List<WritingEvaluationResult>
    ): ExamEvaluationSummary {
        val questions = questionsForLevel(level)
        var grammarScore = 0
        var readingScore = 0
        var listeningScore = 0
        val missedModules = mutableSetOf<Int>()

        questions.forEach { q ->
            when (q.block) {
                ExamBlockType.GRAMMAR -> {
                    if (selectedObjectiveOptions[q.id] == q.correctIndex) grammarScore++
                    else missedModules.add(q.relatedModuleNumber)
                }
                ExamBlockType.READING -> {
                    if (selectedObjectiveOptions[q.id] == q.correctIndex) readingScore++
                    else missedModules.add(q.relatedModuleNumber)
                }
                ExamBlockType.LISTENING -> {
                    if (selectedObjectiveOptions[q.id] == q.correctIndex) listeningScore++
                    else missedModules.add(q.relatedModuleNumber)
                }
                ExamBlockType.WRITING -> {
                    val eval = writingEvaluations.firstOrNull { it.questionId == q.id }
                    if (eval == null || eval.scorePoint <= 0) {
                        missedModules.add(q.relatedModuleNumber)
                    }
                }
            }
        }

        val writingScore = writingEvaluations.sumOf { it.scorePoint.coerceIn(0, 1) }.coerceIn(0, 5)
        val totalCorrect = grammarScore + readingScore + listeningScore + writingScore
        val totalQuestions = questions.size.coerceAtLeast(25)
        val overallPercent = ((totalCorrect.toFloat() / totalQuestions.toFloat()) * 100f).toInt().coerceIn(0, 100)
        val hasZeroedBlock = grammarScore == 0 || readingScore == 0 || listeningScore == 0 || writingScore == 0
        val passed = overallPercent >= 80 && !hasZeroedBlock

        val orderedWeakModules = missedModules.sorted().take(5).ifEmpty { listOf(1, 2) }
        val levelModules = CurriculumCatalog.modulesForLevel(level)
        val remediationLessons = if (passed) {
            emptyList()
        } else {
            orderedWeakModules.mapNotNull { modNum ->
                levelModules.firstOrNull { it.moduleNumber == modNum }?.lessons?.firstOrNull()?.id
            }.distinct().take(5)
        }

        return ExamEvaluationSummary(
            level = level,
            grammarScore = grammarScore,
            readingScore = readingScore,
            listeningScore = listeningScore,
            writingScore = writingScore,
            totalCorrect = totalCorrect,
            totalQuestions = totalQuestions,
            overallPercent = overallPercent,
            hasZeroedBlock = hasZeroedBlock,
            passed = passed,
            weakModules = orderedWeakModules,
            remediationLessonIds = remediationLessons,
            writingFeedbacks = writingEvaluations
        )
    }
}
