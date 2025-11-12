package com.quiz.quizzy.ui.quiz.viewmodel

import com.quiz.quizzy.domain.model.Question

data class QuizUiState(
    val isLoading: Boolean = true,
    val questions: List<Question> = emptyList(),
    val index: Int = 0,
    val selectedIndex: Int? = null,
    val reveal: Boolean = false,
    val correctCount: Int = 0,
    val skippedCount: Int = 0,
    val streak: Int = 0,
    val bestStreak: Int = 0,
    val finished: Boolean = false,
    val error: String? = null,
    )
