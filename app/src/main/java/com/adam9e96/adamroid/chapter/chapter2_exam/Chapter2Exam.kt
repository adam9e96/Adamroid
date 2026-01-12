package com.adam9e96.adamroid.chapter.chapter2_exam

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.adam9e96.adamroid.navigation.Screen
import com.adam9e96.adamroid.ui.theme.AdamroidTheme

data class TodoItem(
    val id: Int,
    val text: String,
    val isCompleted: Boolean
)


// 1Todo List 앱 만들기 - 완벽 가이드
@Composable
fun Chapter2Exam(navController: NavController) {

    // TextField 입력값 관리
    var inputText: String by remember { mutableStateOf(value = "") }

    // T1odo 리스트 상태
    // val todoList: MutableList<String> = remember { mutableStateListOf() }
    val todoList: MutableList<TodoItem> = remember { mutableStateListOf() }
    var nextId by remember { mutableIntStateOf(1) } // index 1번 부터 시작

    // 수정 관련 상태
    var editingId by remember { mutableStateOf<Int?>(null) }
    var editingText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Chapter 2_exam",
            fontSize = 28.sp
        )
        Spacer(modifier = Modifier.padding(10.dp))
        Text(
            text = "todo 만들기 시험",
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.padding(10.dp))
        TextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("추가할 할일") },
            placeholder = { Text("할일을 입력하세요") }
        )
        Spacer(modifier = Modifier.padding(8.dp))
        AddIconButton(
            onClick = {
                if (inputText.isNotBlank()) {
                    todoList.add(
                        TodoItem(
                            id = nextId++,
                            text = inputText,
                            isCompleted = false
                        )

                    )
                    inputText = "" // 입력창 초기화
                }
            }
        )
        Spacer(modifier = Modifier.padding(16.dp))

//        todoList.forEach { todo ->
//            Text("- $todo")
//            Spacer(modifier = Modifier.padding(4.dp))
//        }
        // 각 항목이 Row로 가로 배치
        todoList.forEachIndexed { index: Int, todo: TodoItem ->
            TodoItemRow(
                todo = todo,
                isEditing = editingId == todo.id,  // 수정 중인지 확인
                editingText = editingText,
                onEditingTextChange = { editingText = it },
                onCheckedChange = { newValue: Boolean ->
                    todoList[index] = todo.copy(isCompleted = newValue)
                },
                onDelete = {
                    todoList.removeAt(index)
                },
                onEdit = {  // 수정 버튼 클릭
                    editingId = todo.id
                    editingText = todo.text
                },
                onSaveEdit = {  // 완료 버튼 클릭
                    if (editingText.isNotBlank()) {
                        todoList[index] = todo.copy(text = editingText)
                    }
                    editingId = null
                    editingText = ""
                },
                onCancelEdit = {  // 소 버튼 클릭
                    editingId = null
                    editingText = ""
                }
            )
            Spacer(modifier = Modifier.padding(4.dp))
        }

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("이전 챕터")
        }

        Button(
            onClick = {
                navController.navigate(Screen.Chapter3.route)
            }) {
            Text("Chapter3 이동")
        }
    }
}

@Composable
private fun AddButton(onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Text("할일추가")
    }
}

@Composable
fun AddIconButton(onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Icon(
            imageVector = Icons.Filled.Add, // Use a Material icon
            contentDescription = "추가" // Content description for accessibility
        )
        Spacer(modifier = Modifier.width(8.dp)) // Add space between icon and text
        Text(text = "Add Item")
    }
}


@Composable
private fun TodoItemRow(
    todo: TodoItem,
    isEditing: Boolean,  // 현재 수정 중인지
    editingText: String,
    onEditingTextChange: (String) -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onSaveEdit: () -> Unit,
    onCancelEdit: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.Gray,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isEditing) {
            // 수정 모드 UI
            Column(modifier = Modifier.weight(1f)) {
                TextField(
                    value = editingText,
                    onValueChange = onEditingTextChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("수정") }
                )

                Spacer(modifier = Modifier.padding(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = onCancelEdit) {
                        Text("취소")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = onSaveEdit) {
                        Text("완료")
                    }
                }
            }
        } else {
            // 체크박스
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = onCheckedChange  // 그대로 전달
            )

            // 할일 텍스트 (완료시 취소선)
            Text(
                text = todo.text,
                modifier = Modifier.weight(1f),
                textDecoration = if (todo.isCompleted) {
                    TextDecoration.LineThrough
                } else {
                    TextDecoration.None
                },
                color = if (todo.isCompleted) {
                    Color.Gray
                } else {
                    Color.Black
                }
            )

            // 삭제 버튼
            Button(onClick = onDelete) {
                Text("삭제", fontSize = 20.sp)
            }
            // 수정 버튼
            Button(onClick = onEdit) {
                Text("수정", fontSize = 20.sp)
            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun Chapter2ExamPreview() {
    AdamroidTheme {
        Chapter2Exam(
            navController = rememberNavController()
        )
    }
}