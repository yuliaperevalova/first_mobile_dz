package com.example.first_dz.ui

import com.example.first_dz.data.Question

sealed class QuizScreen {
    object Welcome : QuizScreen()
    data class Question(val question: com.example.first_dz.data.Question, val questionNumber: Int, val totalQuestions: Int) : QuizScreen()
    data class Result(val correctAnswers: Int, val totalQuestions: Int) : QuizScreen()
}

data class QuizUiState(
    val currentScreen: QuizScreen = QuizScreen.Welcome,
    val currentQuestionIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val correctAnswersCount: Int = 0
)

