package dev.taskflow.feature.tasks.domain

import kotlinx.coroutines.flow.Flow

/** Contract only. Week 3: Room-backed implementation as the single source of truth. */
interface TaskRepository {
    fun observeTasks(): Flow<List<Task>>
    suspend fun upsert(task: Task)
    suspend fun delete(id: String)
}
