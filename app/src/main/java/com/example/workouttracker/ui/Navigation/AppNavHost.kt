package com.example.workouttracker.ui.Navigation



import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.workouttracker.ui.components.BottomNavBar
import com.example.workouttracker.ui.screen.home.HomeScreenTop
import com.example.workouttracker.ui.screen.logworkout.LogWorkout
import com.example.workouttracker.ui.screen.workout.WorkoutScreenTop


sealed class Screen(val route: String, val title: String,) {
    object Home : Screen("home", "Home")
    object Workout : Screen("workout", "Workout")
}



@Composable
fun AppNavHost(navController: NavHostController) {

    Scaffold(
        contentWindowInsets = WindowInsets(0),
                bottomBar = { BottomNavBar(navController) }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {

            composable(Screen.Home.route) {
                HomeScreenTop()
            }

            composable(Screen.Workout.route) {
                WorkoutScreenTop(navController = navController)
            }

            composable("logworkout") {
                LogWorkout()
            }
        }
    }
}
