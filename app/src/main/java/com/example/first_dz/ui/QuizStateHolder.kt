package com.example.first_dz.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.first_dz.data.QuizData

class QuizStateHolder {
    var uiState by mutableStateOf(QuizUiState())
        private set

    private val questions = QuizData.questions

    fun startQuiz() {
        uiState = QuizUiState(
            currentScreen = QuizScreen.Question(
                question = questions[0],
                questionNumber = 1,
                totalQuestions = questions.size
            ),
            currentQuestionIndex = 0
        )
    }

    fun selectAnswer(index: Int) {
        uiState = uiState.copy(selectedAnswerIndex = index)
    }

    fun nextQuestion() {
        val currentState = uiState
        val isCorrect = currentState.selectedAnswerIndex == questions[currentState.currentQuestionIndex].correctAnswerIndex
        val newCorrectCount = if (isCorrect) currentState.correctAnswersCount + 1 else currentState.correctAnswersCount
        val nextIndex = currentState.currentQuestionIndex + 1

        if (nextIndex >= questions.size) {
            uiState = QuizUiState(
                currentScreen = QuizScreen.Result(
                    correctAnswers = newCorrectCount,
                    totalQuestions = questions.size
                ),
                correctAnswersCount = newCorrectCount
            )
        } else {
            uiState = QuizUiState(
                currentScreen = QuizScreen.Question(
                    question = questions[nextIndex],
                    questionNumber = nextIndex + 1,
                    totalQuestions = questions.size
                ),
                currentQuestionIndex = nextIndex,
                correctAnswersCount = newCorrectCount
            )
        }
    }

    fun restartQuiz() {
        uiState = QuizUiState()
    }
}

