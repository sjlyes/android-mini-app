package com.sjlyes.miniapp.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** 闹钟到点：只负责把提醒交给通知层。 */
class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getLongExtra(EXTRA_TASK_ID, 0L)
        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        NotificationHelper.notify(context, taskId, title)
    }

    companion object {
        const val EXTRA_TASK_ID = "extra_task_id"
        const val EXTRA_TITLE = "extra_title"
    }
}
