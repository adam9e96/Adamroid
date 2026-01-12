package com.adam9e96.adamroid.chapter.chapter4_bottom_navigation

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

/**
 * 바텀 네비게이션 각 아이템에 대한 정보를 담는 enum class
 */
enum class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME("home", "홈", Icons.Default.Home),
    SEARCH("search", "검색", Icons.Default.Search),
    PROFILE("profile", "프로필", Icons.Default.Person)
}

/**
 * 메인 화면. Scaffold와 BottomNavigationBar를 포함.
 */
@Composable
fun BottomNavigationBarEx(modifier: Modifier = Modifier) {
    val navController: NavHostController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute: String? = navBackStackEntry?.destination?.route

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                BottomNavItem.entries.forEach { item: BottomNavItem ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                // 백스택에 동일한 화면이 쌓이는 것을 방지
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        // NavHost를 정의하고, 각 네비게이션 아이템에 대한 화면을 연결
        BottomNavGraph(
            navController = navController,
            modifier = Modifier
                .padding(innerPadding)
                .border(4.dp, Color.Red) // 🔴 NavHost 전체 영역 표시
        )
    }
}

/**
 * NavHost를 정의하고, 각 네비게이션 아이템에 대한 화면을 연결
 */
@Composable
fun BottomNavGraph(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.HOME.route,
        modifier = modifier
    ) {
        composable(BottomNavItem.HOME.route) {
            // 각 화면에 표시될 내용
            ScreenContent(
                name = "홈",
                borderColor = Color.Blue,// 🔵 홈 화면
                Modifier.padding(16.dp)
            )
        }
        composable(BottomNavItem.SEARCH.route) {
            ScreenContent(
                name = "검색",
                borderColor = Color.Green, // 🟢 검색 화면
                Modifier.padding(16.dp)
            )
        }
        composable(BottomNavItem.PROFILE.route) {
            ScreenContent(
                name = "프로필",
                borderColor = Color.Magenta, // 🟣 프로필 화면
                Modifier.padding(16.dp)
            )
        }
    }
}

/**
 * 화면에 표시될 간단한 컨텐츠 Composable
 */
@Composable
fun ScreenContent(
    name: String,
    borderColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .border(5.dp, borderColor) // 각 화면 영역 표시
            .padding(16.dp), // border 안쪽 여백
        contentAlignment = Alignment.Center,
    ) {
        Text(text = "$name 화면")
    }
}


@Preview(showBackground = true)
@Composable
fun BottomNavigationBarExPreview() {
    BottomNavigationBarEx()
}