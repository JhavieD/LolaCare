package com.example.medicationreminder.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task_completions")
data class TaskCompletion(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val taskId: Long,
    val completedAt: Long = System.currentTimeMillis(),
    val date: String // YYYY-MM-DD format for easy querying
) 