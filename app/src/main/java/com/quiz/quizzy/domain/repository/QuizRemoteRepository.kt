package com.quiz.quizzy.domain.repository

import com.quiz.quizzy.domain.model.Question
import kotlinx.coroutines.flow.Flow

interface QuizRemoteRepository {
    suspend fun fetchQuestions(): Flow<Result<List<Question>>>
}