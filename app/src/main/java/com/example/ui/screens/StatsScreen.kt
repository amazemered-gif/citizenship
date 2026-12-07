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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.School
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.QuestionBank
import com.example.ui.components.NordicCard
import com.example.ui.components.SimpleProgressBar
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.ExamViewModel

@Composable
fun StatsScreen(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val userStats by viewModel.userStats.collectAsState()
  val allResults by viewModel.allResults.collectAsState()
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()

  val totalAnswered = userStats?.totalQuestionsAnswered ?: 0
  val examsCompleted = userStats?.totalExamsCompleted ?: 0
  val streak = userStats?.currentStreakDays ?: 1

  val passedExams = allResults.count { it.passed }
  val avgScore = if (allResults.isNotEmpty()) {
    allResults.map { it.scorePercentage }.average().toInt()
  } else 0

  val readiness = (avgScore * 0.7 + (totalAnswered.coerceAtMost(50) * 0.6)).toInt().coerceIn(0, 100)

  LazyColumn(
    modifier = modifier
      .fillMaxSize()
      .padding(horizontal = 20.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Spacer(modifier = Modifier.height(8.dp))
      Text(
        text = if (isFinnish) "Oppimisen tilastot" else "Learning Progress & Stats",
        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onBackground
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = if (isFinnish)
          "Seuraa kehittymistäsi kohti Suomen kansalaisuuskokeen suorittamista."
        else
          "Track your readiness for the Finnish citizenship civic examination.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }

    // Readiness Gauge Card
    item {
      NordicCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = NordicIceBlue.copy(alpha = 0.5f)
      ) {
        Column(modifier = Modifier.padding(20.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text(
                text = if (isFinnish) "Kansalaisuuskoe-valmius" else "Exam Readiness Score",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = NordicDeepSlate
              )
              Text(
                text = if (readiness >= 75)
                  (if (isFinnish) "Erinomainen taso" else "Ready for exam")
                else if (readiness >= 40)
                  (if (isFinnish) "Hyvässä vauhdissa" else "Good progress")
                else
                  (if (isFinnish) "Aloittelija" else "Getting started"),
                style = MaterialTheme.typography.bodySmall,
                color = NordicPrimary
              )
            }

            Box(
              modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(NordicPrimary),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = "$readiness%",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
              )
            }
          }

          Spacer(modifier = Modifier.height(14.dp))
          SimpleProgressBar(progress = readiness / 100f)
        }
      }
    }

    // Metrics grid (Streak, Questions, Completed exams, Pass rate)
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        StatTile(
          icon = Icons.Default.LocalFireDepartment,
          iconColor = Color(0xFFFF9500),
          title = "$streak ${if (isFinnish) "pv" else "days"}",
          subtitle = if (isFinnish) "Putki" else "Study streak",
          modifier = Modifier.weight(1f)
        )
        StatTile(
          icon = Icons.Default.School,
          iconColor = NordicPrimary,
          title = "$totalAnswered",
          subtitle = if (isFinnish) "Vastattua" else "Questions done",
          modifier = Modifier.weight(1f)
        )
      }
    }

    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        StatTile(
          icon = Icons.Default.MilitaryTech,
          iconColor = NordicSuccessGreen,
          title = "$examsCompleted",
          subtitle = if (isFinnish) "Koetta tehty" else "Exams taken",
          modifier = Modifier.weight(1f)
        )
        StatTile(
          icon = Icons.Default.CheckCircle,
          iconColor = NordicPrimary,
          title = if (examsCompleted > 0) "$passedExams / $examsCompleted" else "0",
          subtitle = if (isFinnish) "Läpäisty" else "Passed",
          modifier = Modifier.weight(1f)
        )
      }
    }

    // History section
    if (allResults.isNotEmpty()) {
      item {
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = if (isFinnish) "Koehistoria" else "Past exam sessions",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground
        )
      }

      items(allResults) { res ->
        RecentResultCard(
          result = res,
          onReview = { viewModel.navigateTo(AppScreen.Results(res)) }
        )
      }
    }

    item {
      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}

@Composable
fun StatTile(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  iconColor: Color,
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier
) {
  NordicCard(modifier = modifier) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.Center
    ) {
      Box(
        modifier = Modifier
          .size(36.dp)
          .clip(CircleShape)
          .background(iconColor.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = iconColor,
          modifier = Modifier.size(20.dp)
        )
      }
      Spacer(modifier = Modifier.height(10.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}
