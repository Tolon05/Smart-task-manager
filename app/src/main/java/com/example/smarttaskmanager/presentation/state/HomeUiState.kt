package com.example.smarttaskmanager.presentation.state

import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.model.Task

data class HomeUiState(
    val tasks: List<Task> = emptyList(),
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val showAddDialog: Boolean = false,
    val taskToEdit: Task? = null
)