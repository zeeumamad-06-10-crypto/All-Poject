package com.example.newpdf

import BookListScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.BOOK_LIST
    ) {
        composable(Routes.BOOK_LIST) {
            BookListScreen(navController)
        }

        composable(
            route = "${Routes.BOOK_READER}/{fileName}",
            arguments = listOf(navArgument("fileName") {
                type = NavType.StringType
            })
        ) {
            val fileName = it.arguments?.getString("fileName") ?: ""
            BookReaderScreen(fileName)
        }
    }
}
