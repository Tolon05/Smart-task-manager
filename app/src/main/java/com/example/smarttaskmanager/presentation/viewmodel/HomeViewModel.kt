package com.example.smarttaskmanager.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.usecase.DeleteTaskUseCase
import com.example.smarttaskmanager.domain.usecase.GetTasksUseCase
import com.example.smarttaskmanager.domain.usecase.GetCategoriesUseCase
import com.example.smarttaskmanager.domain.usecase.ToggleCompleteUseCase
import com.example.smarttaskmanager.domain.usecase.ToggleFavoriteUseCase
import com.example.smarttaskmanager.domain.usecase.UpdateTaskUseCase
import com.example.smarttaskmanager.presentation.state.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val toggleCompleteUseCase: ToggleCompleteUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()

    init {
        loadTasks()
        loadCategories()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            getTasksUseCase().collect { tasks ->
                _state.update {
                    it.copy(tasks = tasks)
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().collect { categories ->
                _state.update {
                    it.copy(categories = categories)
                }
            }
        }
    }

    fun toggleComplete(task: Task) {
        viewModelScope.launch {
            toggleCompleteUseCase(task)
        }
    }

    fun toggleFavorite(task: Task) {
        viewModelScope.launch {
            toggleFavoriteUseCase(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            deleteTaskUseCase(task.id)
        }
    }

    fun editTask(task: Task) {
        _state.update {
            it.copy(
                showAddDialog = true,
                taskToEdit = task
            )
        }
    }

    fun showAddDialog() {
        _state.update {
            it.copy(
                showAddDialog = true,
                taskToEdit = null
            )
        }
    }

    fun dismissAddDialog() {
        _state.update {
            it.copy(
                showAddDialog = false,
                taskToEdit = null
            )
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            updateTaskUseCase(task)
        }
    }
}