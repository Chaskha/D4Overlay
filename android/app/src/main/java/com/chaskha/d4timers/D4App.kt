package com.chaskha.d4timers

import android.app.Application
import com.chaskha.d4timers.alerts.Notifications
import com.chaskha.d4timers.alerts.RefreshWorker
import com.chaskha.d4timers.i18n.Loc

class D4App : Application() {
    override fun onCreate() {
        super.onCreate()
        Loc.init(this)
        Notifications.createChannel(this)
        RefreshWorker.ensureScheduled(this)
    }
}
