package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BioScanRepository
import com.example.data.ProgressDataStore
import com.example.model.KingdomType
import com.example.model.QuizResult
import com.example.model.UserProgressState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class LoginUiState(
    val usernameInput: String = "",
    val passwordInput: String = "",
    val errorMessage: String? = null
)

data class QuizSessionState(
    val materialId: Int = 1,
    val currentQuestionIndex: Int = 0,
    val selectedAnswers: Map<Int, Int> = emptyMap(), // questionIndex -> optionIndex
    val showSubmitConfirmDialog: Boolean = false,
    val lastSubmittedResult: QuizResult? = null
)

sealed interface MissionCheckFeedback {
    data object None : MissionCheckFeedback
    data class Correct(val explanation: String) : MissionCheckFeedback
    data class Wrong(val hint: String) : MissionCheckFeedback
}

data class MissionSessionState(
    val missionId: String = "mission_plantae",
    val selectedKingdom: KingdomType? = null,
    val feedback: MissionCheckFeedback = MissionCheckFeedback.None
)

class BioScanViewModel(application: Application) : AndroidViewModel(application) {

    private val progressDataStore = ProgressDataStore(application.applicationContext)

    val progressState: StateFlow<UserProgressState> = progressDataStore.progressFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserProgressState()
        )

    val isDataLoaded: StateFlow<Boolean> = progressDataStore.progressFlow
        .map { true }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    private val _loginState = MutableStateFlow(LoginUiState())
    val loginState: StateFlow<LoginUiState> = _loginState.asStateFlow()

    private val _quizSession = MutableStateFlow(QuizSessionState())
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    private val _missionSession = MutableStateFlow(MissionSessionState())
    val missionSession: StateFlow<MissionSessionState> = _missionSession.asStateFlow()

    fun updateUsername(value: String) {
        _loginState.value = _loginState.value.copy(usernameInput = value, errorMessage = null)
    }

    fun updatePassword(value: String) {
        _loginState.value = _loginState.value.copy(passwordInput = value, errorMessage = null)
    }

    fun submitLogin(onSuccess: () -> Unit) {
        val current = _loginState.value
        val cleanUser = current.usernameInput.trim()
        val cleanPass = current.passwordInput.trim()
        if (cleanUser.isEmpty() || cleanPass.isEmpty()) {
            _loginState.value = current.copy(
                errorMessage = when {
                    cleanUser.isEmpty() && cleanPass.isEmpty() ->
                        "Username dan password tidak boleh kosong!"
                    cleanUser.isEmpty() ->
                        "Username harus diisi terlebih dahulu!"
                    else ->
                        "Password harus diisi terlebih dahulu!"
                }
            )
            return
        }
        viewModelScope.launch {
            progressDataStore.saveLogin(cleanUser)
            _loginState.value = LoginUiState()
            onSuccess()
        }
    }

    fun logout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            progressDataStore.logout()
            onLoggedOut()
        }
    }

    fun startQuiz(materialId: Int) {
        _quizSession.value = QuizSessionState(
            materialId = materialId,
            currentQuestionIndex = 0,
            selectedAnswers = emptyMap(),
            showSubmitConfirmDialog = false,
            lastSubmittedResult = null
        )
    }

    fun selectQuizOption(questionIndex: Int, optionIndex: Int) {
        val current = _quizSession.value
        val updated = current.selectedAnswers.toMutableMap()
        updated[questionIndex] = optionIndex
        _quizSession.value = current.copy(selectedAnswers = updated)
    }

    fun goToPreviousQuestion() {
        val current = _quizSession.value
        if (current.currentQuestionIndex > 0) {
            _quizSession.value = current.copy(currentQuestionIndex = current.currentQuestionIndex - 1)
        }
    }

    fun goToNextQuestion() {
        val current = _quizSession.value
        val total = BioScanRepository.getMaterialById(current.materialId).quiz.size
        if (current.currentQuestionIndex < total - 1) {
            _quizSession.value = current.copy(currentQuestionIndex = current.currentQuestionIndex + 1)
        }
    }

    fun requestSubmitConfirmation(show: Boolean) {
        _quizSession.value = _quizSession.value.copy(showSubmitConfirmDialog = show)
    }

    fun submitQuiz(onFinished: (Int) -> Unit) {
        val current = _quizSession.value
        val material = BioScanRepository.getMaterialById(current.materialId)
        val totalCount = material.quiz.size
        var correctCount = 0
        material.quiz.forEachIndexed { index, q ->
            if (current.selectedAnswers[index] == q.correctIndex) {
                correctCount++
            }
        }
        val score = if (totalCount > 0) (correctCount * 100) / totalCount else 0
        val result = QuizResult(
            materialId = material.id,
            score = score,
            correctCount = correctCount,
            totalCount = totalCount
        )
        _quizSession.value = current.copy(
            showSubmitConfirmDialog = false,
            lastSubmittedResult = result
        )
        viewModelScope.launch {
            progressDataStore.saveQuizResult(result)
            onFinished(material.id)
        }
    }

    fun startMission(missionId: String) {
        _missionSession.value = MissionSessionState(
            missionId = missionId,
            selectedKingdom = null,
            feedback = MissionCheckFeedback.None
        )
    }

    fun selectMissionKingdom(kingdom: KingdomType) {
        _missionSession.value = _missionSession.value.copy(
            selectedKingdom = kingdom,
            feedback = MissionCheckFeedback.None
        )
    }

    fun checkMissionAnswer() {
        val current = _missionSession.value
        val chosen = current.selectedKingdom ?: return
        val mission = BioScanRepository.getMissionById(current.missionId)
        if (chosen == mission.kingdom) {
            _missionSession.value = current.copy(
                feedback = MissionCheckFeedback.Correct(mission.successExplanation)
            )
            viewModelScope.launch {
                progressDataStore.markMissionCompleted(mission.id)
            }
        } else {
            val hint = mission.wrongHints[chosen]
                ?: "Perhatikan lagi ciri-ciri organisme yang diamati pada tahap sebelumnya."
            _missionSession.value = current.copy(
                feedback = MissionCheckFeedback.Wrong(hint)
            )
        }
    }

    fun retryMissionIdentification() {
        _missionSession.value = _missionSession.value.copy(
            selectedKingdom = null,
            feedback = MissionCheckFeedback.None
        )
    }
}
