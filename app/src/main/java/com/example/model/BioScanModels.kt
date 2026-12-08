package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.BioBrightGreen
import com.example.ui.theme.BioDarkGreen
import com.example.ui.theme.BioLightGreen
import com.example.ui.theme.BioLogoGreen

const val KKM_PASSING_SCORE = 75

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class MaterialSection(
    val title: String,
    val summary: String,
    val exampleLabel: String,
    val everydayExample: String,
    val illustrationKey: String
)

data class VideoLessonSlide(
    val timestampLabel: String,
    val heading: String,
    val narration: String
)

data class VideoLessonInfo(
    val title: String,
    val durationLabel: String,
    val summary: String,
    val videoEmbedUrl: String,
    val slides: List<VideoLessonSlide>
)

data class LearningMaterial(
    val id: Int,
    val codeLabel: String,
    val title: String,
    val subtitle: String,
    val objective: String,
    val topics: List<String>,
    val sections: List<MaterialSection>,
    val videoLesson: VideoLessonInfo,
    val quiz: List<QuizQuestion>
)

enum class KingdomType(
    val displayName: String,
    val shortName: String,
    val badgeColor: Color,
    val tagline: String
) {
    PLANTAE(
        displayName = "KINGDOM PLANTAE",
        shortName = "Plantae",
        badgeColor = BioLightGreen,
        tagline = "Tumbuhan hijau berfotosintesis"
    ),
    FUNGI(
        displayName = "KINGDOM FUNGI",
        shortName = "Fungi",
        badgeColor = Color(0xFFD98A3C),
        tagline = "Jamur pengurai tanpa klorofil"
    ),
    ANIMALIA(
        displayName = "KINGDOM ANIMALIA",
        shortName = "Animalia",
        badgeColor = Color(0xFFE07A3C),
        tagline = "Hewan multiseluler bergerak aktif"
    ),
    PROTISTA(
        displayName = "KINGDOM PROTISTA",
        shortName = "Protista",
        badgeColor = BioDarkGreen,
        tagline = "Eukariota mikroskopis sederhana"
    ),
    MONERA(
        displayName = "KINGDOM MONERA",
        shortName = "Monera",
        badgeColor = BioLogoGreen,
        tagline = "Organisme prokariota bersel satu"
    )
}

data class SpecimenMission(
    val id: String,
    val kingdom: KingdomType,
    val specimenName: String,
    val scientificName: String,
    val observationHint: String,
    val description: String,
    val characteristics: List<String>,
    val successExplanation: String,
    val wrongHints: Map<KingdomType, String>
)

data class QuizResult(
    val materialId: Int,
    val score: Int,
    val correctCount: Int,
    val totalCount: Int
) {
    val isPassed: Boolean get() = score >= KKM_PASSING_SCORE
}

data class UserProgressState(
    val username: String = "",
    val isLoggedIn: Boolean = false,
    val quizResults: Map<Int, QuizResult> = emptyMap(),
    val completedMissions: Set<String> = emptySet()
) {
    fun isMaterialUnlocked(materialId: Int): Boolean {
        return when (materialId) {
            1 -> true
            2 -> quizResults[1]?.isPassed == true
            3 -> quizResults[2]?.isPassed == true
            else -> false
        }
    }

    val passedMaterialsCount: Int
        get() = (1..3).count { quizResults[it]?.isPassed == true }

    val unpassedMaterialsCount: Int
        get() = 3 - passedMaterialsCount

    val materialCompletionPercent: Int
        get() = (passedMaterialsCount * 100) / 3

    val completedMissionCount: Int
        get() = completedMissions.size

    val overallCompletionPercent: Int
        get() {
            val totalItems = 8 // 3 materi + 5 mission
            val completedItems = passedMaterialsCount + completedMissions.size
            return (completedItems * 100) / totalItems
        }
}
