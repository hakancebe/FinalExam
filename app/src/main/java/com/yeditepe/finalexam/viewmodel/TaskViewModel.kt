package com.yeditepe.finalexam.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.yeditepe.finalexam.model.Task

class TaskViewModel : ViewModel() {

    // TODO 1: Create a mutable state list of Task objects
    // Initially add at least 2 tasks
    val tasks = mutableStateListOf<Task>(
        Task(id = 1, title = "Task 1", isCompleted = false),
        Task(id = 2, title = "Task 2", isCompleted = false),
        Task(id = 3, title = "Task 3", isCompleted = false)
    )
    fun toggleTask(taskId: Int) {
        // TODO 2: Update isCompleted for the given task
        val i = tasks.indexOfFirst { x -> x.id == taskId }
        tasks[i] = tasks[i].copy(isCompleted = !tasks[i].isCompleted)
    }
}
