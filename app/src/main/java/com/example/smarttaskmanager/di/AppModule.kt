//package com.example.smarttaskmanager.di
//
//import android.content.Context
//import androidx.room.Room
//import com.example.smarttaskmanager.data.local.database.AppDatabase
//import com.example.smarttaskmanager.data.repository.CategoryRepositoryImpl
//import com.example.smarttaskmanager.data.repository.TaskRepositoryImpl
//import com.example.smarttaskmanager.domain.repository.CategoryRepository
//import com.example.smarttaskmanager.domain.repository.TaskRepository
//import dagger.Binds
//import dagger.Module
//import dagger.Provides
//import dagger.hilt.InstallIn
//import dagger.hilt.android.qualifiers.ApplicationContext
//import dagger.hilt.components.SingletonComponent
//import javax.inject.Singleton
//
//@Module
//@InstallIn(SingletonComponent::class)
//abstract class AppModule {
//
//    @Provides
//    @Singleton
//    fun provideDatabase(
//        @ApplicationContext context: Context
//    ): AppDatabase {
//        return Room.databaseBuilder(
//            context,
//            AppDatabase::class.java,
//            "task_db"
//        )
//            .fallbackToDestructiveMigration()
//            .build()
//    }
//
//    @Provides
//    fun provideTaskDao(database: AppDatabase) = database.taskDao()
//
//    @Provides
//    fun provideCategoryDao(database: AppDatabase) = database.categoryDao()
//
//    @Binds
//    @Singleton
//    abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository
//
//    @Binds
//    @Singleton
//    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
//}