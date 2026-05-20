package com.example.smarttaskmanager.domain.usecase

import com.example.smarttaskmanager.domain.model.RepeatType
import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.repository.TaskRepository
import java.time.LocalDate
import javax.inject.Inject

class ToggleCompleteUseCase @Inject constructor(
    private val repository: TaskRepository
) {

    suspend operator fun invoke(task: Task) {
        val updatedTask = when (task.repeatType) {
            RepeatType.NONE -> {
                task.copy(
                    isCompleted = !task.isCompleted,
                    lastCompletedDate = if (!task.isCompleted) LocalDate.now() else null
                )
            }

            RepeatType.DAILY, RepeatType.WEEKLY -> {
                val today = LocalDate.now()
                val isCompletedToday = task.lastCompletedDate == today

                if (isCompletedToday) {
                    task.copy(lastCompletedDate = null)
                } else {
                    task.copy(lastCompletedDate = today)
                }
            }
        }

        repository.updateTask(updatedTask)
    }
}