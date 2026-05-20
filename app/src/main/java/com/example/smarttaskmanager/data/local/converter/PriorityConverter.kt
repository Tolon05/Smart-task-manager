package com.example.smarttaskmanager.data.local.converter

import androidx.room.TypeConverter
import com.example.smarttaskmanager.domain.model.Priority

class PriorityConverter {

    @TypeConverter
    fun fromPriority(priority: Priority): Int {
        return priority.value
    }

    @TypeConverter
    fun toPriority(value: Int): Priority {
        return Priority.fromValue(value)
    }
}