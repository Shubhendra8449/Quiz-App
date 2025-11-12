package com.quiz.quizzy.data.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.quiz.quizzy.data.local.model.QuestionDto
import com.quiz.quizzy.data.local.model.toDomain
import com.quiz.quizzy.domain.model.Question
import com.quiz.quizzy.domain.repository.QuizLocalRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class QuizLocalRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gson: Gson
) : QuizLocalRepository {

    override suspend fun fetchQuestions(): List<Question> {

        // Read JSON from assets
        val json = context.assets.open("questions.json")
            .bufferedReader()
            .use { it.readText() }

        // Convert JSON → List<QuestionDto>
        val listType = object : TypeToken<List<QuestionDto>>() {}.type
        val dtoList: List<QuestionDto> = gson.fromJson(json, listType)

        // Convert DTO → Domain
        return dtoList.map { it.toDomain() }
    }
}
