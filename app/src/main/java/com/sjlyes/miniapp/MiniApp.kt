package com.sjlyes.miniapp

import android.app.Application
import com.sjlyes.miniapp.data.AppDatabase
import com.sjlyes.miniapp.reminder.NotificationHelper

class MiniApp : Application() {

    /** 全局数据库实例，避免在多处重复建库。 */
    val database: AppDatabase by lazy { AppDatabase.get(this) }

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.ensureChannel(this)
    }
}
