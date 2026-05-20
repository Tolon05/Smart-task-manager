package com.example.smarttaskmanager.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttaskmanager.data.worker.TaskReminderScheduler
import com.example.smarttaskmanager.domain.model.Priority
import com.example.smarttaskmanager.domain.model.RepeatDayOfWeek
import com.example.smarttaskmanager.domain.model.RepeatType
import com.example.smarttaskmanager.domain.model.SyncStatus
import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.usecase.AddTaskUseCase
import com.example.smarttaskmanager.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AddTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val scheduler: TaskReminderScheduler,
) : ViewModel() {

    fun addTask(
        title: String,
        description: String,
        categoryId: Int,
        priority: Priority,
        deadline: LocalDateTime,
        repeatType: RepeatType,
        repeatDayOfWeek: RepeatDayOfWeek?
    ) {

        viewModelScope.launch {

            val task = Task(
                title = title,
                description = description,
                priority = priority,
                category = categoryId,
                deadline = deadline,
                repeatType = repeatType,
                repeatDayOfWeek = repeatDayOfWeek,
                syncStatus = SyncStatus.PENDING_CREATE
            )

            val id = addTaskUseCase(task)

            val savedTask = task.copy(id = id.toInt())

            scheduleIfNeeded(savedTask)
        }
    }

    fun updateTask(task: Task) {

        viewModelScope.launch {

            scheduler.cancelTaskReminders(task.id)

            updateTaskUseCase(task)

            scheduleIfNeeded(task)
        }
    }

    private fun scheduleIfNeeded(task: Task) {

        val today = LocalDateTime.now().dayOfWeek

        val shouldSchedule = when (task.repeatType) {

            RepeatType.DAILY -> true

            RepeatType.NONE -> {
                task.deadline?.toLocalDate() ==
                        LocalDateTime.now().toLocalDate()
            }

            RepeatType.WEEKLY -> {
                task.repeatDayOfWeek != null &&
                        task.repeatDayOfWeek.name == today.name
            }
        }

        if (shouldSchedule) {
            scheduler.schedule(task)
        }
    }
}