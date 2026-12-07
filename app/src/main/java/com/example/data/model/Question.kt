package com.example.data.model

enum class Topic(
  val id: String,
  val titleEn: String,
  val titleFi: String,
  val descriptionEn: String,
  val descriptionFi: String,
  val iconName: String
) {
  CONSTITUTION_DEMOCRACY(
    id = "constitution",
    titleEn = "Constitution & Democracy",
    titleFi = "Perustuslaki ja demokratia",
    descriptionEn = "Parliament (Eduskunta), President, rule of law & elections",
    descriptionFi = "Eduskunta, presidentti, oikeusvaltio ja vaalit",
    iconName = "account_balance"
  ),
  SOCIETY_SERVICES(
    id = "society",
    titleEn = "Society & Public Services",
    titleFi = "Yhteiskunta ja palvelut",
    descriptionEn = "Welfare, healthcare (Kela), taxes, schooling & equality",
    descriptionFi = "Kela, terveydenhuolto, verot, koulutus ja tasa-arvo",
    iconName = "diversity_3"
  ),
  HISTORY_INDEPENDENCE(
    id = "history",
    titleEn = "History & Independence",
    titleFi = "Historia ja itsenäisyys",
    descriptionEn = "1917 Independence, Winter War & modern milestones",
    descriptionFi = "Vuoden 1917 itsenäistyminen, talvisota ja kehitys",
    iconName = "auto_stories"
  ),
  GEOGRAPHY_NATURE(
    id = "geography",
    titleEn = "Geography & Environment",
    titleFi = "Maantiede ja luonto",
    descriptionEn = "Everyman's right (Jokamiehenoikeus), climate & regions",
    descriptionFi = "Jokamiehenoikeus, vesistöt, ilmasto ja maakunnat",
    iconName = "forest"
  ),
  RIGHTS_DUTIES(
    id = "rights_duties",
    titleEn = "Rights, Duties & Daily Life",
    titleFi = "Oikeudet, velvollisuudet ja arki",
    descriptionEn = "Fundamental rights, national defence & employment norms",
    descriptionFi = "Perusoikeudet, maanpuolustusvelvollisuus ja työelämä",
    iconName = "verified_user"
  );

  companion object {
    fun fromId(id: String): Topic = entries.find { it.id == id } ?: CONSTITUTION_DEMOCRACY
  }
}

data class Question(
  val id: String,
  val topic: Topic,
  val questionEn: String,
  val questionFi: String,
  val optionsEn: List<String>,
  val optionsFi: List<String>,
  val correctIndex: Int,
  val explanationEn: String,
  val explanationFi: String
)

enum class ExamMode {
  QUICK_PRACTICE, // 10 questions
  FULL_MOCK_EXAM, // 20 questions, 30 min timer
  TOPIC_PRACTICE, // All topic questions
  SAVED_QUESTIONS, // User's bookmarked questions
  RETRY_MISSED, // Retrying missed questions from a previous test
  FLASHCARDS // Swipeable 3D flip flashcard mode
}

data class ExamSession(
  val mode: ExamMode,
  val topic: Topic? = null,
  val questions: List<Question>,
  val currentIndex: Int = 0,
  val answers: Map<String, Int> = emptyMap(), // questionId -> selectedOptionIndex
  val bookmarkedIds: Set<String> = emptySet(),
  val timeRemainingSeconds: Int = 1800, // 30 min default for exam
  val isTimed: Boolean = true,
  val isCompleted: Boolean = false
) {
  val currentQuestion: Question?
    get() = questions.getOrNull(currentIndex)

  val answeredCount: Int
    get() = answers.size

  val totalCount: Int
    get() = questions.size

  val isCurrentAnswered: Boolean
    get() = currentQuestion?.let { answers.containsKey(it.id) } ?: false
}

data class ExamResult(
  val id: String,
  val timestamp: Long,
  val modeName: String,
  val topicId: String?,
  val totalQuestions: Int,
  val correctCount: Int,
  val incorrectCount: Int,
  val unansweredCount: Int,
  val scorePercentage: Int,
  val passed: Boolean,
  val missedQuestionIds: List<String>,
  val durationSeconds: Int
)
