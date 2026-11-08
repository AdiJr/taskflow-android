package dev.taskflow.feature.tasks.data

import dev.taskflow.feature.tasks.domain.Task
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import kotlinx.coroutines.flow.first

class InMemoryTaskRepositoryTest {

    @Test
    fun upsert_then_delete() = runTest {
        val repo = InMemoryTaskRepository()
        val task = Task(title = "Read module 1")

        repo.upsert(task)
        assertEquals(listOf(task), repo.observeTasks().first())

        repo.delete(task.id)
        assertEquals(emptyList<Task>(), repo.observeTasks().first())
    }
}
