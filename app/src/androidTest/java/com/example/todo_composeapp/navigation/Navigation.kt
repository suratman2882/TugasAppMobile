package com.example.todo_composeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todo_composeapp.ui.DetailScreen
import com.example.todo_composeapp.ui.HomeScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController,)
        }
        composable("detail/{task}") { backStackEntry ->
            val task = backStackEntry.arguments?.getString("task") ?: ""
            DetailScreen(navController, task)
        }
    }
}
