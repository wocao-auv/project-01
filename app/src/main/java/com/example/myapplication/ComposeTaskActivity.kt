package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class CourseTask(
    val id: Int,
    val title: String,
    val done: Boolean = false
)

class ComposeTaskActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFFD32F2F),
                    background = Color(0xFFF5F5F5),
                    surface = Color.White
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CourseTaskScreen()
                }
            }
        }
    }
}

@Composable
private fun CourseTaskScreen() {
    val tasks = remember {
        mutableStateListOf(
            CourseTask(1, "学习 Column 和 Row", done = true),
            CourseTask(2, "学习状态管理"),
            CourseTask(3, "完成 Compose 实验")
        )
    }
    var newTask by remember { mutableStateOf("") }
    val completedCount = tasks.count { it.done }

    Column(modifier = Modifier.padding(20.dp)) {
        Text(
            text = "课程学习任务",
            color = Color(0xFFD32F2F),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = newTask,
                onValueChange = { newTask = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("请输入学习任务") },
                singleLine = true
            )
            Button(
                onClick = {
                    val title = newTask.trim()
                    if (title.isNotEmpty()) {
                        val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                        tasks.add(CourseTask(nextId, title))
                        newTask = ""
                    }
                },
                enabled = newTask.isNotBlank(),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("添加")
            }
        }

        Text(
            text = "已完成：$completedCount / ${tasks.size}",
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
            color = Color.Gray
        )

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(items = tasks, key = { it.id }) { task ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = task.done,
                        onCheckedChange = { checked ->
                            val index = tasks.indexOfFirst { it.id == task.id }
                            tasks[index] = tasks[index].copy(done = checked)
                        }
                    )
                    Text(
                        text = task.title,
                        modifier = Modifier.weight(1f),
                        color = if (task.done) Color.Gray else Color(0xFF222222),
                        textDecoration = if (task.done) TextDecoration.LineThrough else TextDecoration.None
                    )
                    Text(
                        text = "删除",
                        color = Color(0xFFD32F2F),
                        modifier = Modifier
                            .clickable { tasks.removeAll { it.id == task.id } }
                            .padding(8.dp)
                    )
                }
                HorizontalDivider(color = Color(0xFFE0E0E0))
            }
        }
    }
}
