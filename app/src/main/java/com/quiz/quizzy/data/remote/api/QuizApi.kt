package com.quiz.quizzy.data.remote.api

import com.quiz.quizzy.domain.model.Question
import retrofit2.Response
import retrofit2.http.GET

interface QuizApi {

    @GET("EndPoint")
    suspend fun getQuestions(): Response<List<Question>>
}
