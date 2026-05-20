package com.example.smarttaskmanager.data.repository

import com.example.smarttaskmanager.data.local.dao.TaskDao
import com.example.smarttaskmanager.data.mapper.toDomain
import com.example.smarttaskmanager.data.mapper.toEntity
import com.example.smarttaskmanager.domain.model.Task
import com.example.smarttaskmanager.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> {
        return dao.getTasks().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getTaskById(id: Int): Task? {
        return dao.getTaskById(id)?.toDomain()
    }

    override fun getTasksByCategory(categoryId: Int): Flow<List<Task>> {
        return dao.getTasksByCategory(categoryId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override fun getAllTasksSync(): List<Task> {
        return dao.getAllTasksSync().map { it.toDomain() }
    }

    override suspend fun insertTask(task: Task): Long {
        return dao.insertTask(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        dao.updateTask(task.toEntity())
    }

    override suspend fun deleteTask(taskId: Int) {
        dao.deleteTaskById(taskId)
    }

    override suspend fun deleteTask(task: Task) {
        task.id?.let { dao.deleteTaskById(it) }
    }
}