package com.example.smarttaskmanager.data.worker

import android.content.Context
import android.util.Log
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.smarttaskmanager.domain.model.Priority
import com.example.smarttaskmanager.domain.model.Task
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class TaskReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        private const val TAG = "MY_WORKER"
    }

    fun schedule(task: Task) {

        Log.d(TAG, "==============================")
        Log.d(TAG, "START schedule()")
        Log.d(TAG, "Task: $task")

        val deadline = task.deadline

        if (deadline == null) {
            Log.d(TAG, "Deadline is NULL -> worker not scheduled")
            return
        }

        Log.d(TAG, "Deadline: $deadline")
        Log.d(TAG, "Priority: ${task.priority}")

        when (task.priority) {

            Priority.LOW -> {
                Log.d(TAG, "LOW priority -> reminders skipped")
                return
            }

            Priority.MEDIUM -> {

                Log.d(TAG, "Scheduling MEDIUM priority reminders")

                scheduleReminder(
                    task = task,
                    time = deadline.minusMinutes(30),
                    withSound = false
                )

                scheduleReminder(
                    task = task,
                    time = deadline,
                    withSound = false
                )
            }

            Priority.HIGH -> {

                Log.d(TAG, "Scheduling HIGH priority reminders")

                scheduleReminder(
                    task = task,
                    time = deadline.minusMinutes(30),
                    withSound = true
                )

                scheduleReminder(
                    task = task,
                    time = deadline.minusMinutes(5),
                    withSound = true
                )

                scheduleReminder(
                    task = task,
                    time = deadline,
                    withSound = true
                )
            }
        }

        Log.d(TAG, "END schedule()")
        Log.d(TAG, "==============================")
    }

    fun cancelTaskReminders(taskId: Int) {

        Log.d(TAG, "Cancel reminders for taskId = $taskId")

        WorkManager.getInstance(context)
            .cancelAllWorkByTag("task_$taskId")
    }

    private fun scheduleReminder(
        task: Task,
        time: LocalDateTime,
        withSound: Boolean
    ) {

        Log.d(TAG, "------------------------------")
        Log.d(TAG, "scheduleReminder() called")
        Log.d(TAG, "Task ID: ${task.id}")
        Log.d(TAG, "Reminder time: $time")
        Log.d(TAG, "withSound: $withSound")

        val now = LocalDateTime.now()

        Log.d(TAG, "Current time: $now")

        val delay = Duration
            .between(now, time)
            .toMillis()

        Log.d(TAG, "Delay millis: $delay")

        if (delay <= 0) {

            Log.d(
                TAG,
                "Delay <= 0 -> reminder skipped"
            )

            return
        }

        val message = task.description
            ?.takeIf { it.isNotBlank() }
            ?: "Напоминание о задаче"

        Log.d(TAG, "Notification message: $message")

        val request = OneTimeWorkRequestBuilder<TaskReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .addTag("task_${task.id}")
            .setInputData(
                workDataOf(
                    "taskId" to task.id,
                    "title" to task.title,
                    "message" to message,
                    "withSound" to withSound
                )
            )
            .build()

        val uniqueWorkName =
            "task_${task.id}_${time.toEpochSecond(ZoneOffset.UTC)}"

        Log.d(TAG, "UniqueWorkName: $uniqueWorkName")
        Log.d(TAG, "Enqueue worker...")

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                uniqueWorkName,
                ExistingWorkPolicy.REPLACE,
                request
            )

        Log.d(TAG, "Worker ENQUEUED successfully")
        Log.d(TAG, "------------------------------")
    }
}