package com.example.smarttaskmanager.data.mapper

import com.example.smarttaskmanager.data.local.entity.TaskEntity
import com.example.smarttaskmanager.domain.model.Priority
import com.example.smarttaskmanager.domain.model.RepeatDayOfWeek
import com.example.smarttaskmanager.domain.model.RepeatType
import com.example.smarttaskmanager.domain.model.SyncStatus
import com.example.smarttaskmanager.domain.model.Task
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,

        title = title,

        description = description,

        priority = priority.value,

        category = category,

        deadline = deadline?.atZone(ZoneId.systemDefault())
            ?.toInstant()
            ?.toEpochMilli(),

        isCompleted = isCompleted,

        isFavorite = isFavorite,

        createdAt = createdAt.atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli(),

        syncStatus = syncStatus.value,

        repeatType = repeatType.value,

        repeatDayOfWeek = repeatDayOfWeek?.value,

        lastCompletedDate = lastCompletedDate?.toEpochDay()
    )
}

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,

        title = title,

        description = description,

        priority = Priority.fromValue(priority),

        category = category,

        deadline = deadline?.let {
            Instant.ofEpochMilli(it)
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime()
        },

        isCompleted = isCompleted,

        isFavorite = isFavorite,

        createdAt = Instant.ofEpochMilli(createdAt)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime(),

        syncStatus = SyncStatus.fromValue(syncStatus),

        repeatType = RepeatType.fromValue(repeatType),

        repeatDayOfWeek = repeatDayOfWeek?.let {
            RepeatDayOfWeek.fromValue(it)
        },

        lastCompletedDate = lastCompletedDate?.let {
            LocalDate.ofEpochDay(it)
        }
    )
}