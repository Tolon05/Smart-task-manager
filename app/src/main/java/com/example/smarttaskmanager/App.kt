package com.example.smarttaskmanager

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.example.smarttaskmanager.data.worker.scheduleDailyWorker
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {

    override fun onCreate() {
        super.onCreate()

        scheduleDailyWorker(this)

        val prefs = getSharedPreferences("settings", MODE_PRIVATE)

        val language = prefs.getString("app_language", "en") ?: "en"

        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(language)
        )
    }
}


//Splash Screen
//Home Screen
//Add/Edit Task Screen
//Task Details Screen
//Calendar Screen
//Statistics Screen
//Favorites Screen
//Settings Screen