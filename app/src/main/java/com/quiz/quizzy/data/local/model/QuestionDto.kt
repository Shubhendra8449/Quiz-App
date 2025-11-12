package com.quiz.quizzy.data.local.model

import com.quiz.quizzy.domain.model.Question

data class QuestionDto(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctOptionIndex: Int
)

fun QuestionDto.toDomain() = Question(
    id = id,
    question = question,
    options = options,
    answerIndex = correctOptionIndex
)
