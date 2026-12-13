package com.example

import com.example.data.CurriculumCatalog
import com.example.data.CurriculumRepository
import com.example.data.LevelExamRepository
import com.example.model.CefrLevel
import com.example.model.ExamBlockType
import com.example.model.WritingEvaluationResult
import com.example.speech.SpeechRecognizerHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun curriculum_coversAllSixCefrLevelsWithRichLessons() {
        CefrLevel.entries.forEach { level ->
            val units = CurriculumRepository.unitsForLevel(level)
            assertTrue("Expected at least 3 units for ${level.code}", units.size >= 3)
            val lessons = units.flatMap { it.lessons }
            assertTrue("Expected at least 6 lessons for ${level.code}", lessons.size >= 6)
            lessons.forEach { lesson ->
                assertTrue("Lesson ${lesson.id} grammar explanation should not be blank", lesson.grammarExplanationPt.isNotBlank())
                assertTrue("Lesson ${lesson.id} should have >= 5 vocab items", lesson.vocabulary.size >= 5)
                assertTrue("Lesson ${lesson.id} should have >= 5 examples", lesson.examples.size >= 5)
                assertTrue("Lesson ${lesson.id} should have >= 8 exercises", lesson.exercises.size >= 8)
            }
        }
    }

    @Test
    fun curriculumCatalog_contains1200LessonsAndWordGoals() {
        assertEquals(120, CurriculumCatalog.allModules.size)
        assertEquals(1200, CurriculumCatalog.allBlueprints.size)
        assertEquals(1200, CurriculumCatalog.allBlueprints.map { it.id }.distinct().size)

        CefrLevel.entries.forEach { level ->
            val modules = CurriculumCatalog.modulesForLevel(level)
            assertEquals("Expected 20 modules for ${level.code}", 20, modules.size)
            val lessons = modules.flatMap { it.lessons }
            assertEquals("Expected 200 lessons for ${level.code}", 200, lessons.size)
            assertEquals("Expected word goal sum for ${level.code}", level.wordGoal, lessons.sumOf { it.wordsRewardCount })
            lessons.filter { it.preloadedLessonId != null }.forEach { bp ->
                assertNotNull("Preloaded lesson ${bp.id} missing", CurriculumRepository.findLessonById(bp.id))
            }
        }
    }

    @Test
    fun levelExam_enforces25QuestionsAnd80PercentNonZeroRule() {
        CefrLevel.entries.forEach { level ->
            val questions = LevelExamRepository.questionsForLevel(level)
            assertEquals("Expected 25 questions for ${level.code}", 25, questions.size)
            assertEquals(8, questions.count { it.block == ExamBlockType.GRAMMAR })
            assertEquals(6, questions.count { it.block == ExamBlockType.READING })
            assertEquals(6, questions.count { it.block == ExamBlockType.LISTENING })
            assertEquals(5, questions.count { it.block == ExamBlockType.WRITING })
        }

        val a1Questions = LevelExamRepository.questionsForLevel(CefrLevel.A1)
        val allCorrectOptions = a1Questions
            .filter { it.block != ExamBlockType.WRITING }
            .associate { it.id to it.correctIndex }
        val perfectWriting = a1Questions
            .filter { it.block == ExamBlockType.WRITING }
            .map { WritingEvaluationResult(it.id, 1, "Excelente") }

        val passResult = LevelExamRepository.evaluateExam(CefrLevel.A1, allCorrectOptions, perfectWriting)
        assertTrue(passResult.passed)
        assertEquals(100, passResult.overallPercent)
        assertTrue(passResult.remediationLessonIds.isEmpty())

        // Zero writing block even with 20/25 (80%) must FAIL certification
        val zeroWriting = a1Questions
            .filter { it.block == ExamBlockType.WRITING }
            .map { WritingEvaluationResult(it.id, 0, "Em branco") }
        val zeroBlockFail = LevelExamRepository.evaluateExam(CefrLevel.A1, allCorrectOptions, zeroWriting)
        assertEquals(80, zeroBlockFail.overallPercent)
        assertTrue(zeroBlockFail.hasZeroedBlock)
        assertFalse(zeroBlockFail.passed)
        assertTrue(zeroBlockFail.remediationLessonIds.isNotEmpty())
    }

    @Test
    fun placementTest_evaluatesProgressiveLevelsCorrectly() {
        val zeroScore = emptyMap<CefrLevel, Int>()
        assertEquals(CefrLevel.A1, CurriculumRepository.evaluatePlacementLevel(zeroScore))

        val upToB1 = mapOf(
            CefrLevel.A1 to 2,
            CefrLevel.A2 to 2,
            CefrLevel.B1 to 2
        )
        assertEquals(CefrLevel.B1, CurriculumRepository.evaluatePlacementLevel(upToB1))

        val fullC2 = CefrLevel.entries.associateWith { 2 }
        assertEquals(CefrLevel.C2, CurriculumRepository.evaluatePlacementLevel(fullC2))
    }

    @Test
    fun speechMatchPercent_handlesContractionsAndPunctuation() {
        val score = SpeechRecognizerHelper.computeMatchPercent(
            expected = "I'm not going to skip this class!",
            actual = "I am not going to skip this class"
        )
        assertEquals(100, score)
    }
}
