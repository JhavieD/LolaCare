package com.example.medicationreminder.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.medicationreminder.data.AppDatabase
import com.example.medicationreminder.data.TaskType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlarmReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra("task_id", -1)
        val taskTitle = intent.getStringExtra("task_title") ?: return
        val taskTypeString = intent.getStringExtra("task_type") ?: return
        
        if (taskId == -1L) return
        
        val taskType = TaskType.valueOf(taskTypeString)
        val task = com.example.medicationreminder.data.Task(
            id = taskId,
            title = taskTitle,
            time = java.time.LocalTime.now(), // This will be overridden
            type = taskType
        )
        
        // Show notification
        val notificationHelper = NotificationHelper(context)
        notificationHelper.showNotification(task)
    }
} 