package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [
    SavedQuestionEntity::class,
    ResultHistoryEntity::class,
    UserStatsEntity::class
  ],
  version = 1,
  exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun savedQuestionDao(): SavedQuestionDao
  abstract fun resultHistoryDao(): ResultHistoryDao
  abstract fun userStatsDao(): UserStatsDao

  companion object {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
          context.applicationContext,
          AppDatabase::class.java,
          "suomikoe_database"
        ).fallbackToDestructiveMigration()
         .build()
        INSTANCE = instance
        instance
      }
    }
  }
}
