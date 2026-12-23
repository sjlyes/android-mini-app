package com.sjlyes.miniapp.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.sjlyes.miniapp.data.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/** 开机或应用更新后，系统会清空所有闹钟，这里把未到期的提醒重新排上。 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action
        if (action != Intent.ACTION_BOOT_COMPLETED && action != Intent.ACTION_MY_PACKAGE_REPLACED) return

        val pendingResult = goAsync()
        val appContext = context.applicationContext
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val dao = AppDatabase.get(appContext).taskDao()
                val now = System.currentTimeMillis()
                val scheduler = ReminderScheduler(appContext)
                dao.pendingReminders(now).forEach { task ->
                    scheduler.schedule(task.id, task.title, task.reminderAt)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
