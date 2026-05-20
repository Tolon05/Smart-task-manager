package com.example.smarttaskmanager.domain.repository

import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {

    fun getCategories(): Flow<List<Category>>

    suspend fun insertCategory(category: Category)

    suspend fun deleteCategory(category: Category)

    suspend fun updateCategory(category: Category)
}