package com.example.smarttaskmanager.domain.repository

import com.example.smarttaskmanager.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {

    fun getAllTasks(): Flow<List<Task>>

    suspend fun getTaskById(id: Int): Task?

    fun getTasksByCategory(categoryId: Int): Flow<List<Task>>

    fun getAllTasksSync(): List<Task>

    suspend fun insertTask(task: Task): Long

    suspend fun updateTask(task: Task)

    suspend fun deleteTask(taskId: Int)

    suspend fun deleteTask(task: Task) {
        task.id?.let { deleteTask(it) }
    }
}