package com.quiz.quizzy.ui.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quiz.quizzy.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {


    // Delay for 3 seconds then navigate
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    // Full black background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = stringResource(R.string.loading_quiz),
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall.copy(fontSize = 22.sp)
            )

            // Animated loader
            DotsLoader()
        }
    }
}

@Composable
fun DotsLoader() {
    val dotCount = 3
    val infiniteTransition = rememberInfiniteTransition(label = "dots")

    val animatedValues = List(dotCount) { index ->
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 600, delayMillis = index * 200),
                repeatMode = RepeatMode.Restart
            ),
            label = stringResource(R.string.dot, index)
        )
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        animatedValues.forEach { anim ->
            val scale = if (anim.value < 0.5f) 1f else 0.4f
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .scale(scale)
                    .background(Color.White, CircleShape)
            )
        }
    }
}
