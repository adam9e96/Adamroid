package com.adam9e96.adamroid.chapter.chapter3_list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

// 1. 데이터 클래스를 정의합니다.
data class Person(val name: String, val age: Int)

// 2. 표시할 데이터 목록을 만듭니다.
val personList = listOf(
    Person("홍길동", 20),
    Person("김철수", 31),
    Person("이영희", 25),
    Person("박지성", 40),
    Person("손흥민", 30),
    Person("김연아", 32),
    Person("류현진", 35),
    Person("이상혁", 26),
    Person("김하성", 27),
    Person("최지만", 31)
)

@Composable
fun Chapter3Screen2(navController: NavController) {
    // 3. LazyColumn을 사용하여 리스트를 표시합니다.
    LazyColumn(
        modifier = Modifier.padding(16.dp)
    ) {
        items(personList) { person ->
            PersonCard(person = person)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
    ) {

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
fun PersonCard(person: Person) {
    // 4. Card를 사용하여 각 항목을 카드 형태로 표시합니다.
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "이름: ${person.name}", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "나이: ${person.age}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Chapter3Screen2Preview() {
    AdamroidTheme {
        Chapter3Screen2(
            navController = rememberNavController()
        )
    }
}
