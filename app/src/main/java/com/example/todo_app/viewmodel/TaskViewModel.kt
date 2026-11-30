package com.example.todo_app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo_app.data.RoomDatabase.TaskDatabase
import com.example.todo_app.data.RoomDatabase.TaskItem
import com.example.todo_app.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = TaskDatabase.getDatabase(application).taskdao()
    private val repository = TaskRepository(dao)

    val alltasks: StateFlow<List<TaskItem>> = repository.getAllTasks()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
            )

    fun addTask(task: TaskItem){
        viewModelScope.launch {
            repository.insert(task)
        }
    }

    fun updateTask(task: TaskItem){
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun deleteTask(task: TaskItem){
        viewModelScope.launch {
            repository.delete(task)
        }
    }
}