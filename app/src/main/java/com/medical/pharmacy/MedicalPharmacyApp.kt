package com.medical.pharmacy

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MedicalPharmacyApp : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // 初始化应用
    }
}
