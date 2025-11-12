package com.quiz.quizzy.ui.quiz

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.quiz.quizzy.R
import com.quiz.quizzy.domain.model.Question
import com.quiz.quizzy.ui.theme.QuizColors

@Composable
fun QuizScreen(
    index: Int,
    total: Int,
    question: Question,
    selectedIndex: Int?,
    reveal: Boolean,
    streak: Int,
    onSelect: (Int) -> Unit,
    onSkip: () -> Unit
) {


    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Black,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp, top = 50.dp)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { change, dragAmount ->
                        if (dragAmount > 30) {
                            onSkip(); change.consume()
                        }
                    }
                },
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            //  Title
            Text(
                text = stringResource(R.string.quiz),
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Medium),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            // Header
            QuizHeader(
                currentIndex = index,
                totalQuestions = total,
                streak = streak
            )

            // Question text
            Text(
                text = question.question,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 8.dp)
            )

            //  Options list
            question.options.forEachIndexed { i, opt ->
                val isCorrect = i == question.answerIndex
                val isSelected = i == selectedIndex

                val border by animateDpAsState(
                    if (reveal && (isCorrect || isSelected)) 2.dp else 1.dp
                )

                // Color logic
                val bg by animateColorAsState(
                    when {
                        reveal && isCorrect -> QuizColors.correct
                        reveal && isSelected && !isCorrect -> QuizColors.wrong
                        !reveal && isSelected -> QuizColors.selected
                        else -> QuizColors.default
                    }
                )

                // Option Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = !reveal) { onSelect(i) },
                    border = BorderStroke(border, Color.DarkGray),
                    colors = CardDefaults.cardColors(containerColor = bg)
                ) {
                    Text(
                        text = opt,
                        color = Color.White,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(Modifier.weight(1f))

            // Skip button (white text)
            Row(
                Modifier.fillMaxWidth().padding(bottom = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onSkip) {
                    Text(stringResource(R.string.skip), color = Color.White)
                }
            }
        }
    }
}

@Composable
fun QuizHeader(
    currentIndex: Int,
    totalQuestions: Int,
    streak: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //  Streak flames
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(5) { index ->
                val filled = index < streak
                Icon(
                    imageVector = Icons.Filled.Whatshot,
                    contentDescription = null,
                    tint = if (filled) Color.Red else Color.Gray,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        //  Streak text
        if (streak >= 3) {
            Text(
                text = stringResource(R.string.questions_streak_achieved, streak),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        //  Question progress
        Text(
            text = stringResource(R.string.question_of, currentIndex + 1, totalQuestions),
            style = MaterialTheme.typography.titleSmall,
            color = Color.White
        )

        //  Progress bar (white track)
        LinearProgressIndicator(
            progress = { (currentIndex + 1).toFloat() / totalQuestions.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            color = Color.White,
            trackColor = Color.DarkGray,
        )
    }
}
