package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_questions")
data class SavedQuestionEntity(
  @PrimaryKey val questionId: String,
  val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "result_history")
data class ResultHistoryEntity(
  @PrimaryKey val id: String,
  val timestamp: Long,
  val modeName: String,
  val topicId: String?,
  val totalQuestions: Int,
  val correctCount: Int,
  val incorrectCount: Int,
  val unansweredCount: Int,
  val scorePercentage: Int,
  val passed: Boolean,
  val missedQuestionIdsJoined: String, // comma separated question IDs
  val durationSeconds: Int
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
  @PrimaryKey val id: Int = 1,
  val totalQuestionsAnswered: Int = 0,
  val totalExamsCompleted: Int = 0,
  val currentStreakDays: Int = 1,
  val lastPracticeTimestamp: Long = 0L,
  val lastTopicId: String? = null
)
