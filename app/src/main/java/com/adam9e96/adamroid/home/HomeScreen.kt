package com.adam9e96.adamroid.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.adam9e96.adamroid.navigation.Screen

/**
 * 심플한 홈 화면
 */
@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 헤더
        Text(
            text = "Adamroid",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 32.dp)
        )

        Text(
            text = "안드로이드 공부",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Chapter 버튼들
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                ChapterButton(
                    text = "Chapter 1: Compose 기초",
                    onClick = { navController.navigate(Screen.Chapter1.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 2: State & Button",
                    onClick = { navController.navigate(Screen.Chapter2.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 2-exam: t1odo 만들기 시험",
                    onClick = { navController.navigate(Screen.Chapter2Exam.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 3: List",
                    onClick = { navController.navigate(Screen.Chapter3.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 3-2: List",
                    onClick = { navController.navigate(Screen.Chapter3_2.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 3-3: Navigation",
                    onClick = { navController.navigate(Screen.Chapter3_3.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 4: BottomNavigation",
                    onClick = { navController.navigate(Screen.Chapter4.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 4-2: 바텀 네비게이션 예제",
                    onClick = { navController.navigate(Screen.Chapter4BottomNavigation.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 5: TopBar",
                    onClick = { navController.navigate(Screen.Chapter5.route) }
                )
            }
            item {
                ChapterButton(
                    text = "Chapter 5Exam",
                    onClick = { navController.navigate(Screen.Chapter5Exam.route) }
                )
            }
        }
    }
}

@Composable
private fun ChapterButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}