package com.example.lab11

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun NavGraph(
    navController: NavHostController,
    sharedViewModel: StudentViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(navController, sharedViewModel)
        }
        composable(route = Screen.Insert.route) {
            InsertScreen(navController, sharedViewModel)
        }
        composable(
            route = Screen.Edit.route + "/{studentId}",
            arguments = listOf(navArgument("studentId") { type = NavType.StringType })
        ) {
            EditScreen(navController, sharedViewModel)
        }
    }
}
