package com.example.todo_app.data.RoomDatabase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Tasks")
data class TaskItem(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val taskname: String,
    val isDone: Boolean = false
)
