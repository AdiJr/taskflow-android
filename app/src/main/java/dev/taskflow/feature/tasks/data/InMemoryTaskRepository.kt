package dev.taskflow.feature.tasks.data

import dev.taskflow.feature.tasks.domain.Task
import dev.taskflow.feature.tasks.domain.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

/** Throwaway in-memory implementation; also reusable as a test fake later. */
class InMemoryTaskRepository : TaskRepository {
    private val tasks = MutableStateFlow<Map<String, Task>>(emptyMap())

    override fun observeTasks(): Flow<List<Task>> =
        tasks.map { it.values.sortedBy(Task::updatedAtEpochMs) }

    override suspend fun upsert(task: Task) {
        tasks.value = tasks.value + (task.id to task)
    }

    override suspend fun delete(id: String) {
        tasks.value = tasks.value - id
    }
}
