package com.example.medicationreminder.data

import androidx.lifecycle.LiveData
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class TaskRepository(private val taskDao: TaskDao) {
    
    val allActiveTasks: LiveData<List<Task>> = taskDao.getAllActiveTasks()
    val recentCompletions: LiveData<List<TaskCompletion>> = taskDao.getRecentCompletions()
    
    suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task)
    }
    
    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
    }
    
    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
    }
    
    suspend fun getAllActiveTasksList(): List<Task> {
        return taskDao.getAllActiveTasksList()
    }
    
    suspend fun markTaskAsCompleted(taskId: Long) {
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        val completion = TaskCompletion(taskId = taskId, date = today)
        taskDao.insertTaskCompletion(completion)
    }
    
    suspend fun isTaskCompletedToday(taskId: Long): Boolean {
        val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
        return taskDao.getTaskCompletionForDate(taskId, today) != null
    }
    
    suspend fun getCompletionsForDate(date: String): List<TaskCompletion> {
        return taskDao.getCompletionsForDate(date)
    }
} 