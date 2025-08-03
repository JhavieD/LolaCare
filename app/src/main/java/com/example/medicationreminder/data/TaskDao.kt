package com.example.medicationreminder.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface TaskDao {
    
    // Task operations
    @Query("SELECT * FROM tasks WHERE isActive = 1 ORDER BY time ASC")
    fun getAllActiveTasks(): LiveData<List<Task>>
    
    @Query("SELECT * FROM tasks WHERE isActive = 1 ORDER BY time ASC")
    suspend fun getAllActiveTasksList(): List<Task>
    
    @Insert
    suspend fun insertTask(task: Task): Long
    
    @Update
    suspend fun updateTask(task: Task)
    
    @Delete
    suspend fun deleteTask(task: Task)
    
    // Task completion operations
    @Insert
    suspend fun insertTaskCompletion(completion: TaskCompletion)
    
    @Query("SELECT * FROM task_completions WHERE taskId = :taskId AND date = :date LIMIT 1")
    suspend fun getTaskCompletionForDate(taskId: Long, date: String): TaskCompletion?
    
    @Query("SELECT * FROM task_completions WHERE date = :date")
    suspend fun getCompletionsForDate(date: String): List<TaskCompletion>
    
    @Query("SELECT * FROM task_completions ORDER BY completedAt DESC LIMIT 50")
    fun getRecentCompletions(): LiveData<List<TaskCompletion>>
} 