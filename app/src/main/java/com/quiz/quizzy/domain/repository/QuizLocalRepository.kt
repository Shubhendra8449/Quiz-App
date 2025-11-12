package com.quiz.quizzy.domain.repository

import com.quiz.quizzy.domain.model.Question

interface QuizLocalRepository {
    suspend fun fetchQuestions(): List<Question>
}