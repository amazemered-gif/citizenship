package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.db.UserStatsEntity
import com.example.data.model.ExamMode
import com.example.data.model.ExamResult
import com.example.data.model.ExamSession
import com.example.data.model.Question
import com.example.data.model.Topic
import com.example.data.model.MigriNewsItem
import com.example.data.repository.AppRepository
import com.example.data.repository.MigriNewsRepository
import com.example.data.repository.QuestionBank
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.UUID

sealed class AppScreen {
  object Loading : AppScreen()
  object Home : AppScreen()
  object Topics : AppScreen()
  object SavedQuestions : AppScreen()
  object Stats : AppScreen()
  object Exam : AppScreen()
  data class Results(val result: ExamResult) : AppScreen()
}

data class MigriNewsUiState(
  val isLoading: Boolean = false,
  val news: List<MigriNewsItem> = emptyList(),
  val errorMessage: String? = null
)

data class NewsSummaryDetailState(
  val isLoading: Boolean = false,
  val summaryEn: String = "",
  val summaryFi: String = "",
  val pointsEn: List<String> = emptyList(),
  val pointsFi: List<String> = emptyList(),
  val isFallback: Boolean = false
)

const val FALLBACK_SUMMARY_EN = "A summary isn't available right now. Please read the original article for the full information."
const val FALLBACK_SUMMARY_FI = "Yhteenveto ei ole juuri nyt saatavilla. Lue tarkemmat tiedot alkuperäisestä artikkelista."

class ExamViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = AppRepository(AppDatabase.getDatabase(application))
  private val migriRepository = MigriNewsRepository()

  private val _migriNewsState = MutableStateFlow(MigriNewsUiState(isLoading = true))
  val migriNewsState: StateFlow<MigriNewsUiState> = _migriNewsState.asStateFlow()

  private val _selectedNewsItem = MutableStateFlow<MigriNewsItem?>(null)
  val selectedNewsItem: StateFlow<MigriNewsItem?> = _selectedNewsItem.asStateFlow()

  private val _newsSummaryDetailState = MutableStateFlow(NewsSummaryDetailState())
  val newsSummaryDetailState: StateFlow<NewsSummaryDetailState> = _newsSummaryDetailState.asStateFlow()

  val savedQuestionIds: StateFlow<List<String>> = repository.savedQuestionIds
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val savedQuestions: StateFlow<List<Question>> = repository.savedQuestions
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val recentResults: StateFlow<List<ExamResult>> = repository.recentResults
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val allResults: StateFlow<List<ExamResult>> = repository.allResults
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

  val userStats: StateFlow<UserStatsEntity?> = repository.userStats
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

  private val _currentScreen = MutableStateFlow<AppScreen>(AppScreen.Loading)
  val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

  companion object {
    const val MIN_LOADING_DURATION_MS = 3000L
  }

  init {
    loadMigriNews()
    viewModelScope.launch {
      // Ensure loading screen lasts for at least 3 seconds (3000ms) even on fast connections
      delay(MIN_LOADING_DURATION_MS)
      _currentScreen.value = AppScreen.Home
    }
  }

  fun refreshMigriNews() {
    loadMigriNews()
  }

  private fun loadMigriNews() {
    viewModelScope.launch {
      _migriNewsState.value = _migriNewsState.value.copy(isLoading = true, errorMessage = null)
      val result = migriRepository.fetchCitizenshipNews()
      result.onSuccess { newsList ->
        _migriNewsState.value = MigriNewsUiState(isLoading = false, news = newsList)
      }.onFailure { error ->
        _migriNewsState.value = _migriNewsState.value.copy(
          isLoading = false,
          errorMessage = error.localizedMessage ?: "Failed to load Migri news"
        )
      }
    }
  }

  fun openNewsDetail(item: MigriNewsItem) {
    _selectedNewsItem.value = item
    loadNewsSummary(item)
  }

  fun dismissNewsPanel() {
    _selectedNewsItem.value = null
  }

  private fun loadNewsSummary(item: MigriNewsItem) {
    val hasEn = item.summaryEn.isNotBlank() && item.summaryEn.length >= 25
    val hasFi = item.summaryFi.isNotBlank() && item.summaryFi.length >= 25

    if (hasEn || hasFi) {
      val enSummary = if (hasEn) item.summaryEn else FALLBACK_SUMMARY_EN
      val fiSummary = if (hasFi) item.summaryFi else FALLBACK_SUMMARY_FI
      _newsSummaryDetailState.value = NewsSummaryDetailState(
        isLoading = false,
        summaryEn = enSummary,
        summaryFi = fiSummary,
        pointsEn = splitToPoints(enSummary),
        pointsFi = splitToPoints(fiSummary),
        isFallback = !hasEn && !hasFi
      )
      return
    }

    // If URL is missing or invalid, reliable content cannot be retrieved: set fallback immediately
    if (item.url.isBlank() || !item.url.startsWith("http")) {
      _newsSummaryDetailState.value = NewsSummaryDetailState(
        isLoading = false,
        summaryEn = FALLBACK_SUMMARY_EN,
        summaryFi = FALLBACK_SUMMARY_FI,
        pointsEn = listOf(FALLBACK_SUMMARY_EN),
        pointsFi = listOf(FALLBACK_SUMMARY_FI),
        isFallback = true
      )
      return
    }

    // Second choice: If description is missing/insufficient, retrieve actual article content
    viewModelScope.launch {
      _newsSummaryDetailState.value = NewsSummaryDetailState(isLoading = true)
      val fetched = migriRepository.fetchArticleSummary(item.url)
      if (fetched != null && fetched.first.isNotBlank()) {
        _newsSummaryDetailState.value = NewsSummaryDetailState(
          isLoading = false,
          summaryEn = fetched.first,
          summaryFi = fetched.second,
          pointsEn = splitToPoints(fetched.first),
          pointsFi = splitToPoints(fetched.second),
          isFallback = false
        )
      } else {
        // Fallback message as strictly required
        _newsSummaryDetailState.value = NewsSummaryDetailState(
          isLoading = false,
          summaryEn = FALLBACK_SUMMARY_EN,
          summaryFi = FALLBACK_SUMMARY_FI,
          pointsEn = listOf(FALLBACK_SUMMARY_EN),
          pointsFi = listOf(FALLBACK_SUMMARY_FI),
          isFallback = true
        )
      }
    }
  }

  private fun splitToPoints(text: String): List<String> {
    if (text.isBlank()) return emptyList()
    return text.split(Regex("(?<=[.!?])\\s+"))
      .map { it.trim() }
      .filter { it.isNotBlank() }
  }


  private val _activeSession = MutableStateFlow<ExamSession?>(null)
  val activeSession: StateFlow<ExamSession?> = _activeSession.asStateFlow()

  private val _latestResult = MutableStateFlow<ExamResult?>(null)
  val latestResult: StateFlow<ExamResult?> = _latestResult.asStateFlow()

  private val _isFinnishLanguage = MutableStateFlow(false)
  val isFinnishLanguage: StateFlow<Boolean> = _isFinnishLanguage.asStateFlow()

  private val _isFlashcardMode = MutableStateFlow(false)
  val isFlashcardMode: StateFlow<Boolean> = _isFlashcardMode.asStateFlow()

  private var timerJob: Job? = null
  private var sessionStartTime = 0L

  fun toggleLanguage() {
    _isFinnishLanguage.value = !_isFinnishLanguage.value
  }

  fun toggleFlashcardMode() {
    _isFlashcardMode.value = !_isFlashcardMode.value
  }

  fun setFlashcardMode(enabled: Boolean) {
    _isFlashcardMode.value = enabled
  }

  fun navigateTo(screen: AppScreen) {
    _currentScreen.value = screen
  }

  fun startFullExam() {
    val questions = QuestionBank.getFullExamQuestions(20)
    initSession(
      ExamSession(
        mode = ExamMode.FULL_MOCK_EXAM,
        questions = questions,
        timeRemainingSeconds = 1800, // 30 min
        isTimed = true
      )
    )
  }

  fun startQuickPractice() {
    val questions = QuestionBank.getQuickPracticeQuestions(10)
    initSession(
      ExamSession(
        mode = ExamMode.QUICK_PRACTICE,
        questions = questions,
        timeRemainingSeconds = 900, // 15 min
        isTimed = true
      )
    )
  }

  fun startTopicPractice(topic: Topic) {
    val questions = QuestionBank.getQuestionsForTopic(topic).shuffled()
    initSession(
      ExamSession(
        mode = ExamMode.TOPIC_PRACTICE,
        topic = topic,
        questions = questions,
        timeRemainingSeconds = 1200,
        isTimed = false
      )
    )
  }

  fun startSavedPractice() {
    val currentSaved = savedQuestions.value
    if (currentSaved.isEmpty()) return
    initSession(
      ExamSession(
        mode = ExamMode.SAVED_QUESTIONS,
        questions = currentSaved.shuffled(),
        isTimed = false
      )
    )
  }

  fun startFlashcards(topic: Topic? = null) {
    val questions = if (topic != null) {
      QuestionBank.getQuestionsForTopic(topic).shuffled()
    } else {
      QuestionBank.allQuestions.shuffled()
    }
    _isFlashcardMode.value = true
    initSession(
      ExamSession(
        mode = ExamMode.FLASHCARDS,
        topic = topic,
        questions = questions,
        isTimed = false
      )
    )
  }

  fun startSavedFlashcards() {
    val currentSaved = savedQuestions.value
    if (currentSaved.isEmpty()) return
    _isFlashcardMode.value = true
    initSession(
      ExamSession(
        mode = ExamMode.FLASHCARDS,
        questions = currentSaved.shuffled(),
        isTimed = false
      )
    )
  }

  fun retryMissedQuestions(missedIds: List<String>) {
    val questions = QuestionBank.getQuestionsByIds(missedIds)
    if (questions.isEmpty()) return
    initSession(
      ExamSession(
        mode = ExamMode.RETRY_MISSED,
        questions = questions,
        isTimed = false
      )
    )
  }

  private fun initSession(session: ExamSession) {
    timerJob?.cancel()
    sessionStartTime = System.currentTimeMillis()
    _activeSession.value = session.copy(
      bookmarkedIds = savedQuestionIds.value.toSet()
    )
    _currentScreen.value = AppScreen.Exam

    if (session.isTimed) {
      startTimer()
    }
  }

  private fun startTimer() {
    timerJob = viewModelScope.launch {
      while (isActive) {
        delay(1000)
        val current = _activeSession.value ?: break
        if (current.timeRemainingSeconds <= 1) {
          _activeSession.value = current.copy(timeRemainingSeconds = 0)
          finishExam()
          break
        } else {
          _activeSession.value = current.copy(timeRemainingSeconds = current.timeRemainingSeconds - 1)
        }
      }
    }
  }

  fun selectAnswer(questionId: String, optionIndex: Int) {
    val current = _activeSession.value ?: return
    val updatedAnswers = current.answers.toMutableMap()
    if (updatedAnswers[questionId] == optionIndex) {
      // User tapped the already selected choice -> unclick (deselect)
      updatedAnswers.remove(questionId)
    } else {
      updatedAnswers[questionId] = optionIndex
    }
    _activeSession.value = current.copy(answers = updatedAnswers)
  }

  fun unselectAnswer(questionId: String) {
    val current = _activeSession.value ?: return
    val updatedAnswers = current.answers.toMutableMap()
    updatedAnswers.remove(questionId)
    _activeSession.value = current.copy(answers = updatedAnswers)
  }

  fun nextQuestion() {
    val current = _activeSession.value ?: return
    if (current.currentIndex < current.questions.size - 1) {
      _activeSession.value = current.copy(currentIndex = current.currentIndex + 1)
    }
  }

  fun previousQuestion() {
    val current = _activeSession.value ?: return
    if (current.currentIndex > 0) {
      _activeSession.value = current.copy(currentIndex = current.currentIndex - 1)
    }
  }

  fun jumpToQuestion(index: Int) {
    val current = _activeSession.value ?: return
    if (index in 0 until current.questions.size) {
      _activeSession.value = current.copy(currentIndex = index)
    }
  }

  fun toggleCurrentBookmark() {
    val current = _activeSession.value ?: return
    val question = current.currentQuestion ?: return
    viewModelScope.launch {
      val isNowSaved = repository.toggleBookmark(question.id)
      val updatedSet = current.bookmarkedIds.toMutableSet()
      if (isNowSaved) {
        updatedSet.add(question.id)
      } else {
        updatedSet.remove(question.id)
      }
      _activeSession.value = current.copy(bookmarkedIds = updatedSet)
    }
  }

  fun toggleBookmarkForId(questionId: String) {
    viewModelScope.launch {
      repository.toggleBookmark(questionId)
    }
  }

  fun finishExam() {
    timerJob?.cancel()
    val session = _activeSession.value ?: return
    val durationSeconds = ((System.currentTimeMillis() - sessionStartTime) / 1000).toInt()

    var correct = 0
    var incorrect = 0
    var unanswered = 0
    val missedIds = mutableListOf<String>()

    for (question in session.questions) {
      val userAnswer = session.answers[question.id]
      when {
        userAnswer == null -> {
          unanswered++
          missedIds.add(question.id)
        }
        userAnswer == question.correctIndex -> {
          correct++
        }
        else -> {
          incorrect++
          missedIds.add(question.id)
        }
      }
    }

    val total = session.questions.size
    val percentage = if (total > 0) ((correct.toDouble() / total) * 100).toInt() else 0
    val passed = percentage >= 70

    val modeLabel = when (session.mode) {
      ExamMode.FULL_MOCK_EXAM -> "Full Mock Exam"
      ExamMode.QUICK_PRACTICE -> "Quick Practice"
      ExamMode.TOPIC_PRACTICE -> session.topic?.titleEn ?: "Topic Practice"
      ExamMode.SAVED_QUESTIONS -> "Saved Questions Practice"
      ExamMode.RETRY_MISSED -> "Missed Questions Retry"
      ExamMode.FLASHCARDS -> "Flashcards Study"
    }

    val result = ExamResult(
      id = UUID.randomUUID().toString(),
      timestamp = System.currentTimeMillis(),
      modeName = modeLabel,
      topicId = session.topic?.id,
      totalQuestions = total,
      correctCount = correct,
      incorrectCount = incorrect,
      unansweredCount = unanswered,
      scorePercentage = percentage,
      passed = passed,
      missedQuestionIds = missedIds,
      durationSeconds = durationSeconds
    )

    _latestResult.value = result
    _activeSession.value = null

    viewModelScope.launch {
      repository.saveExamResult(result)
    }

    _currentScreen.value = AppScreen.Results(result)
  }

  fun cancelExam() {
    timerJob?.cancel()
    _activeSession.value = null
    _currentScreen.value = AppScreen.Home
  }

  override fun onCleared() {
    super.onCleared()
    timerJob?.cancel()
  }
}
