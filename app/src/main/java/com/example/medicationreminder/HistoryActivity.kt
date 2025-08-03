package com.example.medicationreminder

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.activity.viewModels
import com.example.medicationreminder.data.TaskCompletion
import com.example.medicationreminder.ui.MainViewModel
import com.google.android.material.appbar.MaterialToolbar
import java.text.SimpleDateFormat
import java.util.*

class HistoryActivity : AppCompatActivity() {
    
    private lateinit var toolbar: MaterialToolbar
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyView: TextView
    private val viewModel: MainViewModel by viewModels()
    private lateinit var historyAdapter: HistoryAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)
        
        initializeViews()
        setupRecyclerView()
        setupObservers()
    }
    
    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        recyclerView = findViewById(R.id.historyRecyclerView)
        emptyView = findViewById(R.id.emptyView)
        
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.history_title)
        
        toolbar.setNavigationOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        historyAdapter = HistoryAdapter()
        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@HistoryActivity)
            adapter = historyAdapter
        }
    }
    
    private fun setupObservers() {
        viewModel.recentCompletions.observe(this) { completions ->
            if (completions.isEmpty()) {
                recyclerView.visibility = View.GONE
                emptyView.visibility = View.VISIBLE
            } else {
                recyclerView.visibility = View.VISIBLE
                emptyView.visibility = View.GONE
                historyAdapter.submitList(completions)
            }
        }
    }
    
    class HistoryAdapter : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {
        private var completions = listOf<TaskCompletion>()
        
        fun submitList(newCompletions: List<TaskCompletion>) {
            completions = newCompletions
            notifyDataSetChanged()
        }
        
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_history, parent, false)
            return HistoryViewHolder(view)
        }
        
        override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
            holder.bind(completions[position])
        }
        
        override fun getItemCount() = completions.size
        
        class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val dateText: TextView = itemView.findViewById(R.id.dateText)
            private val timeText: TextView = itemView.findViewById(R.id.timeText)
            private val taskNameText: TextView = itemView.findViewById(R.id.taskNameText)
            
            fun bind(completion: TaskCompletion) {
                val date = Date(completion.completedAt)
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                val timeFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
                
                dateText.text = dateFormat.format(date)
                timeText.text = timeFormat.format(date)
                taskNameText.text = "Task completed" // We'll improve this later
            }
        }
    }
} 