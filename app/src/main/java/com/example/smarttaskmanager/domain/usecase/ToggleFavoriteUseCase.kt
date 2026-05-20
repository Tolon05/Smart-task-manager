package com.example.smarttaskmanager.domain.usecase

import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) {
        val updatedTask = task.copy(isFavorite = !task.isFavorite)
        repository.updateTask(updatedTask)
    }
}