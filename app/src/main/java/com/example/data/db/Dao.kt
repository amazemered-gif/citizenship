package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedQuestionDao {
  @Query("SELECT questionId FROM saved_questions ORDER BY savedAt DESC")
  fun getAllSavedQuestionIds(): Flow<List<String>>

  @Query("SELECT EXISTS(SELECT 1 FROM saved_questions WHERE questionId = :questionId)")
  suspend fun isBookmarked(questionId: String): Boolean

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertBookmark(entity: SavedQuestionEntity)

  @Query("DELETE FROM saved_questions WHERE questionId = :questionId")
  suspend fun deleteBookmark(questionId: String)
}

@Dao
interface ResultHistoryDao {
  @Query("SELECT * FROM result_history ORDER BY timestamp DESC")
  fun getAllResults(): Flow<List<ResultHistoryEntity>>

  @Query("SELECT * FROM result_history ORDER BY timestamp DESC LIMIT 5")
  fun getRecentResults(): Flow<List<ResultHistoryEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertResult(result: ResultHistoryEntity)

  @Query("DELETE FROM result_history")
  suspend fun clearHistory()
}

@Dao
interface UserStatsDao {
  @Query("SELECT * FROM user_stats WHERE id = 1")
  fun getUserStats(): Flow<UserStatsEntity?>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertOrUpdateStats(stats: UserStatsEntity)
}
