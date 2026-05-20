package com.example.smarttaskmanager.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val priority: Int,
    val category: Int,
    val deadline: Long?,
    val isCompleted: Boolean,
    val isFavorite: Boolean,
    val createdAt: Long,
    val syncStatus: Int,
    val repeatType: Int,
    val repeatDayOfWeek: Int?,
    val lastCompletedDate: Long?
)