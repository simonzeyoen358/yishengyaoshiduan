package com.medical.pharmacy.service

import android.app.Service
import android.content.Intent
import android.os.IBinder

class NotificationService : Service() {
    
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onCreate() {
        super.onCreate()
        // TODO: 初始化通知服务
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // TODO: 处理通知逻辑
        return START_STICKY
    }
}
