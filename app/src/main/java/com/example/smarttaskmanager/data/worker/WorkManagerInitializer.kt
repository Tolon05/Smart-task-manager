package com.example.smarttaskmanager.data.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.time.Duration
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

fun scheduleDailyWorker(context: Context) {

    val now = LocalDateTime.now()

    val nextMidnight = now
        .toLocalDate()
        .plusDays(1)
        .atStartOfDay()

    val delay = Duration.between(now, nextMidnight).toMillis()

    val request = PeriodicWorkRequestBuilder<DailyTaskWorker>(
        1, TimeUnit.DAYS
    )
        .setInitialDelay(delay, TimeUnit.MILLISECONDS)
        .build()

    WorkManager.getInstance(context)
        .enqueueUniquePeriodicWork(
            "daily_worker",
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
}