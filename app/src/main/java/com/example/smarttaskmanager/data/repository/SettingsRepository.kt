package com.example.smarttaskmanager.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.example.smarttaskmanager.data.datastore.SettingsKeys
import com.example.smarttaskmanager.data.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepository @Inject constructor(
    private val context: Context
) {

    private val dataStore = context.dataStore

    val darkThemeFlow: Flow<Boolean> =
        dataStore.data.map {
            it[SettingsKeys.DARK_THEME] ?: false
        }

    val notificationsFlow: Flow<Boolean> =
        dataStore.data.map {
            it[SettingsKeys.NOTIFICATIONS] ?: true
        }

    val vibrationFlow: Flow<Boolean> =
        dataStore.data.map {
            it[SettingsKeys.VIBRATION] ?: true
        }

    val languageFlow: Flow<String> =
        dataStore.data.map {
            it[SettingsKeys.LANGUAGE] ?: "ru"
        }

    suspend fun setDarkTheme(value: Boolean) {
        dataStore.edit {
            it[SettingsKeys.DARK_THEME] = value
        }
    }

    suspend fun setNotifications(value: Boolean) {
        dataStore.edit {
            it[SettingsKeys.NOTIFICATIONS] = value
        }
    }

    suspend fun setVibration(value: Boolean) {
        dataStore.edit {
            it[SettingsKeys.VIBRATION] = value
        }
    }

    suspend fun setLanguage(language: String) {

        dataStore.edit {
            it[SettingsKeys.LANGUAGE] = language
        }

        context.getSharedPreferences("settings", Context.MODE_PRIVATE)
            .edit()
            .putString("app_language", language)
            .apply()
    }
}