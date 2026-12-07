package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Diversity3
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Topic
import com.example.data.repository.QuestionBank
import com.example.ui.components.NordicCard
import com.example.ui.components.NordicPrimaryButton
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.ExamViewModel

@Composable
fun TopicsScreen(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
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
        text = if (isFinnish) "Kansalaisuuskokeen aihealueet" else "Civic Knowledge Topics",
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = if (isFinnish)
          "Harjoittele virallisia aihealueita omaan tahtiisi ilman aikarajaa."
        else
          "Practice official citizenship test topics at your own pace without timer pressure.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    items(Topic.entries) { topic ->
      val icon = when (topic) {
        Topic.CONSTITUTION_DEMOCRACY -> Icons.Default.AccountBalance
        Topic.SOCIETY_SERVICES -> Icons.Default.Diversity3
        Topic.HISTORY_INDEPENDENCE -> Icons.Default.AutoStories
        Topic.GEOGRAPHY_NATURE -> Icons.Default.Forest
        Topic.RIGHTS_DUTIES -> Icons.Default.VerifiedUser
      }

      val questions = QuestionBank.getQuestionsForTopic(topic)

      NordicCard(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("topic_card_${topic.id}")
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(NordicIceBlue),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NordicPrimary,
                modifier = Modifier.size(26.dp)
              )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isFinnish) topic.titleFi else topic.titleEn,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
              )
              Text(
                text = "${questions.size} ${if (isFinnish) "kysymystä" else "questions"}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }

            Surface(
              color = NordicWarmCream,
              shape = RoundedCornerShape(8.dp)
            ) {
              Text(
                text = if (isFinnish) "Osa-alue" else "Module",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = NordicDeepSlate,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = if (isFinnish) topic.descriptionFi else topic.descriptionEn,
            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 20.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )

          Spacer(modifier = Modifier.height(16.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            NordicPrimaryButton(
              text = if (isFinnish) "Harjoitus" else "Practice",
              onClick = { viewModel.startTopicPractice(topic) },
              icon = Icons.Default.PlayArrow,
              modifier = Modifier.weight(1.1f),
              testTag = "start_topic_${topic.id}"
            )

            com.example.ui.components.NordicSecondaryButton(
              text = if (isFinnish) "Kortit" else "Flashcards",
              onClick = { viewModel.startFlashcards(topic) },
              icon = Icons.Default.Flip,
              modifier = Modifier.weight(0.9f),
              testTag = "flashcards_topic_${topic.id}"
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
