package com.adam9e96.adamroid.chapter.chapter5_viewmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold // 1. Scaffold import 추가
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf // 2. mutableIntStateOf import 추가
import androidx.compose.runtime.remember // 2. remember import 추가
import androidx.compose.runtime.setValue // 2. setValue import 추가
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// ViewModel 클래스 정의
class Chapter5ExamViewModel : ViewModel() {
    // UI가 관찰할 상태를 StateFlow로 노출
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    // 상태를 변경하는 로직 (이벤트)
    fun incrementCount() {
        _count.update { it + 1 }
    }
}

@Composable
fun Chapter5ExamMain(
    navController: NavController,
    viewModel: Chapter5ExamViewModel = viewModel()
) {
    // viewModel의 StateFlow를 State로 변환하여 구독
    val count by viewModel.count.collectAsStateWithLifecycle()

    // 바텀 네비게이션의 선택된 탭 상태를 관리
    var selectedTab by remember { mutableIntStateOf(0) }

    // 3. Scaffold로 전체 화면 구조를 감싸줍니다.
    Scaffold(
        bottomBar = {
            // bottomBar 파라미터에 BottomNavigationBar를 전달합니다.
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { newTabIndex -> selectedTab = newTabIndex }
            )
        }
    ) { innerPadding -> // 4. Scaffold가 제공하는 padding 값을 콘텐츠에 적용합니다.
        Column(
            modifier = Modifier
                .padding(innerPadding) // 콘텐츠가 바텀바에 가려지지 않도록 패딩 적용
                .padding(24.dp)
        ) {
            Text(
                text = "Chapter 5 - ViewModel 사용ㅇ",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            CountCard(count = count)

            Button(
                onClick = { viewModel.incrementCount() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text(text = "증가 (현재: $count)")
            }
        }
    }
}

@Composable
fun CountCard(count: Int) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "카운트",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun BottomNavigationBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Home, contentDescription = "홈") },
            label = { Text("홈") },
            selected = selectedTab == 0,
            onClick = { onTabSelected(0) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Person, contentDescription = "프로필") },
            label = { Text("프로필") },
            selected = selectedTab == 1,
            onClick = { onTabSelected(1) }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Settings, contentDescription = "설정") },
            label = { Text("설정") },
            selected = selectedTab == 2,
            onClick = { onTabSelected(2) }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CountCardPreview() {
    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            CountCard(count = 42)
        }
    }
}
