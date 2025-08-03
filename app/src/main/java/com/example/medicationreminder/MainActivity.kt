package com.example.medicationreminder

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medicationreminder.data.Task
import com.example.medicationreminder.ui.MainViewModel
import com.example.medicationreminder.ui.TaskAdapter
import com.google.android.material.button.MaterialButton
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class MainActivity : AppCompatActivity() {
    
    private lateinit var toolbar: com.google.android.material.appbar.MaterialToolbar
    private lateinit var tasksRecyclerView: RecyclerView
    private lateinit var dateText: TextView
    private lateinit var addTaskButton: MaterialButton
    private lateinit var historyButton: MaterialButton
    
    private val viewModel: MainViewModel by viewModels()
    private lateinit var taskAdapter: TaskAdapter
    private var completedTaskIds = mutableSetOf<Long>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initializeViews()
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
        updateDateDisplay()
    }
    
    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        tasksRecyclerView = findViewById(R.id.tasksRecyclerView)
        dateText = findViewById(R.id.dateText)
        addTaskButton = findViewById(R.id.addTaskButton)
        historyButton = findViewById(R.id.historyButton)
        
        setSupportActionBar(toolbar)
    }
    
    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskCompleted = { task ->
                viewModel.markTaskAsCompleted(task.id)
                completedTaskIds.add(task.id)
                taskAdapter.notifyDataSetChanged()
            },
            completedTaskIds = completedTaskIds
        )
        
        tasksRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = taskAdapter
        }
    }
    
    private fun setupObservers() {
        viewModel.allActiveTasks.observe(this) { tasks ->
            taskAdapter.submitList(tasks)
        }
        
        // Load completed tasks for today
        viewModel.getTodaysCompletions().observe(this) { completions ->
            completedTaskIds.clear()
            completedTaskIds.addAll(completions.map { it.taskId })
            taskAdapter.notifyDataSetChanged()
        }
    }
    
    private fun setupClickListeners() {
        addTaskButton.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }
        
        historyButton.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun updateDateDisplay() {
        val today = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy")
        dateText.text = today.format(formatter)
    }
} 