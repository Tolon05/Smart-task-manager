package com.example.smarttaskmanager.data.local.converter

import androidx.room.TypeConverter
import com.example.smarttaskmanager.domain.model.RepeatDayOfWeek

class RepeatDayOfWeekConverter {

    @TypeConverter
    fun fromRepeatDayOfWeek(day: RepeatDayOfWeek?): Int? {
        return day?.value
    }

    @TypeConverter
    fun toRepeatDayOfWeek(value: Int?): RepeatDayOfWeek? {
        return value?.let {
            RepeatDayOfWeek.fromValue(it)
        }
    }
}