package com.example.smarttaskmanager.domain.usecase

import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksByCategoryUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(categoryId: Int): Flow<List<Task>> {
        return repository.getTasksByCategory(categoryId)
    }
}