package com.example.smarttaskmanager.data.local.converter

import androidx.room.TypeConverter
import com.example.smarttaskmanager.domain.model.SyncStatus

class SyncStatusConverter {

    @TypeConverter
    fun fromSyncStatus(syncStatus: SyncStatus): Int {
        return syncStatus.value
    }

    @TypeConverter
    fun toSyncStatus(value: Int): SyncStatus {
        return SyncStatus.fromValue(value)
    }
}