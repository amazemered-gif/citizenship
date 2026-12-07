package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ExamResult
import com.example.data.model.Question
import com.example.data.repository.QuestionBank
import com.example.ui.components.NordicCard
import com.example.ui.components.NordicPrimaryButton
import com.example.ui.components.NordicSecondaryButton
import com.example.ui.components.OptionCard
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicErrorRed
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.ExamViewModel

@Composable
fun ResultsScreen(
  result: ExamResult,
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()
  val savedQuestionIds by viewModel.savedQuestionIds.collectAsState()

  // Track expanded question explanations
  val expandedState = remember { mutableStateMapOf<String, Boolean>() }

  BackHandler {
    viewModel.navigateTo(AppScreen.Home)
  }

  // Get question objects for review
  val questions = remember(result) {
    QuestionBank.allQuestions.filter {
      // In exam/practice results, we check questions relevant to this result
      true
    }
  }

  val hasMissedQuestions = result.missedQuestionIds.isNotEmpty()

  val (headline, subtitle) = when {
    result.passed -> {
      if (isFinnish) {
        "Hyvää työtä! Läpäisit kokeen." to "Olet saavuttanut vaaditun 70 % tason. Yhteiskuntatietosi ovat vahvalla pohjalla."
      } else {
        "Well done! You passed." to "You achieved the 70% passing threshold required for citizenship civics mastery."
      }
    }
    result.scorePercentage >= 50 -> {
      if (isFinnish) {
        "Hyvä yritys! Lähellä rajaa." to "Sait ${result.scorePercentage} %. Kertaa väärin menneet kysymykset saavuttaaksesi 70 % rajan."
      } else {
        "Good effort! Almost there." to "You scored ${result.scorePercentage}%. Reviewing the missed questions below will help you pass."
      }
    }
    else -> {
      if (isFinnish) {
        "Jatka harjoittelua!" to "Suomen yhteiskuntajärjestelmässä on paljon yksityiskohtia. Toisto tekee mestarin!"
      } else {
        "Keep practicing!" to "Finnish governance has specific nuances. Retrying missed topics will build your confidence."
      }
    }
  }

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 20.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Spacer(modifier = Modifier.height(8.dp))
      // Back to Home header
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(
          onClick = { viewModel.navigateTo(AppScreen.Home) },
          modifier = Modifier.size(40.dp)
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back to home"
          )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = if (isFinnish) "Kokeen tulos" else "Practice Results",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
        )
      }
    }

    // Prominent Score & Status Card
    item {
      NordicCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = if (result.passed) NordicSoftGreen.copy(alpha = 0.4f) else NordicWarmCream.copy(alpha = 0.6f)
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          // Circular Score Badge
          Box(
            modifier = Modifier
              .size(92.dp)
              .clip(CircleShape)
              .background(if (result.passed) NordicSuccessGreen else NordicDeepSlate),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = "${result.scorePercentage}%",
                style = MaterialTheme.typography.headlineLarge.copy(
                  fontWeight = FontWeight.Bold,
                  fontSize = 32.sp
                ),
                color = Color.White
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          Text(
            text = headline,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
          )

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
          )

          Spacer(modifier = Modifier.height(20.dp))

          // Breakdown Chips: Correct, Incorrect, Unanswered
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
          ) {
            ScoreCountItem(
              count = result.correctCount,
              label = if (isFinnish) "Oikein" else "Correct",
              color = NordicSuccessGreen,
              bgColor = NordicSoftGreen
            )
            ScoreCountItem(
              count = result.incorrectCount,
              label = if (isFinnish) "Väärin" else "Incorrect",
              color = NordicErrorRed,
              bgColor = Color(0xFFFFECEC)
            )
            ScoreCountItem(
              count = result.unansweredCount,
              label = if (isFinnish) "Vastaamatta" else "Skipped",
              color = NordicDeepSlate,
              bgColor = NordicIceBlue
            )
          }
        }
      }
    }

    // Action Buttons: Retry missed questions & Start new session
    item {
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        if (hasMissedQuestions) {
          NordicPrimaryButton(
            text = if (isFinnish) "Kertaa väärin menneet (${result.missedQuestionIds.size})" else "Retry missed questions (${result.missedQuestionIds.size})",
            onClick = { viewModel.retryMissedQuestions(result.missedQuestionIds) },
            icon = Icons.Default.Replay,
            modifier = Modifier.fillMaxWidth(),
            testTag = "retry_missed_button"
          )
        }

        NordicSecondaryButton(
          text = if (isFinnish) "Uusi harjoituskerta" else "Start new practice session",
          onClick = { viewModel.startQuickPractice() },
          icon = Icons.Default.Home,
          modifier = Modifier.fillMaxWidth(),
          testTag = "new_practice_session_button"
        )
      }
    }

    // Explanations and Question Review
    item {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isFinnish) "Kysymysten tarkastelu" else "Review questions & explanations",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground
        )
      }
    }

    // Render questions that were missed first or all questions in session
    val reviewQuestionList = QuestionBank.getQuestionsByIds(result.missedQuestionIds).ifEmpty {
      QuestionBank.allQuestions.take(result.totalQuestions)
    }

    itemsIndexed(reviewQuestionList) { idx, question ->
      val isExpanded = expandedState[question.id] ?: true
      val isSaved = savedQuestionIds.contains(question.id)

      QuestionReviewCard(
        questionNumber = idx + 1,
        question = question,
        isFinnish = isFinnish,
        isExpanded = isExpanded,
        isSaved = isSaved,
        onToggleExpand = {
          expandedState[question.id] = !isExpanded
        },
        onToggleBookmark = {
          viewModel.toggleBookmarkForId(question.id)
        }
      )
    }

    item {
      Spacer(modifier = Modifier.height(24.dp))
    }
  }
}

