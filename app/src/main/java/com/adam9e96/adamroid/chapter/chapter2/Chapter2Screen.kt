package com.adam9e96.adamroid.chapter.chapter2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.navigation.Screen
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

@Composable
fun Chapter2Screen(navController: NavController) {

    // 상태(state)
    var count: Int by remember { mutableIntStateOf(value = 0) }
    var textColor: Color by remember { mutableStateOf(Color.Red) }
    val textFieldState: TextFieldState = rememberTextFieldState(initialText = "")  // 부모에서 상태 관리


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Chapter 2",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "State & Button",
            fontSize = 18.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "카운트: $count",
            fontSize = 22.sp,
            color = textColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        InputText(textFieldState = textFieldState)
        Spacer(modifier = Modifier.height(16.dp))

        // 출력
        Text(
            text = "입력된 텍스트: ${textFieldState.text}",
            fontSize = 22.sp,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(16.dp))


        Button(onClick = {
            count++
            textColor = if (count % 2 == 0) {
                Color.Red
            } else {
                Color.Blue
            }
        }) {
            Text("클릭")
        }
        Button(
            onClick = {
                count = 0
            }

        ) {
            Text("초기화")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("이전 챕터")
        }

        Button(
            onClick = {
                navController.navigate(Screen.Chapter2Exam.route)
            }) {
            Text("Chapter 2_exam로 이동")
        }
    }
}

@Composable
private fun InputText(textFieldState: TextFieldState) {
    TextField(
        label = { Text("Label") },
        state = textFieldState
    )
}


@Preview(showBackground = true)
@Composable
fun Chapter2Preview() {
    AdamroidTheme {
        Chapter2Screen(
            navController = rememberNavController()
        )
    }
}