package com.example.todo_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.todo_app.ui.screens.TodoListScren
import com.example.todo_app.ui.theme.Todo_AppTheme
import com.example.todo_app.viewmodel.TaskViewModel
import com.example.todo_app.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewmodel : TaskViewModel by viewModels{
        TaskViewModelFactory(application)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Todo_AppTheme {
                TodoListScren(viewmodel)

            }
        }
    }
}