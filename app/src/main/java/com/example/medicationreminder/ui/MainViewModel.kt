package com.example.medicationreminder.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.medicationreminder.data.AppDatabase
import com.example.medicationreminder.data.Task
import com.example.medicationreminder.data.TaskCompletion
import com.example.medicationreminder.data.TaskRepository
import com.example.medicationreminder.notification.AlarmScheduler
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: TaskRepository
    private val alarmScheduler: AlarmScheduler
    
    val allActiveTasks: LiveData<List<Task>>
    val recentCompletions: LiveData<List<TaskCompletion>>
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = TaskRepository(database.taskDao())
        alarmScheduler = AlarmScheduler(application)
        
        allActiveTasks = repository.allActiveTasks
        recentCompletions = repository.recentCompletions
    }
    
    fun addTask(title: String, time: String, type: com.example.medicationreminder.data.TaskType) {
        viewModelScope.launch {
            val localTime = java.time.LocalTime.parse(time)
            val task = Task(title = title, time = localTime, type = type)
            val taskId = repository.insertTask(task)
            
            // Schedule alarm for the new task
            val taskWithId = task.copy(id = taskId)
            alarmScheduler.scheduleAlarm(taskWithId)
        }
    }
    
    fun markTaskAsCompleted(taskId: Long) {
        viewModelScope.launch {
            repository.markTaskAsCompleted(taskId)
        }
    }
    
    fun isTaskCompletedToday(taskId: Long): LiveData<Boolean> {
        return androidx.lifecycle.MediatorLiveData<Boolean>().apply {
            addSource(allActiveTasks) { _ ->
                viewModelScope.launch {
                    val isCompleted = repository.isTaskCompletedToday(taskId)
                    postValue(isCompleted)
                }
            }
        }
    }
    
    fun getTodaysCompletions(): LiveData<List<TaskCompletion>> {
        return androidx.lifecycle.MediatorLiveData<List<TaskCompletion>>().apply {
            viewModelScope.launch {
                val today = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
                val completions = repository.getCompletionsForDate(today)
                postValue(completions)
            }
        }
    }
    
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
            alarmScheduler.cancelAlarm(task)
        }
    }
} 