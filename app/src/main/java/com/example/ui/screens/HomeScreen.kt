package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ExamResult
import com.example.data.model.MigriNewsItem
import com.example.data.repository.QuestionBank
import com.example.ui.components.NordicCard
import com.example.ui.components.NordicPrimaryButton
import com.example.ui.components.NordicSecondaryButton
import com.example.ui.components.SimpleProgressBar
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicErrorRed
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSkyBlue
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.ExamViewModel
import com.example.ui.viewmodel.NewsSummaryDetailState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val userStats by viewModel.userStats.collectAsState()
  val recentResults by viewModel.recentResults.collectAsState()
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()
  val newsState by viewModel.migriNewsState.collectAsState()
  val selectedNewsItem by viewModel.selectedNewsItem.collectAsState()
  val summaryState by viewModel.newsSummaryDetailState.collectAsState()

  // Handle system back to dismiss expanded news panel if open
  BackHandler(enabled = selectedNewsItem != null) {
    viewModel.dismissNewsPanel()
  }

  val totalBankCount = QuestionBank.allQuestions.size
  val answeredCount = userStats?.totalQuestionsAnswered ?: 0
  val streak = userStats?.currentStreakDays ?: 1
  val hasProgress = answeredCount > 0

  Box(modifier = modifier.fillMaxSize()) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 20.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
    item {
      Spacer(modifier = Modifier.height(8.dp))
      // Top header with Language Switcher and Friendly greeting
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = if (isFinnish) "Moi! Valmiina harjoittelemaan?" else "Moi! Ready to practice?",
            style = MaterialTheme.typography.headlineMedium.copy(
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onBackground
            )
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = if (isFinnish)
              "Suomen kansalaisuuskoe ja yhteiskuntatieto"
            else
              "Finnish citizenship test & civics prep",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Language toggle (when content is in English show FI, when in Finnish show EN)
        FilterChip(
          selected = true,
          onClick = { viewModel.toggleLanguage() },
          label = {
            Text(
              text = if (isFinnish) "EN" else "FI",
              fontWeight = FontWeight.Bold
            )
          },
          leadingIcon = {
            Icon(
              imageVector = Icons.Default.Translate,
              contentDescription = if (isFinnish) "Switch to English" else "Vaihda suomeksi (Switch to Finnish)",
              modifier = Modifier.size(16.dp)
            )
          },
          shape = RoundedCornerShape(20.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = NordicPrimary,
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
          ),
          modifier = Modifier.testTag("language_toggle_chip")
        )
      }
    }

    // Hero Card with Tasteful Finnish Nature Illustration & Primary Action
    item {
      NordicCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = MaterialTheme.colorScheme.surface
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          // Nordic landscape banner
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(130.dp)
              .clip(RoundedCornerShape(14.dp))
          ) {
            Image(
              painter = painterResource(id = R.drawable.finnish_nature_illu),
              contentDescription = "Finnish nature illustration",
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize()
            )
            // Gentle overlay tag
            Surface(
              color = NordicDeepSlate.copy(alpha = 0.75f),
              shape = RoundedCornerShape(8.dp),
              modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(10.dp)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.LocalFireDepartment,
                  contentDescription = null,
                  tint = Color(0xFFFFB020),
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "$streak day streak",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = Color.White
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Study progress bar
          val progressRatio = (answeredCount.toFloat() / (totalBankCount * 2)).coerceIn(0f, 1f)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = if (isFinnish) "Oppimisen edistyminen" else "Study progress",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
              color = MaterialTheme.colorScheme.onSurface
            )
            Text(
              text = "${(progressRatio * 100).toInt()}% completed",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }

          Spacer(modifier = Modifier.height(8.dp))
          SimpleProgressBar(progress = progressRatio)

          Spacer(modifier = Modifier.height(18.dp))

          // Prominent Primary Action: Start practice
          NordicPrimaryButton(
            text = if (isFinnish) "Aloita harjoitus" else "Start practice",
            onClick = { viewModel.startQuickPractice() },
            icon = Icons.Default.PlayArrow,
            modifier = Modifier.fillMaxWidth(),
            testTag = "start_practice_button"
          )

          // Secondary Action: Continue learning if progress exists
          if (hasProgress) {
            Spacer(modifier = Modifier.height(10.dp))
            NordicSecondaryButton(
              text = if (isFinnish) "Jatka opiskelua (Koe)" else "Continue learning (Full Exam)",
              onClick = { viewModel.startFullExam() },
              icon = Icons.Default.Schedule,
              modifier = Modifier.fillMaxWidth(),
              testTag = "continue_learning_button"
            )
          }

          // Flashcard study mode (Tinder swipe & flip)
          Spacer(modifier = Modifier.height(10.dp))
          NordicSecondaryButton(
            text = if (isFinnish) "Muistikortit (Pyyhkäise & käännä)" else "Flashcards (Swipe & flip)",
            onClick = { viewModel.startFlashcards() },
            icon = Icons.Default.Flip,
            modifier = Modifier.fillMaxWidth(),
            testTag = "start_flashcards_button"
          )
        }
      }
    }

    // Migri Citizenship News Section Header
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Text(
              text = if (isFinnish) "Migri-uutiset & tiedotteet" else "Migri News & Updates",
              style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
              color = MaterialTheme.colorScheme.onBackground
            )
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = NordicIceBlue
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(3.dp)
              ) {
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = "Verified official source",
                  tint = NordicPrimary,
                  modifier = Modifier.size(12.dp)
                )
                Text(
                  text = "migri.fi",
                  style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                  ),
                  color = NordicPrimary
                )
              }
            }
          }
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = if (isFinnish)
              "Kansalaisuutta koskevat viralliset lakimuutokset ja tiedotteet"
            else
              "Official citizenship law reforms and notices from Migri",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }

        IconButton(
          onClick = { viewModel.refreshMigriNews() },
          modifier = Modifier.testTag("refresh_migri_news_button")
        ) {
          if (newsState.isLoading) {
            CircularProgressIndicator(
              modifier = Modifier.size(20.dp),
              strokeWidth = 2.dp,
              color = NordicPrimary
            )
          } else {
            Icon(
              imageVector = Icons.Default.Refresh,
              contentDescription = if (isFinnish) "Päivitä uutiset" else "Refresh news",
              tint = NordicPrimary
            )
          }
        }
      }
    }

    // Migri Citizenship News Items
    if (newsState.news.isNotEmpty()) {
      items(newsState.news) { newsItem ->
        MigriNewsCard(
          item = newsItem,
          isFinnish = isFinnish,
          onClick = { viewModel.openNewsDetail(newsItem) }
        )
      }
    } else if (newsState.isLoading) {
      item {
        NordicCard(
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
          ) {
            CircularProgressIndicator(
              modifier = Modifier.size(24.dp),
              strokeWidth = 2.dp,
              color = NordicPrimary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
              text = if (isFinnish) "Ladataan Migri-uutisia..." else "Loading Migri news...",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      }
    }

    // Recent Practice Results in a compact, tidy layout
    if (recentResults.isNotEmpty()) {
      item {
        Text(
          text = if (isFinnish) "Viimeisimmät tulokset" else "Recent practice results",
          style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onBackground
        )
      }

      items(recentResults.take(3)) { result ->
        RecentResultCard(
          result = result,
          onReview = { viewModel.navigateTo(AppScreen.Results(result)) }
        )
      }
    }

    item {
      Spacer(modifier = Modifier.height(16.dp))
    }
  }

  // Expanded In-App News Summary Panel Overlay
  if (selectedNewsItem != null) {
    val item = selectedNewsItem!!

    // Dimmed background scrim - tapping outside dismisses panel
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(Color.Black.copy(alpha = 0.52f))
        .clickable { viewModel.dismissNewsPanel() }
        .testTag("expanded_news_scrim")
    )

    // Panel positioned comfortably near top and extending down close to bottom navigation
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 12.dp, vertical = 8.dp),
      contentAlignment = Alignment.Center
    ) {
      ExpandedNewsSummaryPanel(
        item = item,
        summaryState = summaryState,
        isFinnish = isFinnish,
        onClose = { viewModel.dismissNewsPanel() },
        onOpenArticle = { url -> openMigriUrl(context, url) }
      )
    }
  }
}
}

