package com.example.smarttaskmanager.domain.model

import java.time.LocalDate
import java.time.LocalDateTime

data class Task(
    val id: Int = 0,
    val title: String,
    val description: String,
    val priority: Priority,
    val category: Int,
    val deadline: LocalDateTime?,
    val isCompleted: Boolean = false,
    val isFavorite: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
    val repeatType: RepeatType = RepeatType.NONE,
    val repeatDayOfWeek: RepeatDayOfWeek? = null,
    val lastCompletedDate: LocalDate? = null
)