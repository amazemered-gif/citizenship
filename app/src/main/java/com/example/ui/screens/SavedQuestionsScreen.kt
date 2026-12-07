package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.NordicCard
import com.example.ui.components.NordicPrimaryButton
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.ExamViewModel

@Composable
fun SavedQuestionsScreen(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val savedQuestions by viewModel.savedQuestions.collectAsState()
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 20.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = if (isFinnish) "Tallennetut kysymykset" else "Saved Questions",
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = if (isFinnish)
          "Tarkastele tai harjoittele kysymyksiä, jotka olet merkinnyt kokeen aikana."
        else
          "Review or practice questions you flagged for extra study during practice.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    if (savedQuestions.isNotEmpty()) {
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          NordicPrimaryButton(
            text = if (isFinnish) "Koe (${savedQuestions.size})" else "Quiz (${savedQuestions.size})",
            onClick = { viewModel.startSavedPractice() },
            icon = Icons.Default.PlayArrow,
            modifier = Modifier.weight(1.1f),
            testTag = "practice_saved_button"
          )

          com.example.ui.components.NordicSecondaryButton(
            text = if (isFinnish) "Kortit" else "Cards",
            onClick = { viewModel.startSavedFlashcards() },
            icon = Icons.Default.Flip,
            modifier = Modifier.weight(0.9f),
            testTag = "flashcards_saved_button"
          )
        }
      }

      items(savedQuestions) { question ->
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
                  text = if (isFinnish) question.topic.titleFi else question.topic.titleEn,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = NordicPrimary,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }

              IconButton(
                onClick = { viewModel.toggleBookmarkForId(question.id) },
                modifier = Modifier.size(36.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Bookmark,
                  contentDescription = "Remove bookmark",
                  tint = Color(0xFFD68B00)
                )
              }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
              text = if (isFinnish) question.questionFi else question.questionEn,
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
              shape = RoundedCornerShape(10.dp),
              color = NordicWarmCream.copy(alpha = 0.7f),
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(10.dp)) {
                Text(
                  text = if (isFinnish) "Oikea vastaus:" else "Correct Answer:",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = NordicPrimary
                )
                val correctOpt = if (isFinnish) question.optionsFi[question.correctIndex] else question.optionsEn[question.correctIndex]
                Text(
                  text = correctOpt,
                  style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                  color = MaterialTheme.colorScheme.onSurface
                )
              }
            }
          }
        }
      }
    } else {
      item {
        NordicCard(
          modifier = Modifier.fillMaxWidth(),
          backgroundColor = MaterialTheme.colorScheme.surface
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Icon(
              imageVector = Icons.Default.BookmarkBorder,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
              modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
              text = if (isFinnish) "Ei vielä tallennettuja kysymyksiä" else "No saved questions yet",
              style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = if (isFinnish)
                "Napauta kirjanmerkkikuvaketta kokeen aikana tallentaaksesi kysymyksiä tähän."
              else
                "Tap the bookmark icon on any question during practice to save it here for later review.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
          }
        }
      }
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}
