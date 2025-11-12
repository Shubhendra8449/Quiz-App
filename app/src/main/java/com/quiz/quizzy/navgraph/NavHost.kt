package com.quiz.quizzy.navgraph

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quiz.quizzy.ui.quiz.routes.QuizRoute
import com.quiz.quizzy.ui.quiz.routes.ResultsRoute
import com.quiz.quizzy.navgraph.Routes.QUIZ_ROUTE
import com.quiz.quizzy.navgraph.Screens.QUIZ_SCREEN
import com.quiz.quizzy.navgraph.Screens.RESULT_SCREEN
import com.quiz.quizzy.navgraph.Screens.SPLASH_SCREEN
import com.quiz.quizzy.ui.quiz.viewmodel.QuizViewModel
import com.quiz.quizzy.ui.splash.SplashScreen

@Composable
fun NavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = SPLASH_SCREEN,
        route = QUIZ_ROUTE
    ) {

        composable(SPLASH_SCREEN) {
            SplashScreen(onTimeout = {
                navController.navigate(QUIZ_SCREEN) {
                    popUpTo(SPLASH_SCREEN) { inclusive = true }
                }
            })
        }
        composable(QUIZ_SCREEN) {
            val parentEntry = remember(navController) {
                navController.getBackStackEntry(QUIZ_ROUTE)
            }
            val vm: QuizViewModel = hiltViewModel(parentEntry)
            QuizRoute(vm = vm, onFinished = { navController.navigate(RESULT_SCREEN) })
        }

        composable(RESULT_SCREEN) {
            val parentEntry = remember(navController) {
                navController.getBackStackEntry(QUIZ_ROUTE)
            }
            val vm: QuizViewModel = hiltViewModel(parentEntry)
            ResultsRoute(vm = vm, onRestart = {
                vm.restart()
                navController.navigate(QUIZ_SCREEN) {
                    popUpTo(QUIZ_ROUTE) { inclusive = true }
                }
            })
        }
    }

}

object Routes {
    const val QUIZ_ROUTE = "quiz_graph"
}

object Screens {
    const val SPLASH_SCREEN = "splash_screen"
    const val QUIZ_SCREEN = "quiz_screen"
    const val RESULT_SCREEN = "result_screen"
}

