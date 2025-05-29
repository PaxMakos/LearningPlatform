package com.example.learningplatform

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class LearningPlatformApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}