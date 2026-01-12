package com.adam9e96.adamroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.chapter.chapter1.Chapter1Screen
import com.adam9e96.adamroid.chapter.chapter2.Chapter2Screen
import com.adam9e96.adamroid.chapter.chapter2_exam.Chapter2Exam
import com.adam9e96.adamroid.chapter.chapter3_list.Chapter3Screen
import com.adam9e96.adamroid.chapter.chapter3_list.Chapter3Screen2
import com.adam9e96.adamroid.chapter.chapter3_list.Chapter3Screen3
import com.adam9e96.adamroid.chapter.chapter4_bottom_navigation.BottomNavigationBarEx
import com.adam9e96.adamroid.chapter.chapter4_bottom_navigation.Chapter4Screen
import com.adam9e96.adamroid.chapter.chapter5_viewmodel.Chapter5ExamMain
import com.adam9e96.adamroid.chapter.chapter5_topbar.Chapter5Screen
import com.adam9e96.adamroid.home.HomeScreen

/**
 * 앱의 전체 Navigation Graph를 정의하는 Composable
 *
 * NavHost 내부에서 각 화면(destination)을 정의하고,
 * 화면 간 이동을 관리
 */
@Composable
fun NavGraph() {
    // NavController 생성 - 화면 전환을 담당하는 컨트롤러
    val navController: NavHostController = rememberNavController()

    // NavHost: Navigation의 컨테이너
    // - navController: 화면 전환을 제어하는 컨트롤러
    // - startDestination: 앱 시작 시 첫 화면
    // NavHost: Navigation의 컨테이너
    // - navController: 화면 전환을 제어하는 컨트롤러
    // - startDestination: 앱 시작 시 첫 화면
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route // 시작 화면 경로
    ) {
        // 각 화면을 composable 블록으로 정의
        // 홈 화면
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        // Chapter 1: Compose 기초
        composable(Screen.Chapter1.route) {
            Chapter1Screen(navController = navController)
        }

        // Chapter 2: State & Button
        composable(Screen.Chapter2.route) {
            Chapter2Screen(navController = navController)
        }

        // Chapter 2-exam : t1odo 만들기 시험
        composable(Screen.Chapter2Exam.route) {
            Chapter2Exam(navController = navController)
        }

        // Chapter 3: List
        composable(Screen.Chapter3.route) {
            Chapter3Screen(navController = navController)
        }

        // Chapter 3-2: List
        composable(Screen.Chapter3_2.route) {
            Chapter3Screen2(navController = navController)
        }

        // Chapter 3-3: Navigation
        composable(Screen.Chapter3_3.route) {
            Chapter3Screen3(navController = navController)
        }
        // Chapter 4 : BottomNavigation
        composable(Screen.Chapter4.route) {
            Chapter4Screen(navController = navController)
        }
        // Chapter 4-2 : BottomNavigationEx
        composable(Screen.Chapter4BottomNavigation.route) {
            BottomNavigationBarEx()
        }

        // Chapter 5 : TopBar
        composable(Screen.Chapter5.route) {
            Chapter5Screen(navController = navController)
        }

        // Chapter 5Exam
        composable(Screen.Chapter5Exam.route) {
            Chapter5ExamMain(navController = navController)
        }
    }
}
