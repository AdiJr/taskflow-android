package dev.taskflow.feature.tasks.domain

import java.util.UUID

/**
 * Domain model. Fields prepared for sync (week 4-5): client-generated id,
 * updatedAt and a server version for conflict detection. Don't use them until then.
 */
data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val notes: String = "",
    val isDone: Boolean = false,
    val dueAtEpochMs: Long? = null,
    val updatedAtEpochMs: Long = System.currentTimeMillis(),
    val serverVersion: Long? = null,
)
