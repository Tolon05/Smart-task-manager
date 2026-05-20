package com.example.smarttaskmanager.presentation.state

import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.model.Task

data class CategoryUiState(
    val categories: List<Category> = emptyList(),
    val allTasks: List<Task> = emptyList(),

    val selectedCategory: Category? = null,
    val isLoading: Boolean = false,

    val showDeleteDialog: Boolean = false,
    val categoryToDelete: Category? = null,
    val tasksCountInCategory: Int = 0
)