@Composable
fun ScoreCountItem(
  count: Int,
  label: String,
  color: Color,
  bgColor: Color
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = bgColor
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(
        text = "$count",
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = color
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
        color = color.copy(alpha = 0.85f)
      )
    }
  }
}

@Composable
fun QuestionReviewCard(
  questionNumber: Int,
  question: Question,
  isFinnish: Boolean,
  isExpanded: Boolean,
  isSaved: Boolean,
  onToggleExpand: () -> Unit,
  onToggleBookmark: () -> Unit
) {
  NordicCard(
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = NordicIceBlue
        ) {
          Text(
            text = "Q$questionNumber · ${if (isFinnish) question.topic.titleFi else question.topic.titleEn}",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = NordicPrimary,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onToggleBookmark,
            modifier = Modifier.size(36.dp)
          ) {
            Icon(
              imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
              contentDescription = "Save question",
              tint = if (isSaved) Color(0xFFD68B00) else MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          IconButton(
            onClick = onToggleExpand,
            modifier = Modifier.size(36.dp)
          ) {
            Icon(
              imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
              contentDescription = "Toggle explanation"
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = if (isFinnish) question.questionFi else question.questionEn,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        color = MaterialTheme.colorScheme.onSurface
      )

      AnimatedVisibility(visible = isExpanded) {
        Column(modifier = Modifier.padding(top = 12.dp)) {
          val options = if (isFinnish) question.optionsFi else question.optionsEn
          val letters = listOf("A", "B", "C", "D")

          // Show correct answer option
          options.forEachIndexed { index, opt ->
            val isCorrect = index == question.correctIndex
            OptionCard(
              optionLetter = letters.getOrElse(index) { "$index" },
              optionText = opt,
              isSelected = false,
              isReviewMode = true,
              isCorrect = isCorrect,
              onClick = {},
              modifier = Modifier.padding(vertical = 4.dp)
            )
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Educational explanation
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = NordicIceBlue.copy(alpha = 0.7f),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Text(
                text = if (isFinnish) "Selitys / Yhteiskuntatieto:" else "Explanation & Official Context:",
                style = MaterialTheme.typography.labelMedium.copy(
                  fontWeight = FontWeight.Bold,
                  color = NordicPrimary
                )
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = if (isFinnish) question.explanationFi else question.explanationEn,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
                color = NordicDeepSlate
              )
            }
          }
        }
      }
    }
  }
}
