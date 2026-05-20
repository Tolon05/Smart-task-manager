package com.example.smarttaskmanager.presentation.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.smarttaskmanager.R

object NotificationHelper {

    const val CHANNEL_ID_SILENT = "task_silent_channel"
    const val CHANNEL_ID_SOUND = "task_sound_channel"

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            // Silent Channel
            val silentChannel = NotificationChannel(
                CHANNEL_ID_SILENT,
                "Silent Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                setSound(null, null)
                enableVibration(false)
                description = "Notifications without sound"
            }

            // Sound Channel
            val soundChannel = NotificationChannel(
                CHANNEL_ID_SOUND,
                "Sound Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                enableVibration(true)
                description = "Notifications with sound"
            }

            manager.createNotificationChannel(silentChannel)
            manager.createNotificationChannel(soundChannel)
        }
    }

    fun showNotification(
        context: Context,
        taskId: Int,
        title: String,
        message: String,
        withSound: Boolean = false
    ) {
        val channelId = if (withSound) CHANNEL_ID_SOUND else CHANNEL_ID_SILENT

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(if (withSound) NotificationCompat.PRIORITY_HIGH else NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(taskId, notification)
    }

    fun cancelNotification(context: Context, taskId: Int) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(taskId)
    }
}