@Composable
fun MigriNewsCard(
  item: MigriNewsItem,
  isFinnish: Boolean,
  onClick: () -> Unit
) {
  NordicCard(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("migri_news_item_${item.id}"),
    onClick = onClick
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      // Header row: Category chip, optional Important badge, and publish date
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = NordicIceBlue
          ) {
            Text(
              text = if (isFinnish) item.categoryFi else item.categoryEn,
              style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
              color = NordicPrimary,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
            )
          }

          if (item.isImportant) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = Color(0xFFFFF3CD)
            ) {
              Text(
                text = if (isFinnish) "Tärkeä" else "Important",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = Color(0xFF856404),
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
              )
            }
          }
        }

        Text(
          text = item.datePublished,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // News title
      Text(
        text = if (isFinnish) item.titleFi else item.titleEn,
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        lineHeight = 22.sp
      )

      Spacer(modifier = Modifier.height(6.dp))

      // Summary text
      Text(
        text = if (isFinnish) item.summaryFi else item.summaryEn,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        lineHeight = 20.sp,
        maxLines = 4
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Footer: Source and "Read on migri.fi" action
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
          Icon(
            imageVector = Icons.Default.Campaign,
            contentDescription = null,
            tint = NordicPrimary,
            modifier = Modifier.size(16.dp)
          )
          Text(
            text = item.source,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
          Text(
            text = if (isFinnish) "Avaa tiivistelmä" else "View summary",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = NordicPrimary
          )
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = if (isFinnish) "Avaa tiivistelmä" else "View summary",
            tint = NordicPrimary,
            modifier = Modifier.size(15.dp)
          )
        }
      }
    }
  }
}

