package com.example.notasapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notasapp.ui.screens.login.LoginScreen
import com.example.notasapp.ui.screens.notes.NotesScreen
import com.example.notasapp.ui.screens.result.ResultScreen
import com.example.notasapp.ui.screens.welcome.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // --- RUTA LOGIN ---
        composable("login") {
            LoginScreen(navController = navController)
        }

        // --- RUTA WELCOME ---
        composable(
            route = "welcome/{name}",
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: "Usuario"
            WelcomeScreen(navController = navController, name = name)
        }

        // --- RUTA NOTES ---
        composable("notes") {
            NotesScreen(navController = navController)
        }

        // --- RUTA RESULT ---
        composable(
            route = "result/{avg}",
            arguments = listOf(navArgument("avg") { type = NavType.FloatType })
        ) { backStackEntry ->
            val avg = backStackEntry.arguments?.getFloat("avg")?.toDouble() ?: 0.0
            ResultScreen(navController = navController, avg = avg)
        }
    }
}