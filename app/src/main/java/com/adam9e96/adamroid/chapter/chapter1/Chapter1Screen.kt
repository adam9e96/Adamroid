package com.adam9e96.adamroid.chapter.chapter1

import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.navigation.Screen
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

/**
 * Chapter 1: 텍스트와 수정자
 * Jetpack Compose의 기본적인 Text와 Modifier 사용
 */
@Composable
fun Chapter1Screen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD7D5D5))
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Chapter 1",
            fontSize = 38.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Text & Modifier 사용",
            fontSize = 18.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(48.dp))
        // Modifier를 사용하여 배경색과 패딩을 적용한 텍스트
        Text(
            text = "Hello World",
            modifier = Modifier
                .background(Color.LightGray)
                .padding(12.dp),
            fontSize = 16.sp,
            color = Color.Blue,
            fontStyle = FontStyle.Italic
        )
        Spacer(modifier = Modifier.height(32.dp))
        TextShadow()
        Spacer(modifier = Modifier.height(16.dp))
        BasicMarqueeSample()
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                navController.navigate(Screen.Home.route)
            }) {
            Text("홈으로 이동")
        }
        Button(
            onClick = {
                navController.navigate(Screen.Chapter2.route)
            }) {
            Text("Chapter 2로 이동")
        }
    }
}

/**
 * 텍스트에 그림자 효과를 적용
 */
@Composable
fun TextShadow() {
    val offset = Offset(5.0f, 10.0f)
    Text(
        text = "Hello world!",
        style = TextStyle(
            fontSize = 24.sp,
            shadow = Shadow(
                color = Color.Blue, offset = offset, blurRadius = 3f
            )
        )
    )
}

/**
 * 텍스트에 마퀴(marquee) 효과를 적용
 * 마퀴 효과는 텍스트가 최대 너비를 초과할 때만 애니메이션
 */
@Composable
fun BasicMarqueeSample() {
    // Marquee는 콘텐츠가 최대 너비에 맞지 않을 때만 애니메이션
    Column(Modifier.width(400.dp)) {
        Text(
            "Learn about why it's great to use Jetpack Compose",
            modifier = Modifier.basicMarquee(),
            fontSize = 50.sp
        )
    }
}

/**
 * Chapter1Screen의 미리보기
 */
@Preview(showBackground = true)
@Composable
fun Chapter1Preview() {
    AdamroidTheme {
        Chapter1Screen(
            navController = rememberNavController()
        )
    }
}
