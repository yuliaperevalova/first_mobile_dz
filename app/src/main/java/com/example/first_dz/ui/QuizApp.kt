package com.example.first_dz.ui

import androidx.compose.runtime.Composable
import com.example.first_dz.ui.screens.QuestionScreen
import com.example.first_dz.ui.screens.ResultScreen
import com.example.first_dz.ui.screens.WelcomeScreen

@Composable
fun QuizApp(stateHolder: QuizStateHolder) {
    when (val screen = stateHolder.uiState.currentScreen) {
        is QuizScreen.Welcome -> WelcomeScreen(
            onStartClick = { stateHolder.startQuiz() }
        )
        is QuizScreen.Question -> QuestionScreen(
            question = screen.question,
            questionNumber = screen.questionNumber,
            totalQuestions = screen.totalQuestions,
            selectedAnswerIndex = stateHolder.uiState.selectedAnswerIndex,
            onAnswerSelected = { index -> stateHolder.selectAnswer(index) },
            onNextClick = { stateHolder.nextQuestion() }
        )
        is QuizScreen.Result -> ResultScreen(
            correctAnswers = screen.correctAnswers,
            totalQuestions = screen.totalQuestions,
            onRestartClick = { stateHolder.restartQuiz() }
        )
    }
}

