package com.example.smarttaskmanager.data.local.converter

import androidx.room.TypeConverter
import com.example.smarttaskmanager.domain.model.RepeatType

class RepeatTypeConverter {

    @TypeConverter
    fun fromRepeatType(repeatType: RepeatType): Int {
        return repeatType.value
    }

    @TypeConverter
    fun toRepeatType(value: Int): RepeatType {
        return RepeatType.fromValue(value)
    }
}