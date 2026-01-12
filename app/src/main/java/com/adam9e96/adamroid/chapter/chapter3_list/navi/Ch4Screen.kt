package com.adam9e96.adamroid.chapter.chapter3_list.navi

// Screen Routes 정의
sealed class Ch4Screen(val route: String) {
    object Home : Ch4Screen("home")
    object Detail : Ch4Screen("detail/{itemId}") {
        fun createRoute(itemId: String) = "detail/$itemId"
    }
    object Setting : Ch4Screen("setting")
}