package com.quiz.quizzy.data.repository

import com.quiz.quizzy.data.remote.api.QuizApi
import com.quiz.quizzy.data.remote.utils.HandleResponse
import com.quiz.quizzy.domain.model.Question
import com.quiz.quizzy.domain.repository.QuizRemoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class QuizRemoteRepositoryImpl @Inject constructor(
    private val api: QuizApi,
    private val handler: HandleResponse
) : QuizRemoteRepository {

    override suspend fun fetchQuestions(): Flow<Result<List<Question>>> = flow {

        try {
            val response = api.getQuestions()
            val result = handler.handleResponse(response) { it }
            emit(result)
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

}
