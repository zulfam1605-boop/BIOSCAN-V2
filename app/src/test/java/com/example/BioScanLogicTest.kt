package com.example

import com.example.data.BioScanRepository
import com.example.model.KKM_PASSING_SCORE
import com.example.model.KingdomType
import com.example.model.QuizResult
import com.example.model.UserProgressState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BioScanLogicTest {

    @Test
    fun allMaterialsHaveFiveValidMultipleChoiceQuestions() {
        assertEquals(3, BioScanRepository.materials.size)
        BioScanRepository.materials.forEach { material ->
            assertEquals(5, material.quiz.size)
            material.quiz.forEach { q ->
                assertEquals(4, q.options.size)
                assertTrue(q.correctIndex in 0..3)
            }
        }
    }

    @Test
    fun materialUnlockingFollowsKkm75Rule() {
        val initial = UserProgressState(username = "Budi", isLoggedIn = true)
        assertTrue(initial.isMaterialUnlocked(1))
        assertFalse(initial.isMaterialUnlocked(2))
        assertFalse(initial.isMaterialUnlocked(3))

        val failedMateri1 = initial.copy(
            quizResults = mapOf(1 to QuizResult(materialId = 1, score = 60, correctCount = 3, totalCount = 5))
        )
        assertFalse(failedMateri1.quizResults[1]!!.isPassed)
        assertFalse(failedMateri1.isMaterialUnlocked(2))

        val passedMateri1 = initial.copy(
            quizResults = mapOf(1 to QuizResult(materialId = 1, score = 80, correctCount = 4, totalCount = 5))
        )
        assertTrue(passedMateri1.quizResults[1]!!.isPassed)
        assertTrue(passedMateri1.isMaterialUnlocked(2))
        assertFalse(passedMateri1.isMaterialUnlocked(3))

        val passedMateri2 = passedMateri1.copy(
            quizResults = passedMateri1.quizResults + (2 to QuizResult(2, 100, 5, 5))
        )
        assertTrue(passedMateri2.isMaterialUnlocked(3))
        assertEquals(KKM_PASSING_SCORE, 75)
    }

    @Test
    fun allFiveMissionsHaveHintsForEveryWrongKingdom() {
        assertEquals(5, BioScanRepository.missions.size)
        BioScanRepository.missions.forEach { mission ->
            val otherKingdoms = KingdomType.entries.filter { it != mission.kingdom }
            otherKingdoms.forEach { wrong ->
                assertTrue(
                    "Missing wrong hint for ${mission.id} -> $wrong",
                    mission.wrongHints.containsKey(wrong)
                )
            }
        }
    }

    @Test
    fun overallCompletionPercentageCalculatesAccurately() {
        val state = UserProgressState(
            username = "Siti",
            isLoggedIn = true,
            quizResults = mapOf(
                1 to QuizResult(1, 80, 4, 5),
                2 to QuizResult(2, 60, 3, 5)
            ),
            completedMissions = setOf("mission_plantae", "mission_fungi", "mission_animalia")
        )
        // 1 passed material + 3 missions = 4 / 8 = 50%
        assertEquals(1, state.passedMaterialsCount)
        assertEquals(2, state.unpassedMaterialsCount)
        assertEquals(33, state.materialCompletionPercent)
        assertEquals(50, state.overallCompletionPercent)
    }
}
