package com.example.medicationreminder.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalTime

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val time: LocalTime,
    val type: TaskType,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

enum class TaskType {
    MEDICATION,
    SUGAR_TEST
} 