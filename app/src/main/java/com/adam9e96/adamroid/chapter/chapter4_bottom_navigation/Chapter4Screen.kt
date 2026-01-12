package com.adam9e96.adamroid.chapter.chapter4_bottom_navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun Chapter4Screen(navController: NavController) {

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {},
                    label = { Text(("Home")) }
                )
            }
        }
    ) { paddingValues ->
        // Content
        paddingValues.calculateBottomPadding()
    }
}