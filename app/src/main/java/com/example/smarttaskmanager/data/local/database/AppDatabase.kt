package com.example.smarttaskmanager.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.smarttaskmanager.data.local.converter.PriorityConverter
import com.example.smarttaskmanager.data.local.converter.RepeatDayOfWeekConverter
import com.example.smarttaskmanager.data.local.converter.RepeatTypeConverter
import com.example.smarttaskmanager.data.local.converter.SyncStatusConverter
import com.example.smarttaskmanager.data.local.dao.TaskDao
import com.example.smarttaskmanager.data.local.dao.CategoryDao
import com.example.smarttaskmanager.data.local.entity.TaskEntity
import com.example.smarttaskmanager.data.local.entity.CategoryEntity

@Database(
    entities = [TaskEntity::class, CategoryEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(
    PriorityConverter::class,
    SyncStatusConverter::class,
    RepeatTypeConverter::class,
    RepeatDayOfWeekConverter::class
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    abstract fun categoryDao(): CategoryDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {

            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smart_task_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}