package com.example.smarttaskmanager.data.worker

import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.model.RepeatType
import java.time.LocalDate

class TodayTaskGenerator {

    fun getTodayTasks(allTasks: List<Task>): List<Task> {

        val today = LocalDate.now()
        val dayOfWeek = today.dayOfWeek

        return allTasks.filter { task ->

            when (task.repeatType) {

                RepeatType.NONE ->
                    task.deadline?.toLocalDate() == LocalDate.now()

                RepeatType.DAILY -> true

                RepeatType.WEEKLY ->
                    task.repeatDayOfWeek?.name == today.dayOfWeek.name
            }
        }
    }
}