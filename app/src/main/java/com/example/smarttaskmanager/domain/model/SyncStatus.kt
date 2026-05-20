package com.example.smarttaskmanager.domain.model

enum class SyncStatus(val value: Int) {
    SYNCED(0),
    PENDING_CREATE(1),
    PENDING_UPDATE(2),
    PENDING_DELETE(3);

    companion object {
        fun fromValue(value: Int): SyncStatus {
            return entries.find { it.value == value } ?: SYNCED
        }
    }
}