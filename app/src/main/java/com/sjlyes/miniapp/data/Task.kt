package com.sjlyes.miniapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val note: String = "",
    /** 提醒时间（毫秒时间戳），0 表示不提醒。 */
    val reminderAt: Long = 0L,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
)
