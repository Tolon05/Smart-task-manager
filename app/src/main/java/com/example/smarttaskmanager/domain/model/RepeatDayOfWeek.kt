package com.example.smarttaskmanager.domain.model

enum class RepeatDayOfWeek(val value: Int) {
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7);

    companion object {
        fun fromValue(value: Int): RepeatDayOfWeek {
            return entries.find { it.value == value } ?: MONDAY
        }
    }
}