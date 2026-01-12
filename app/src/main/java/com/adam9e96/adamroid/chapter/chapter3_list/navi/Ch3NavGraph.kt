package com.adam9e96.adamroid.chapter.chapter3_list.navi

import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.adam9e96.adamroid.chapter.chapter4_bottom_navigation.Chapter4Screen
import com.adam9e96.adamroid.navigation.Screen

@Composable
fun Ch3NavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Ch4Screen.Home.route
    ) {
        composable(Ch4Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(
            route = Ch4Screen.Detail.route,
            arguments = listOf(
                navArgument("itemId") { type = NavType.StringType }
            )
        ) { backStackEntry: NavBackStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId") ?: ""
            DetailScreen(
                itemId = itemId,
                navController = navController
            )
        }
        composable(Ch4Screen.Setting.route) {
            SettingScreen(navController = navController)
        }
        composable(Screen.Chapter4.route){
            Chapter4Screen(navController = navController)
        }

    }
}