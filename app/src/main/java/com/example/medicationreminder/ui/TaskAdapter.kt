package com.example.medicationreminder.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.medicationreminder.R
import com.example.medicationreminder.data.Task
import com.example.medicationreminder.data.TaskType
import com.google.android.material.button.MaterialButton
import java.time.format.DateTimeFormatter

class TaskAdapter(
    private val onTaskCompleted: (Task) -> Unit,
    private val completedTaskIds: Set<Long>
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val taskTypeIcon: ImageView = itemView.findViewById(R.id.taskTypeIcon)
        private val taskTitle: TextView = itemView.findViewById(R.id.taskTitle)
        private val taskTime: TextView = itemView.findViewById(R.id.taskTime)
        private val doneButton: MaterialButton = itemView.findViewById(R.id.doneButton)

        fun bind(task: Task) {
            taskTitle.text = task.title
            taskTime.text = task.time.format(DateTimeFormatter.ofPattern("h:mm a"))
            
            // Set icon based on task type
            val iconRes = when (task.type) {
                TaskType.MEDICATION -> R.drawable.ic_medication
                TaskType.SUGAR_TEST -> R.drawable.ic_sugar_test
            }
            taskTypeIcon.setImageResource(iconRes)
            
            // Check if task is completed today
            val completed = completedTaskIds.contains(task.id)
            if (completed) {
                doneButton.text = itemView.context.getString(R.string.already_done)
                doneButton.isEnabled = false
                doneButton.setBackgroundColor(itemView.context.getColor(R.color.completed_color))
                doneButton.setTextColor(itemView.context.getColor(R.color.white))
            } else {
                doneButton.text = itemView.context.getString(R.string.mark_as_done)
                doneButton.isEnabled = true
                doneButton.setBackgroundColor(itemView.context.getColor(R.color.button_color))
                doneButton.setTextColor(itemView.context.getColor(R.color.white))
                doneButton.setOnClickListener { onTaskCompleted(task) }
            }
        }
    }

    private class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
} 