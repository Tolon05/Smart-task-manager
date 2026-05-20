package com.example.smarttaskmanager.domain.usecase

import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {

    operator fun invoke(): Flow<List<Category>> {
        return repository.getCategories()
    }
}