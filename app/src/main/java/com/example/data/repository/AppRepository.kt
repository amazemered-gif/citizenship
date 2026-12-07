package com.example.data.repository

import com.example.data.db.AppDatabase
import com.example.data.db.ResultHistoryEntity
import com.example.data.db.SavedQuestionEntity
import com.example.data.db.UserStatsEntity
import com.example.data.model.ExamResult
import com.example.data.model.Question
import com.example.data.model.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class AppRepository(private val database: AppDatabase) {
  private val savedDao = database.savedQuestionDao()
  private val resultDao = database.resultHistoryDao()
  private val statsDao = database.userStatsDao()

  val savedQuestionIds: Flow<List<String>> = savedDao.getAllSavedQuestionIds()

  val savedQuestions: Flow<List<Question>> = savedDao.getAllSavedQuestionIds().map { ids ->
    QuestionBank.getQuestionsByIds(ids)
  }

  val recentResults: Flow<List<ExamResult>> = resultDao.getRecentResults().map { list ->
    list.map { it.toExamResult() }
  }

  val allResults: Flow<List<ExamResult>> = resultDao.getAllResults().map { list ->
    list.map { it.toExamResult() }
  }

  val userStats: Flow<UserStatsEntity?> = statsDao.getUserStats()

  suspend fun toggleBookmark(questionId: String): Boolean {
    val isBookmarked = savedDao.isBookmarked(questionId)
    if (isBookmarked) {
      savedDao.deleteBookmark(questionId)
      return false
    } else {
      savedDao.insertBookmark(SavedQuestionEntity(questionId = questionId))
      return true
    }
  }

  suspend fun saveExamResult(result: ExamResult) {
    val entity = ResultHistoryEntity(
      id = result.id,
      timestamp = result.timestamp,
      modeName = result.modeName,
      topicId = result.topicId,
      totalQuestions = result.totalQuestions,
      correctCount = result.correctCount,
      incorrectCount = result.incorrectCount,
      unansweredCount = result.unansweredCount,
      scorePercentage = result.scorePercentage,
      passed = result.passed,
      missedQuestionIdsJoined = result.missedQuestionIds.joinToString(","),
      durationSeconds = result.durationSeconds
    )
    resultDao.insertResult(entity)

    // Update study stats
    val currentStats = statsDao.getUserStats().firstOrNull() ?: UserStatsEntity()
    val updatedStats = currentStats.copy(
      totalQuestionsAnswered = currentStats.totalQuestionsAnswered + result.totalQuestions,
      totalExamsCompleted = currentStats.totalExamsCompleted + 1,
      lastPracticeTimestamp = System.currentTimeMillis(),
      lastTopicId = result.topicId ?: currentStats.lastTopicId
    )
    statsDao.insertOrUpdateStats(updatedStats)
  }

  private fun ResultHistoryEntity.toExamResult(): ExamResult {
    return ExamResult(
      id = this.id,
      timestamp = this.timestamp,
      modeName = this.modeName,
      topicId = this.topicId,
      totalQuestions = this.totalQuestions,
      correctCount = this.correctCount,
      incorrectCount = this.incorrectCount,
      unansweredCount = this.unansweredCount,
      scorePercentage = this.scorePercentage,
      passed = this.passed,
      missedQuestionIds = if (this.missedQuestionIdsJoined.isBlank()) emptyList() else this.missedQuestionIdsJoined.split(","),
      durationSeconds = this.durationSeconds
    )
  }
}
