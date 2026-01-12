package com.adam9e96.adamroid.chapter.chapter3_list

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

@Composable
fun Chapter3Screen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        LazyColumnExample(modifier = Modifier.weight(1f))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("이전 챕터")
        }

        Button(
            onClick = {
                navController.navigate("chapter3-2")
            }) {
            Text("Chapter 3-2로 이동")
        }
    }
}


@Composable
fun LazyColumnExample(modifier: Modifier = Modifier) {
    val items: List<String> = listOf(
        "사과",
        "바나나",
        "딸기",
        "포도",
        "수박",
        "박수",
        "산딸기",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과",
        "사과"
    )

    LazyColumn(modifier = modifier) {
        items(items) { fruit: String ->
            Text(
                text = fruit,
                modifier = Modifier.border(1.dp, Color.Black)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Chapter3ScreenPreview() {
    AdamroidTheme {
        Chapter3Screen(
            navController = rememberNavController()
        )
    }
}
