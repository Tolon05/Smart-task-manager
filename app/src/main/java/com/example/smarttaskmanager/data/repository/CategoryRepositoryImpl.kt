package com.example.smarttaskmanager.data.repository

import com.example.smarttaskmanager.data.local.dao.CategoryDao
import com.example.smarttaskmanager.data.mapper.toDomain
import com.example.smarttaskmanager.data.mapper.toEntity
import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val dao: CategoryDao
) : CategoryRepository {

    override fun getCategories(): Flow<List<Category>> {
        return dao.getCategories().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun insertCategory(category: Category) {
        dao.insert(category.toEntity())
    }

    override suspend fun deleteCategory(category: Category) {
        dao.delete(category.toEntity())
    }

    override suspend fun updateCategory(category: Category) {
        dao.update(category.toEntity())
    }
}