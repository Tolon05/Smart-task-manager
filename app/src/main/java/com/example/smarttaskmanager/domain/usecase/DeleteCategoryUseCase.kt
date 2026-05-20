package com.example.smarttaskmanager.domain.usecase

import com.example.smarttaskmanager.domain.model.Category
import com.example.smarttaskmanager.domain.repository.CategoryRepository
import javax.inject.Inject

class DeleteCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {

    suspend operator fun invoke(category: Category) {
        repository.deleteCategory(category)
    }
}