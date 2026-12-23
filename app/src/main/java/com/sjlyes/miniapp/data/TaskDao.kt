package com.sjlyes.miniapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    /** 未完成的排前面，有提醒时间的按时间升序。 */
    @Query(
        """
        SELECT * FROM tasks
        ORDER BY isDone ASC,
                 CASE WHEN reminderAt = 0 THEN 1 ELSE 0 END ASC,
                 reminderAt ASC,
                 createdAt DESC
        """
    )
    fun observeTasks(): Flow<List<Task>>

    @Upsert
    suspend fun upsert(task: Task): Long

    @Delete
    suspend fun delete(task: Task)

    /** 开机后重排提醒用：所有还没到点、未完成的任务。 */
    @Query("SELECT * FROM tasks WHERE isDone = 0 AND reminderAt > :now")
    suspend fun pendingReminders(now: Long): List<Task>
}
