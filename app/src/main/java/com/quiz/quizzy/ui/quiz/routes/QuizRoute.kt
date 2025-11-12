package com.quiz.quizzy.ui.quiz.routes

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.quiz.quizzy.ui.quiz.QuizScreen
import com.quiz.quizzy.ui.quiz.viewmodel.QuizViewModel

@Composable
fun QuizRoute(
    vm: QuizViewModel = hiltViewModel(),
    onFinished: () -> Unit
) {
    val state by vm.ui.collectAsState()
    LaunchedEffect(state.finished) { if (state.finished) onFinished() }

    if (state.isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val q = vm.currentQuestion() ?: return

    QuizScreen(
        index = state.index,
        total = state.questions.size,
        question = q,
        selectedIndex = state.selectedIndex,
        reveal = state.reveal,
        streak = state.streak,
        onSelect = vm::selectOption,
        onSkip = vm::skip
    )
}


