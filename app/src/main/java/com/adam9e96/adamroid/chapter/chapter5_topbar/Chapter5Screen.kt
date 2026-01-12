package com.adam9e96.adamroid.chapter.chapter5_topbar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController

// 바텀 네비게이션 아이템을 데이터 클래스로 정의하면 관리가 편합니다.
data class BottomNavItem(val label: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Chapter5Screen(navController: NavController) {
    // 1. 바텀 네비게이션 아이템 리스트 생성
    val items: List<BottomNavItem> = listOf(
        BottomNavItem("홈", Icons.Default.Home),
        BottomNavItem("검색", Icons.Default.Search),
        BottomNavItem("프로필", Icons.Default.AccountCircle)
    )

    // 2. 선택된 아이템의 인덱스를 기억할 상태 변수
    var selectedItemIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("상세 페이지") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "뒤로가기"
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                // 3. 리스트의 각 아이템을 NavigationBarItem으로 만듭니다.
                items.forEachIndexed { index: Int, item: BottomNavItem ->
                    NavigationBarItem(
                        // 현재 아이템의 인덱스와 선택된 인덱스가 같은지 확인
                        selected = selectedItemIndex == index,
                        // 아이템 클릭 시 선택된 인덱스를 현재 인덱스로 변경
                        onClick = { selectedItemIndex = index },
                        label = { Text(item.label) },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        // innerPadding을 줘야 내용이 탑바와 바텀바에 가려지지 않습니다.
        Column(modifier = Modifier.padding(innerPadding)) {
            Text("여기는 '${items[selectedItemIndex].label}' 화면입니다.")
        }
    } // Scaffold의 content 람다 닫는 중괄호
}