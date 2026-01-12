package com.adam9e96.adamroid.navigation

/**
 * Navigation 경로를 관리하는 sealed class
 *
 * 장점:
 * - 타입 안정성 (Type Safety)
 * - 자동완성 지원
 * - 오타 방지
 * - 경로 변경 시 한 곳만 수정
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Chapter1 : Screen("chapter1")
    object Chapter2 : Screen("chapter2")
    object Chapter2Exam : Screen("chapter2_exam")
    object Chapter3 : Screen("chapter3")
    object Chapter3_2 : Screen("chapter3-2")
    object Chapter3_3 : Screen("chapter3-3")
    object Chapter4 : Screen("chapter4")
    object Chapter4BottomNavigation : Screen("chapter4_bottom_navigation")
    object Chapter5 : Screen("chapter5_topbar")

    object Chapter5Exam : Screen("chapter5_exam")




}