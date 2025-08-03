package com.example.medicationreminder.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.medicationreminder.data.Task
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId

class AlarmScheduler(private val context: Context) {
    
    private val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    
    fun scheduleAlarm(task: Task) {
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra("task_id", task.id)
            putExtra("task_title", task.title)
            putExtra("task_type", task.type.name)
        }
        
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        // Calculate next alarm time
        val nextAlarmTime = getNextAlarmTime(task.time)
        val triggerTime = nextAlarmTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
        
        // Schedule the alarm
        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            AlarmManager.INTERVAL_DAY,
            pendingIntent
        )
    }
    
    fun cancelAlarm(task: Task) {
        val intent = Intent(context, AlarmReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id.toInt(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        
        pendingIntent?.let {
            alarmManager.cancel(it)
            it.cancel()
        }
    }
    
    fun rescheduleAllAlarms(tasks: List<Task>) {
        // Cancel all existing alarms
        tasks.forEach { cancelAlarm(it) }
        
        // Schedule new alarms
        tasks.forEach { scheduleAlarm(it) }
    }
    
    private fun getNextAlarmTime(targetTime: LocalTime): LocalDateTime {
        val now = LocalDateTime.now()
        var nextAlarm = now.with(targetTime)
        
        // If the time has already passed today, schedule for tomorrow
        if (nextAlarm.isBefore(now)) {
            nextAlarm = nextAlarm.plusDays(1)
        }
        
        return nextAlarm
    }
} 