package com.example.smarttaskmanager.data.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.smarttaskmanager.presentation.notification.NotificationHelper

class TaskReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        const val TAG = "TaskReminderWorker"
    }

    override suspend fun doWork(): Result {

        return try {

            val taskId = inputData.getInt("taskId", -1)
            val title = inputData.getString("title")
            val message = inputData.getString("message")
            val withSound = inputData.getBoolean("withSound", false)

            Log.d(TAG, "Worker started")
            Log.d(
                TAG,
                "taskId=$taskId, title=$title, message=$message, withSound=$withSound"
            )

            // Проверка данных
            if (taskId == -1 || title.isNullOrBlank() || message.isNullOrBlank()) {

                Log.e(
                    TAG,
                    "Invalid inputData → taskId=$taskId, title=$title, message=$message"
                )

                return Result.failure()
            }

            NotificationHelper.showNotification(
                context = applicationContext,
                taskId = taskId,
                title = title,
                message = message,
                withSound = withSound
            )

            Log.d(TAG, "Notification sent successfully for taskId=$taskId")

            Result.success()

        } catch (e: Exception) {

            Log.e(TAG, "Worker crashed with exception", e)

            Result.failure()
        }
    }
}