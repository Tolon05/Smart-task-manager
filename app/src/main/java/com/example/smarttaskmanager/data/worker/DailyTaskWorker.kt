package com.example.smarttaskmanager.data.worker

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.smarttaskmanager.data.local.database.AppDatabase
import com.example.smarttaskmanager.data.mapper.toDomain

class DailyTaskWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        val dao = AppDatabase.getDatabase(applicationContext).taskDao()

        val allTasksEntity = dao.getAllTasksSync()

        val allTasks = allTasksEntity.map { it.toDomain() }

        val generator = TodayTaskGenerator()
        val todayTasks = generator.getTodayTasks(allTasks)

        val scheduler = TaskReminderScheduler(applicationContext)

        todayTasks.forEach { task ->
            scheduler.schedule(task)
        }

        return Result.success()
    }
}