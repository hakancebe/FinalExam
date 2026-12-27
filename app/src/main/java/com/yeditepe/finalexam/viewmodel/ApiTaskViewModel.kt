package com.yeditepe.finalexam.viewmodel
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yeditepe.finalexam.model.Task
import com.yeditepe.finalexam.repository.TaskRepository
import kotlinx.coroutines.launch

class ApiTaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _tasks = mutableStateOf<List<Task>>(emptyList())
    val tasks: State<List<Task>> = _tasks

    init {
        viewModelScope.launch {
            _tasks.value = repository.fetchTasks()
        }
    }
}