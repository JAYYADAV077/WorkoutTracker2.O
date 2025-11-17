package com.example.workouttracker.ui.components


import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.workouttracker.R
import com.example.workouttracker.ui.Navigation.Screen
import com.example.workouttracker.ui.theme.MyBlue
import com.example.workouttracker.ui.theme.MyGrey

@Composable
fun BottomNavBar(navController: NavController) {

    NavigationBar(
        containerColor = MyGrey,
        contentColor = Color.White,
        modifier = Modifier.height(90.dp)
    ) {
        val items = listOf(
            Screen.Home to ImageVector.vectorResource(R.drawable.home),
            Screen.Workout to ImageVector.vectorResource(R.drawable.exercise_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
        )

        items.forEach { (screen, icon) ->

            val selected = navController.currentBackStackEntryAsState().value?.destination?.route == screen.route

            NavigationBarItem(
                selected =  selected,
                onClick = {
                    navController.navigate(screen.route){
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        icon, contentDescription = screen.title,
                        tint = if (selected) MyBlue else Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                },
                label = {
                    Text(
                        screen.title,
                        color = if (selected) MyBlue else Color.White
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Blue,
                    unselectedIconColor = Color.White,
                    selectedTextColor = Color.Blue,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.Transparent    // Remove background animation
                )
            )
        }
    }
}
