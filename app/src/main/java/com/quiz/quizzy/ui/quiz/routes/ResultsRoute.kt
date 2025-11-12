package com.quiz.quizzy.ui.quiz.routes

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.quiz.quizzy.ui.quiz.viewmodel.QuizViewModel
import com.quiz.quizzy.ui.quiz.ResultsScreen

@Composable
fun ResultsRoute(
    vm: QuizViewModel,
    onRestart: () -> Unit
) {
    val s by vm.ui.collectAsState()
    ResultsScreen(
        correct = s.correctCount,
        total = s.questions.size,
        bestStreak = s.bestStreak,
        onRestart = {
            vm.restart()
            onRestart()
        }
    )
}
