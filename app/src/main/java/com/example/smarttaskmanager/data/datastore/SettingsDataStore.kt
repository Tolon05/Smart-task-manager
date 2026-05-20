package com.example.smarttaskmanager.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

object SettingsKeys {
    val DARK_THEME = booleanPreferencesKey("dark_theme")
    val NOTIFICATIONS = booleanPreferencesKey("notifications")
    val VIBRATION = booleanPreferencesKey("vibration")

    val LANGUAGE = stringPreferencesKey("app_language")
}