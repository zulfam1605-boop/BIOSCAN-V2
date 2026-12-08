package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.QuizResult
import com.example.model.UserProgressState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.bioScanDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "bioscan_student_progress"
)

class ProgressDataStore(private val context: Context) {

    private object Keys {
        val USERNAME = stringPreferencesKey("username")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val COMPLETED_MISSIONS = stringSetPreferencesKey("completed_missions")

        fun scoreKey(materialId: Int) = intPreferencesKey("material_score_$materialId")
        fun correctKey(materialId: Int) = intPreferencesKey("material_correct_$materialId")
        fun totalKey(materialId: Int) = intPreferencesKey("material_total_$materialId")
    }

    val progressFlow: Flow<UserProgressState> = context.bioScanDataStore.data.map { prefs ->
        val results = mutableMapOf<Int, QuizResult>()
        for (id in 1..3) {
            val score = prefs[Keys.scoreKey(id)]
            val correct = prefs[Keys.correctKey(id)]
            val total = prefs[Keys.totalKey(id)]
            if (score != null && correct != null && total != null) {
                results[id] = QuizResult(
                    materialId = id,
                    score = score,
                    correctCount = correct,
                    totalCount = total
                )
            }
        }
        UserProgressState(
            username = prefs[Keys.USERNAME].orEmpty(),
            isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false,
            quizResults = results,
            completedMissions = prefs[Keys.COMPLETED_MISSIONS] ?: emptySet()
        )
    }

    suspend fun saveLogin(username: String) {
        context.bioScanDataStore.edit { prefs ->
            prefs[Keys.USERNAME] = username.trim()
            prefs[Keys.IS_LOGGED_IN] = true
        }
    }

    suspend fun logout() {
        context.bioScanDataStore.edit { prefs ->
            prefs[Keys.IS_LOGGED_IN] = false
        }
    }

    suspend fun saveQuizResult(result: QuizResult) {
        context.bioScanDataStore.edit { prefs ->
            prefs[Keys.scoreKey(result.materialId)] = result.score
            prefs[Keys.correctKey(result.materialId)] = result.correctCount
            prefs[Keys.totalKey(result.materialId)] = result.totalCount
        }
    }

    suspend fun markMissionCompleted(missionId: String) {
        context.bioScanDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_MISSIONS] ?: emptySet()
            prefs[Keys.COMPLETED_MISSIONS] = current + missionId
        }
    }
}
