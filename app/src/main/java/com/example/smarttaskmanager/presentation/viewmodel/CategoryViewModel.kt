package com.example.smarttaskmanager.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.usecase.AddCategoryUseCase
import com.example.smarttaskmanager.domain.usecase.DeleteCategoryUseCase
import com.example.smarttaskmanager.domain.usecase.GetCategoriesUseCase
import com.example.smarttaskmanager.domain.usecase.GetTasksUseCase
import com.example.smarttaskmanager.presentation.state.CategoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val addCategoryUseCase: AddCategoryUseCase,
    private val deleteCategoryUseCase: DeleteCategoryUseCase,
    private val getTasksUseCase: GetTasksUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CategoryUiState())
    val state = _state.asStateFlow()

    init {
        loadCategories()
        loadTasks()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().collect { categories ->
                _state.update { it.copy(categories = categories) }
            }
        }
    }

    private fun loadTasks() {
        viewModelScope.launch {
            getTasksUseCase().collect { tasks ->
                _state.update { it.copy(allTasks = tasks) }
            }
        }
    }

    fun addCategory(name: String) {
        if (name.isBlank()) return

        viewModelScope.launch {
            val newCategory = Category(name = name)
            addCategoryUseCase(newCategory)
        }
    }

    fun deleteCategory(category: Category) {
        val tasksInCategory = _state.value.allTasks.count { it.category == category.id }

        if (tasksInCategory > 0) {
            _state.update {
                it.copy(
                    showDeleteDialog = true,
                    categoryToDelete = category,
                    tasksCountInCategory = tasksInCategory
                )
            }
        } else {
            performDelete(category)
        }
    }

    fun confirmDelete() {
        _state.value.categoryToDelete?.let { category ->
            performDelete(category)
        }
        dismissDeleteDialog()
    }

    private fun performDelete(category: Category) {
        viewModelScope.launch {
            deleteCategoryUseCase(category)
        }
    }

    fun dismissDeleteDialog() {
        _state.update {
            it.copy(
                showDeleteDialog = false,
                categoryToDelete = null,
                tasksCountInCategory = 0
            )
        }
    }
}