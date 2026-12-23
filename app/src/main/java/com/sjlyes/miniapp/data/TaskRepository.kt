package com.sjlyes.miniapp.data

import com.sjlyes.miniapp.reminder.ReminderScheduler

/**
 * 数据入口。写入数据库的同时负责把系统闹钟对齐：
 * 保存 / 取消完成 / 删除 都对应一次 schedule 或 cancel。
 */
class TaskRepository(
    private val dao: TaskDao,
    private val scheduler: ReminderScheduler,
) {

    fun observeTasks() = dao.observeTasks()

    suspend fun save(task: Task) {
        val newId = dao.upsert(task)
        val stored = if (task.id == 0L) task.copy(id = newId) else task
        syncReminder(stored)
    }

    suspend fun setDone(task: Task, done: Boolean) {
        val updated = task.copy(isDone = done)
        dao.upsert(updated)
        syncReminder(updated)
    }

    suspend fun delete(task: Task) {
        dao.delete(task)
        scheduler.cancel(task.id)
    }

    private fun syncReminder(task: Task) {
        val shouldRemind = !task.isDone && task.reminderAt > System.currentTimeMillis()
        if (shouldRemind) {
            scheduler.schedule(task.id, task.title, task.reminderAt)
        } else {
            scheduler.cancel(task.id)
        }
    }
}
