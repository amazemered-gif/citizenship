package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.NordicPrimaryButton
import com.example.ui.components.NordicSecondaryButton
import com.example.ui.components.OptionCard
import com.example.ui.components.SimpleProgressBar
import com.example.ui.components.TinderFlashcardDeck
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicErrorRed
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSkyBlue
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.ExamViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExamScreen(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val session by viewModel.activeSession.collectAsState()
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()
  val isFlashcardMode by viewModel.isFlashcardMode.collectAsState()

  var showExitDialog by remember { mutableStateOf(false) }
  var showQuestionSheet by remember { mutableStateOf(false) }
  val sheetState = rememberModalBottomSheetState()
  val scope = rememberCoroutineScope()

  BackHandler {
    showExitDialog = true
  }

  val activeSession = session
  if (activeSession == null) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
      Text("No active session")
    }
    return
  }

  val currentQuestion = activeSession.currentQuestion
  if (currentQuestion == null) return

  val questionNumber = activeSession.currentIndex + 1
  val totalQuestions = activeSession.questions.size
  val progress = (questionNumber.toFloat() / totalQuestions.toFloat()).coerceIn(0f, 1f)

  val isBookmarked = activeSession.bookmarkedIds.contains(currentQuestion.id)
  val selectedAnswer = activeSession.answers[currentQuestion.id]

  val minutes = activeSession.timeRemainingSeconds / 60
  val seconds = activeSession.timeRemainingSeconds % 60
  val timerText = String.format("%02d:%02d", minutes, seconds)
  val isTimeLow = activeSession.isTimed && activeSession.timeRemainingSeconds < 120

  val scrollState = rememberScrollState()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Top Bar: Exit button, Question Counter, Mode Switcher, Timer, Bookmark
    Surface(
      color = MaterialTheme.colorScheme.surface,
      tonalElevation = 1.dp
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 10.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Exit button
          IconButton(
            onClick = { showExitDialog = true },
            modifier = Modifier
              .size(40.dp)
              .testTag("exit_exam_button")
          ) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Exit practice",
              tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          // Center: Question Counter pill & Mode toggle
          Row(verticalAlignment = Alignment.CenterVertically) {
            // Counter pill with jump drawer button
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = NordicIceBlue,
              modifier = Modifier
                .clickable { showQuestionSheet = true }
                .testTag("question_overview_pill")
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.GridView,
                  contentDescription = "All questions",
                  tint = NordicPrimary,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isFinnish) "$questionNumber / $totalQuestions" else "Q $questionNumber of $totalQuestions",
                  style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                  ),
                  color = NordicPrimary
                )
              }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Mode switcher pill (Quiz vs Flashcard)
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = if (isFlashcardMode) NordicWarmCream else MaterialTheme.colorScheme.surfaceVariant,
              modifier = Modifier
                .clickable { viewModel.toggleFlashcardMode() }
                .testTag("mode_toggle_pill")
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = if (isFlashcardMode) Icons.Default.Flip else Icons.Default.ListAlt,
                  contentDescription = null,
                  tint = if (isFlashcardMode) Color(0xFF8B5E00) else MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isFlashcardMode)
                    (if (isFinnish) "Kortti" else "Flashcard")
                  else
                    (if (isFinnish) "Valinta" else "Quiz"),
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = if (isFlashcardMode) Color(0xFF8B5E00) else MaterialTheme.colorScheme.onSurfaceVariant
                )
              }
            }
          }

          // Right side controls: Timer & Bookmark
          Row(verticalAlignment = Alignment.CenterVertically) {
            if (activeSession.isTimed) {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isTimeLow) Color(0xFFFFEBEE) else NordicWarmCream,
                modifier = Modifier.padding(end = 4.dp)
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Icon(
                    imageVector = Icons.Default.Timer,
                    contentDescription = null,
                    tint = if (isTimeLow) NordicErrorRed else NordicDeepSlate,
                    modifier = Modifier.size(14.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = timerText,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (isTimeLow) NordicErrorRed else NordicDeepSlate
                  )
                }
              }
            }

            // Subtle Bookmark / Review later control
            IconButton(
              onClick = { viewModel.toggleCurrentBookmark() },
              modifier = Modifier
                .size(40.dp)
                .testTag("bookmark_button")
            ) {
              Icon(
                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                contentDescription = if (isBookmarked) "Bookmarked" else "Review later",
                tint = if (isBookmarked) Color(0xFFD68B00) else MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Clean Progress Bar
        SimpleProgressBar(
          progress = progress,
          color = NordicSkyBlue
        )
      }
    }

    if (isFlashcardMode) {
      // FLASHCARD MODE (Swipeable 3D Flip Card with Next & Previous controls)
      TinderFlashcardDeck(
        question = currentQuestion,
        questionNumber = questionNumber,
        totalQuestions = totalQuestions,
        isBookmarked = isBookmarked,
        isFinnish = isFinnish,
        selectedAnswer = selectedAnswer,
        onSelectAnswer = { optionIndex ->
          viewModel.selectAnswer(currentQuestion.id, optionIndex)
        },
        onToggleBookmark = { viewModel.toggleCurrentBookmark() },
        onNext = {
          if (activeSession.currentIndex == totalQuestions - 1) {
            viewModel.finishExam()
          } else {
            viewModel.nextQuestion()
          }
        },
        onPrevious = { viewModel.previousQuestion() },
        modifier = Modifier.weight(1f)
      )
    } else {
      // QUIZ MULTIPLE CHOICE MODE (Readable question + spacious option cards)
      Column(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth()
          .verticalScroll(scrollState)
          .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        // Topic badge & Language subtitle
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
              text = if (isFinnish) currentQuestion.topic.titleFi else currentQuestion.topic.titleEn,
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
              color = NordicPrimary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            // Language selector: when content is in English show FI, when in Finnish show EN
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = NordicIceBlue,
              modifier = Modifier
                .clickable { viewModel.toggleLanguage() }
                .testTag("exam_language_toggle")
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.Translate,
                  contentDescription = if (isFinnish) "Switch to English" else "Vaihda suomeksi (Switch to Finnish)",
                  tint = NordicPrimary,
                  modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isFinnish) "EN" else "FI",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = NordicPrimary
                )
              }
            }

            if (isBookmarked) {
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = if (isFinnish) "Tallennettu" else "Marked for review",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFB57400)
              )
            }
          }
        }

        // Large, readable question text
        Text(
          text = if (isFinnish) currentQuestion.questionFi else currentQuestion.questionEn,
          style = MaterialTheme.typography.headlineSmall.copy(
            fontWeight = FontWeight.SemiBold,
            lineHeight = 28.sp
          ),
          color = MaterialTheme.colorScheme.onBackground,
          modifier = Modifier.testTag("question_text")
        )

        // Secondary language translation hint (subtle, non-intrusive)
        val translationHint = if (isFinnish) currentQuestion.questionEn else currentQuestion.questionFi
        Text(
          text = translationHint,
          style = MaterialTheme.typography.bodySmall.copy(
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
            lineHeight = 18.sp
          ),
          color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f)
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Spacious answer options with clear states
        val options = if (isFinnish) currentQuestion.optionsFi else currentQuestion.optionsEn
        val optionLetters = listOf("A", "B", "C", "D")

        options.forEachIndexed { index, optionText ->
          val letter = optionLetters.getOrElse(index) { "${index + 1}" }
          val isSelected = selectedAnswer == index

          OptionCard(
            optionLetter = letter,
            optionText = optionText,
            isSelected = isSelected,
            onClick = {
              viewModel.selectAnswer(currentQuestion.id, index)
            },
            testTag = "option_${letter.lowercase()}"
          )
        }

        Spacer(modifier = Modifier.height(12.dp))
      }

      // Consistent Bottom Controls Area: Previous and Next / Finish
      Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Previous Button
          NordicSecondaryButton(
            text = if (isFinnish) "Edellinen" else "Previous",
            onClick = { viewModel.previousQuestion() },
            icon = Icons.AutoMirrored.Filled.ArrowBack,
            modifier = Modifier.weight(1f),
            testTag = "prev_question_button"
          )

          // Next / Finish Button
          val isLast = activeSession.currentIndex == totalQuestions - 1
          NordicPrimaryButton(
            text = if (isLast) (if (isFinnish) "Valmis" else "Finish") else (if (isFinnish) "Seuraava" else "Next"),
            onClick = {
              if (isLast) {
                viewModel.finishExam()
              } else {
                viewModel.nextQuestion()
              }
            },
            icon = if (!isLast) Icons.AutoMirrored.Filled.ArrowForward else null,
            modifier = Modifier.weight(1f),
            testTag = if (isLast) "finish_exam_button" else "next_question_button"
          )
        }
      }
    }
  }

  // Question navigation sheet (quick jump to any question)
  if (showQuestionSheet) {
    ModalBottomSheet(
      onDismissRequest = { showQuestionSheet = false },
      sheetState = sheetState
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 12.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = if (isFinnish) "Kaikki kysymykset" else "All questions overview",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
          )
          Text(
            text = "${activeSession.answeredCount} / $totalQuestions answered",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Grid of questions
        LazyVerticalGrid(
          columns = GridCells.Fixed(5),
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
        ) {
          itemsIndexed(activeSession.questions) { index, q ->
            val isCurrent = index == activeSession.currentIndex
            val isAnswered = activeSession.answers.containsKey(q.id)
            val isQBookmarked = activeSession.bookmarkedIds.contains(q.id)

            val (bg, txtColor) = when {
              isCurrent -> NordicPrimary to Color.White
              isAnswered -> NordicSoftGreen to Color(0xFF164728)
              else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
            }

            Box(
              modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(bg)
                .clickable {
                  viewModel.jumpToQuestion(index)
                  scope.launch { sheetState.hide() }.invokeOnCompletion {
                    showQuestionSheet = false
                  }
                },
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = "${index + 1}",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = txtColor
              )
              if (isQBookmarked) {
                Box(
                  modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE5A100))
                    .align(Alignment.TopEnd)
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }

  // Confirm Exit Dialog
  if (showExitDialog) {
    AlertDialog(
      onDismissRequest = { showExitDialog = false },
      title = {
        Text(
          text = if (isFinnish) "Keskeytetäänkö harjoitus?" else "Exit practice session?",
          style = MaterialTheme.typography.titleLarge
        )
      },
      text = {
        Text(
          text = if (isFinnish)
            "Voit lopettaa nyt ja tallentaa tuloksen tai poistua etusivulle."
          else
            "You can finish now to view your score or discard this session."
        )
      },
      confirmButton = {
        TextButton(
          onClick = {
            showExitDialog = false
            viewModel.finishExam()
          }
        ) {
          Text(if (isFinnish) "Lopeta ja tarkista" else "Finish & view score")
        }
      },
      dismissButton = {
        TextButton(
          onClick = {
            showExitDialog = false
            viewModel.cancelExam()
          }
        ) {
          Text(
            text = if (isFinnish) "Hylkää ja poistu" else "Discard",
            color = NordicErrorRed
          )
        }
      }
    )
  }
}
