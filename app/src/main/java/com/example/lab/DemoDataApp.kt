package com.example.lab

import android.app.Application
import com.example.lab.data.local.DemoDataDatabase
import com.example.lab.data.repository.GpsRepository
import com.example.lab.data.session.SessionManager
import com.example.lab.data.local.FileStorageManager
import com.example.lab.data.repository.AudioRepository
import com.example.lab.data.repository.MediaRepository

class DemoDataApp : Application() {

    val database     by lazy { DemoDataDatabase.getInstance(this) }
    val fileStorage  by lazy { FileStorageManager(this) }
    val sessionManager by lazy { SessionManager(this) }

    val gpsRepository by lazy {
        GpsRepository(database.gpsGoogleDao(), database.gpsSensorsDao())
    }
    val mediaRepository by lazy {
        MediaRepository(database.mediaDao(), fileStorage)
    }
    val audioRepository by lazy {
        AudioRepository(database.audioDao(), fileStorage)
    }
}