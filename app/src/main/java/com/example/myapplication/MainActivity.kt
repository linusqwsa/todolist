package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

data class Task(val id: Int, val title: String, val isDone: Boolean = false)

class TaskViewModel: ViewModel(){
    val tasks = mutableStateListOf<Task>()
    var nextId = 1

    fun addTask(title:String) {
        val clean = title.trim()

        val task = Task(
            id = nextId++,
            title = clean
        )
        tasks.add(task)
    }
    fun deleteTask(id: Int) {
        tasks.removeAll{ it.id == id }
    }
    fun toggleTask(id: Int) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            val task = tasks[index]
            tasks[index] = task.copy(isDone = !task.isDone)
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Todo(TaskViewModel())
            }
        }
    }
}
@Preview(showBackground=true)
@Composable
fun Prvw(){
    Todo(TaskViewModel())
}
@Composable
fun Todo(viewModel: TaskViewModel) {
    var text by remember { mutableStateOf("") }

    Column {
        Text(text = "Список дел")
        TextField(
            value = text,
            onValueChange = { text = it }
        )
        Button(
            onClick = {
                viewModel.addTask(text)
                text = ""
            },
            enabled = text.isNotBlank()
        ) {
            Text("Добавить")
        }
        LazyColumn {
            items(items =viewModel.tasks, key = {it.id}) { task ->
                Row(){
                    Checkbox(checked=task.isDone,onCheckedChange = {viewModel.toggleTask(task.id)})
                    Text(text = task.title)
                    Button(onClick = { viewModel.deleteTask(task.id) }) {
                        Text("Удалить")
                    }
                }
            }
        }
        if (viewModel.tasks.isEmpty()){
            Text(
                text="задач пока нет"
            )
        }
    }
}



