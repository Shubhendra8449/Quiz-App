package com.quiz.quizzy.ui.quiz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.quiz.quizzy.domain.model.Question
import com.quiz.quizzy.domain.repository.QuizLocalRepository
import com.quiz.quizzy.domain.repository.QuizRemoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.max

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repo: QuizLocalRepository,
    private val service: QuizRemoteRepository
) : ViewModel() {

    private val _ui = MutableStateFlow(QuizUiState())
    val ui: StateFlow<QuizUiState> = _ui

    init { load() }



    private fun load() = viewModelScope.launch {
        val qs = repo.fetchQuestions()
        _ui.update { it.copy(isLoading = false, questions = qs, index = 0) }
    }

    fun selectOption(i: Int) {
        val q = currentQuestion() ?: return
        val correct = (i == q.answerIndex)
        _ui.update {
            val newStreak = if (correct) it.streak + 1 else 0
            val best = max(it.bestStreak, newStreak)
            it.copy(
                selectedIndex = i,
                reveal = true,
                correctCount = if (correct) it.correctCount + 1 else it.correctCount,
                streak = newStreak,
                bestStreak = best
            )
        }
        autoNextAfterDelay()
    }

    fun skip() {
        _ui.update { it.copy(skippedCount = it.skippedCount + 1) }
        goNext(resetStreak = false, preserveCorrect = true)
    }

    private fun autoNextAfterDelay() = viewModelScope.launch {
        delay(2000) // 2 seconds per spec
        goNext(resetStreak = false, preserveCorrect = true)
    }

    private fun goNext(resetStreak: Boolean, preserveCorrect: Boolean) {
        _ui.update { state ->
            val last = state.index >= state.questions.lastIndex
            if (last) state.copy(finished = true, reveal = false, selectedIndex = null)
            else state.copy(
                index = state.index + 1,
                reveal = false,
                selectedIndex = null,
                streak = if (resetStreak) 0 else state.streak
            )
        }
    }

    fun restart() {
        _ui.update {
            it.copy(
                isLoading = false,
                index = 0,
                selectedIndex = null,
                reveal = false,
                correctCount = 0,
                skippedCount = 0,
                streak = 0,
                bestStreak = 0,
                finished = false
            )
        }
    }

    //Fetch questions from api.
    fun fetchQuestionsList() {
        viewModelScope.launch {
            _ui.update { it.copy(isLoading = true) }

            service.fetchQuestions()
                .collect { result ->
                    result.onSuccess { data ->
                        _ui.update {
                            it.copy(
                                isLoading = false,
                                questions = data,
                                error = null
                            )
                        }
                    }.onFailure { error ->
                        _ui.update {
                            it.copy(
                                isLoading = false,
                                error = error.message ?: "Failed to load videos",
                                questions = emptyList()
                            )
                        }
                    }
                }
        }
    }

    fun currentQuestion(): Question? =
        _ui.value.questions.getOrNull(_ui.value.index)
}
