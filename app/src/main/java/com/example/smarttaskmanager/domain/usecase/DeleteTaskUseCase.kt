package com.example.smarttaskmanager.domain.usecase

import android.content.Context
import com.example.smarttaskmanager.domain.repository.TaskRepository
import com.example.smarttaskmanager.presentation.notification.NotificationHelper
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository,
    @ApplicationContext private val context: Context
) {

    suspend operator fun invoke(taskId: Int) {
        NotificationHelper.cancelNotification(context, taskId)
        repository.deleteTask(taskId)
    }
}