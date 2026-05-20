package com.example.smarttaskmanager.domain.model

enum class RepeatType(val value: Int) {
    NONE(0),
    DAILY(1),
    WEEKLY(2);

    companion object {
        fun fromValue(value: Int): RepeatType {
            return entries.find { it.value == value } ?: NONE
        }
    }
}