private fun openMigriUrl(context: Context, url: String) {
  try {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(intent)
  } catch (e: Exception) {
    Toast.makeText(context, url, Toast.LENGTH_SHORT).show()
  }
}

@Composable
fun RecentResultCard(
  result: ExamResult,
  onReview: () -> Unit
) {
  val dateFormatted = SimpleDateFormat("d MMM, HH:mm", Locale.getDefault()).format(Date(result.timestamp))
  val passedColor = if (result.passed) NordicSuccessGreen else NordicErrorRed

  NordicCard(
    modifier = Modifier.fillMaxWidth(),
    onClick = onReview
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(if (result.passed) NordicSoftGreen else Color(0xFFFFE5E5)),
          contentAlignment = Alignment.Center
        ) {
          Text(
            text = "${result.scorePercentage}%",
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            color = passedColor
          )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
          Text(
            text = result.modeName,
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
          )
          Text(
            text = "$dateFormatted · ${result.correctCount}/${result.totalQuestions} correct",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }

      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
        contentDescription = "Review result",
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(18.dp)
      )
    }
  }
}

@Composable
fun ExpandedNewsSummaryPanel(
  item: MigriNewsItem,
  summaryState: NewsSummaryDetailState,
  isFinnish: Boolean,
  onClose: () -> Unit,
  onOpenArticle: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  val hasValidUrl = item.url.isNotBlank() && item.url.startsWith("http")
  val originalArticleButtonLabel = if (isFinnish) {
    "Lue alkuperäinen artikkeli Migrin sivuilla ↗"
  } else {
    "Read original article on Migri ↗"
  }

  Surface(
    modifier = modifier
      .fillMaxSize()
      .clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
        onClick = {} // Consume inner clicks so background scrim isn't triggered
      )
      .testTag("expanded_news_panel"),
    shape = RoundedCornerShape(20.dp),
    color = MaterialTheme.colorScheme.surface,
    tonalElevation = 6.dp,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
  ) {
    Column(modifier = Modifier.fillMaxSize()) {
      // 1. STICKY TOP BAR (Fixed at the top, does NOT scroll)
      Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = NordicIceBlue
            ) {
              Text(
                text = if (isFinnish) item.categoryFi else item.categoryEn,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = NordicPrimary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }

            if (item.isImportant) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFFFF3CD)
              ) {
                Text(
                  text = if (isFinnish) "Tärkeä" else "Important",
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = Color(0xFF856404),
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                )
              }
            }
          }

          // Clearly visible Close (X) button with accessible touch target
          IconButton(
            onClick = onClose,
            modifier = Modifier
              .size(48.dp)
              .testTag("close_news_panel_button")
          ) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
              modifier = Modifier.size(36.dp)
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(
                  imageVector = Icons.Default.Close,
                  contentDescription = if (isFinnish) "Sulje tiivistelmä" else "Close summary",
                  tint = MaterialTheme.colorScheme.onSurface,
                  modifier = Modifier.size(20.dp)
                )
              }
            }
          }
        }
      }

      // 2. SCROLLABLE CONTENT (Scrolls vertically when content is longer than available space)
      Column(
        modifier = Modifier
          .weight(1f)
          .verticalScroll(rememberScrollState())
          .padding(horizontal = 20.dp, vertical = 12.dp)
      ) {
        // Content Order Item 1: News headline
        Text(
          text = if (isFinnish) item.titleFi else item.titleEn,
          style = MaterialTheme.typography.headlineSmall.copy(
            fontWeight = FontWeight.Bold,
            lineHeight = 28.sp
          ),
          color = MaterialTheme.colorScheme.onSurface,
          modifier = Modifier.testTag("expanded_news_headline")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Content Order Item 2: Source name: Migri & Item 3: Publication date, if available
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Source name: Migri
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Campaign,
              contentDescription = null,
              tint = NordicPrimary,
              modifier = Modifier.size(18.dp)
            )
            Text(
              text = "Migri (${if (isFinnish) "Maahanmuuttovirasto" else "Finnish Immigration Service"})",
              style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
              color = NordicPrimary
            )
          }

          // Publication date, if available
          if (item.datePublished.isNotBlank()) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp)
              )
              Text(
                text = item.datePublished,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Content Order Item 4: Concise, easy-to-understand summary of the article
        if (summaryState.isLoading) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 32.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
          ) {
            CircularProgressIndicator(
              modifier = Modifier.size(24.dp),
              strokeWidth = 2.dp,
              color = NordicPrimary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
              text = if (isFinnish) "Haetaan ja tiivistetään uutista..." else "Retrieving and summarizing article...",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        } else if (summaryState.isFallback) {
          // Fallback notice when reliable article content cannot be retrieved
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = NordicWarmCream,
            border = BorderStroke(1.dp, Color(0xFFE8DCC2)),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("summary_fallback_notice")
          ) {
            Row(
              modifier = Modifier.padding(14.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                tint = Color(0xFF8B5E00),
                modifier = Modifier.size(20.dp)
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = if (isFinnish) {
                  "Yhteenveto ei ole juuri nyt saatavilla. Lue tarkemmat tiedot alkuperäisestä artikkelista."
                } else {
                  "A summary isn't available right now. Please read the original article for the full information."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = NordicDeepSlate,
                lineHeight = 22.sp
              )
            }
          }
        } else {
          // Clear, organized summary with plain-language bullet points
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              text = if (isFinnish) "Tärkeimmät kohdat tiivistettynä:" else "Key information & summary:",
              style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
              color = NordicPrimary
            )

            val points = if (isFinnish) summaryState.pointsFi else summaryState.pointsEn
            val effectivePoints = if (points.isNotEmpty()) {
              points
            } else {
              val fallbackText = if (isFinnish) summaryState.summaryFi else summaryState.summaryEn
              listOf(fallbackText)
            }

            effectivePoints.forEach { point ->
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(vertical = 2.dp),
                verticalAlignment = Alignment.Top
              ) {
                Box(
                  modifier = Modifier
                    .padding(top = 7.dp, end = 10.dp)
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(NordicSkyBlue)
                )
                Text(
                  text = point,
                  style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                  color = MaterialTheme.colorScheme.onSurface
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Clearly distinguish condensed summary from official Migri publication
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Icon(
              imageVector = Icons.Default.Info,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(16.dp)
            )
            Text(
              text = if (isFinnish)
                "Huomautus: Tämä on tiivistelmä. Lue virallinen tiedote Migrin sivuilta."
              else
                "Notice: This is a condensed summary. Please consult Migri's official article for authoritative details.",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Content Order Item 5: Button labelled "Read original article on Migri ↗"
        NordicPrimaryButton(
          text = originalArticleButtonLabel,
          onClick = {
            if (hasValidUrl) {
              onOpenArticle(item.url)
            }
          },
          enabled = hasValidUrl,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("read_original_article_button")
        )

        if (!hasValidUrl) {
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = if (isFinnish) "Linkki ei ole saatavilla." else "The link is currently unavailable.",
            style = MaterialTheme.typography.labelSmall,
            color = NordicErrorRed,
            modifier = Modifier.align(Alignment.CenterHorizontally)
          )
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}

