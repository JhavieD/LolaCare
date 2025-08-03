package com.example.medicationreminder

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.medicationreminder.data.TaskType
import com.example.medicationreminder.ui.MainViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class AddTaskActivity : AppCompatActivity() {
    
    private lateinit var taskNameEditText: TextInputEditText
    private lateinit var taskTypeRadioGroup: RadioGroup
    private lateinit var timeButton: MaterialButton
    private lateinit var saveButton: MaterialButton
    private lateinit var cancelButton: MaterialButton
    
    private val viewModel: MainViewModel by viewModels()
    private var selectedTime: LocalTime = LocalTime.of(8, 0) // Default 8:00 AM
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)
        
        initializeViews()
        setupClickListeners()
        updateTimeButton()
    }
    
    private fun initializeViews() {
        taskNameEditText = findViewById(R.id.taskNameEditText)
        taskTypeRadioGroup = findViewById(R.id.taskTypeRadioGroup)
        timeButton = findViewById(R.id.timeButton)
        saveButton = findViewById(R.id.saveButton)
        cancelButton = findViewById(R.id.cancelButton)
    }
    
    private fun setupClickListeners() {
        timeButton.setOnClickListener {
            showTimePickerDialog()
        }
        
        saveButton.setOnClickListener {
            saveTask()
        }
        
        cancelButton.setOnClickListener {
            finish()
        }
    }
    
    private fun showTimePickerDialog() {
        val timePickerDialog = TimePickerDialog(
            this,
            { _, hourOfDay, minute ->
                selectedTime = LocalTime.of(hourOfDay, minute)
                updateTimeButton()
            },
            selectedTime.hour,
            selectedTime.minute,
            false // 24-hour format
        )
        timePickerDialog.show()
    }
    
    private fun updateTimeButton() {
        val formatter = DateTimeFormatter.ofPattern("h:mm a")
        timeButton.text = selectedTime.format(formatter)
    }
    
    private fun saveTask() {
        val taskName = taskNameEditText.text?.toString()?.trim()
        
        if (taskName.isNullOrEmpty()) {
            Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show()
            return
        }
        
        val taskType = when (taskTypeRadioGroup.checkedRadioButtonId) {
            R.id.medicationRadioButton -> TaskType.MEDICATION
            R.id.sugarTestRadioButton -> TaskType.SUGAR_TEST
            else -> TaskType.MEDICATION
        }
        
        val timeString = selectedTime.format(DateTimeFormatter.ofPattern("HH:mm"))
        
        viewModel.addTask(taskName, timeString, taskType)
        
        Toast.makeText(this, "Task added successfully!", Toast.LENGTH_SHORT).show()
        finish()
    }
} 