package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RotateRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Question
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicErrorRed
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSkyBlue
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun TinderFlashcardDeck(
  question: Question,
  questionNumber: Int,
  totalQuestions: Int,
  isBookmarked: Boolean,
  isFinnish: Boolean,
  selectedAnswer: Int? = null,
  onSelectAnswer: (Int) -> Unit = {},
  onToggleBookmark: () -> Unit,
  onNext: () -> Unit,
  onPrevious: () -> Unit,
  modifier: Modifier = Modifier
) {
  var isFlipped by remember(question.id) { mutableStateOf(false) }

  // 3D Flip animation
  val rotationY by animateFloatAsState(
    targetValue = if (isFlipped) 180f else 0f,
    animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
    label = "flashcard_flip"
  )

  // Drag offsets for Tinder swipe
  val offsetX = remember(question.id) { Animatable(0f) }
  val offsetY = remember(question.id) { Animatable(0f) }
  val scope = rememberCoroutineScope()
  val density = LocalDensity.current

  val swipeThresholdPx = with(density) { 100.dp.toPx() }

  LaunchedEffect(question.id) {
    offsetX.snapTo(0f)
    offsetY.snapTo(0f)
    isFlipped = false
  }

  CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
    Column(
      modifier = modifier
        .fillMaxSize()
        .padding(horizontal = 16.dp, vertical = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Top instruction hint
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isFinnish) "← Seuraava | Edellinen → (Pyyhkäise tai napauta)" else "← Next | Prev → (Swipe or tap buttons)",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.clickable { isFlipped = !isFlipped }
        ) {
          Icon(
            imageVector = Icons.Default.Flip,
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            tint = NordicPrimary
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = if (isFlipped)
              (if (isFinnish) "Kysymyspuoli" else "Show Question")
            else
              (if (isFinnish) "Napauta kääntääksesi" else "Tap card to flip"),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = NordicPrimary
          )
        }
      }

      // Swiping Card Stack Area
      Box(
        modifier = Modifier
          .weight(1f)
          .fillMaxWidth(),
        contentAlignment = Alignment.Center
      ) {
        // Background stack shadow card (depth effect)
        Surface(
          modifier = Modifier
            .fillMaxWidth(0.92f)
            .height(440.dp)
            .offset(y = 12.dp)
            .scale(0.95f),
          shape = RoundedCornerShape(24.dp),
          color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
        ) {}

        // Active Tinder-swipeable Card
        val currentOffsetX = offsetX.value
        val rotationZ = (currentOffsetX / 30f).coerceIn(-18f, 18f)

        // The card holder box handles 2D drag and tilt in screen space,
        // so pointer input and gestures are NEVER affected by 3D flip (rotationY)
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(450.dp)
            .offset { IntOffset(currentOffsetX.roundToInt(), offsetY.value.roundToInt()) }
            .graphicsLayer {
              this.rotationZ = rotationZ
            }
            .pointerInput(question.id) {
              detectDragGestures(
                onDragEnd = {
                  scope.launch {
                    if (offsetX.value < -swipeThresholdPx) {
                      // Rule: Swiping to LEFT takes to NEXT question
                      offsetX.animateTo(
                        targetValue = -1200f,
                        animationSpec = tween(durationMillis = 180)
                      )
                      onNext()
                    } else if (offsetX.value > swipeThresholdPx) {
                      // Rule: Swiping to RIGHT goes to PREVIOUS question
                      if (questionNumber > 1) {
                        offsetX.animateTo(
                          targetValue = 1200f,
                          animationSpec = tween(durationMillis = 180)
                        )
                        onPrevious()
                      } else {
                        // At first question, bounce back smoothly
                        launch { offsetX.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy)) }
                        launch { offsetY.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy)) }
                      }
                    } else {
                      // Snap back to center
                      launch { offsetX.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy)) }
                      launch { offsetY.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy)) }
                    }
                  }
                },
                onDragCancel = {
                  scope.launch {
                    offsetX.animateTo(0f)
                    offsetY.animateTo(0f)
                  }
                },
                onDrag = { change, dragAmount ->
                  change.consume()
                  scope.launch {
                    offsetX.snapTo(offsetX.value + dragAmount.x)
                    offsetY.snapTo(offsetY.value + dragAmount.y * 0.25f)
                  }
                }
              )
            }
            .testTag("tinder_flashcard")
        ) {
          // 3D Flippable Surface: rotationY only applies inside this surface
          Surface(
            modifier = Modifier
              .fillMaxSize()
              .graphicsLayer {
                this.rotationY = rotationY
                cameraDistance = 16f * density.density
              },
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
          ) {
            if (rotationY <= 90f) {
              // FRONT OF CARD: Question
              FlashcardFrontContent(
                question = question,
                questionNumber = questionNumber,
                totalQuestions = totalQuestions,
                isBookmarked = isBookmarked,
                isFinnish = isFinnish,
                selectedAnswer = selectedAnswer,
                onSelectAnswer = onSelectAnswer,
                onToggleBookmark = onToggleBookmark,
                onFlip = { isFlipped = true },
                onNext = onNext,
                onPrevious = onPrevious
              )
            } else {
              // BACK OF CARD: Answer & Context (counter-rotated 180° so text/content is right-side up)
              Box(
                modifier = Modifier
                  .fillMaxSize()
                  .graphicsLayer { this.rotationY = 180f }
              ) {
                FlashcardBackContent(
                  question = question,
                  questionNumber = questionNumber,
                  totalQuestions = totalQuestions,
                  isBookmarked = isBookmarked,
                  isFinnish = isFinnish,
                  selectedAnswer = selectedAnswer,
                  onSelectAnswer = onSelectAnswer,
                  onToggleBookmark = onToggleBookmark,
                  onFlipBack = { isFlipped = false },
                  onNext = onNext,
                  onPrevious = onPrevious
                )
              }
            }
          }

          // Tinder Swipe Action Stamps (rendered on 2D plane, never inverted by rotationY)
          if (currentOffsetX < -35f) {
            // Swiping Left -> NEXT Question
            Surface(
              color = NordicSuccessGreen.copy(alpha = 0.95f),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp)
                .rotate(-8f)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = if (questionNumber == totalQuestions) {
                    if (isFinnish) "VALMIS" else "FINISH"
                  } else {
                    if (isFinnish) "SEURAAVA" else "NEXT"
                  },
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = Color.White
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.Default.ArrowForward,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(16.dp)
                )
              }
            }
          } else if (currentOffsetX > 35f) {
            // Swiping Right -> PREVIOUS Question
            Surface(
              color = (if (questionNumber > 1) NordicPrimary else MaterialTheme.colorScheme.outline).copy(alpha = 0.95f),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp)
                .rotate(8f)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.ArrowBack,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (questionNumber > 1) {
                    if (isFinnish) "EDELLINEN" else "PREV"
                  } else {
                    if (isFinnish) "ENSIMMÄINEN" else "FIRST"
                  },
                  style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                  color = Color.White
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Persistent external controls: Previous (left), Flip (center), Next (right)
      // These are placed outside the 3D rotating box so they NEVER mirror or move
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Previous Control Button (Always on Left, pointing left)
        OutlinedButton(
          onClick = onPrevious,
          enabled = questionNumber > 1,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(
            1.5.dp,
            if (questionNumber > 1) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
          ),
          modifier = Modifier
            .weight(1f)
            .height(52.dp)
            .testTag("flashcard_prev_button")
        ) {
          Icon(
            imageVector = Icons.Default.ArrowBack,
            contentDescription = "Previous question",
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isFinnish) "Edellinen" else "Previous",
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)
          )
        }

        // Flip Button (Center action)
        Button(
          onClick = { isFlipped = !isFlipped },
          shape = RoundedCornerShape(16.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = NordicPrimary,
            contentColor = Color.White
          ),
          modifier = Modifier
            .weight(1.2f)
            .height(52.dp)
            .testTag("flashcard_flip_button")
        ) {
          Icon(
            imageVector = Icons.Default.RotateRight,
            contentDescription = "Flip card",
            modifier = Modifier.size(20.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (isFlipped)
              (if (isFinnish) "Kysymys" else "Question")
            else
              (if (isFinnish) "Käännä" else "Flip Answer"),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
          )
        }

        // Next Control Button (Always on Right, pointing right)
        OutlinedButton(
          onClick = onNext,
          shape = RoundedCornerShape(16.dp),
          border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
          modifier = Modifier
            .weight(1f)
            .height(52.dp)
            .testTag("flashcard_next_button")
        ) {
          Text(
            text = if (questionNumber == totalQuestions) {
              if (isFinnish) "Valmis" else "Finish"
            } else {
              if (isFinnish) "Seuraava" else "Next"
            },
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = "Next question",
            modifier = Modifier.size(18.dp)
          )
        }
      }
    }
  }
}

@Composable
fun FlashcardFrontContent(
  question: Question,
  questionNumber: Int,
  totalQuestions: Int,
  isBookmarked: Boolean,
  isFinnish: Boolean,
  selectedAnswer: Int? = null,
  onSelectAnswer: (Int) -> Unit = {},
  onToggleBookmark: () -> Unit,
  onFlip: () -> Unit,
  onNext: () -> Unit,
  onPrevious: () -> Unit
) {
  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(18.dp)
  ) {
    // Top Bar of Card
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = NordicIceBlue
      ) {
        Text(
          text = if (isFinnish) question.topic.titleFi else question.topic.titleEn,
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
          color = NordicPrimary,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
      }

      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "$questionNumber / $totalQuestions",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.width(6.dp))

        IconButton(
          onClick = onToggleBookmark,
          modifier = Modifier.size(34.dp)
        ) {
          Icon(
            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
            contentDescription = "Bookmark",
            tint = if (isBookmarked) Color(0xFFD68B00) else MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Scrollable question area
    Column(
      modifier = Modifier
        .weight(1f)
        .verticalScroll(rememberScrollState()),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Text(
        text = if (isFinnish) question.questionFi else question.questionEn,
        style = MaterialTheme.typography.headlineSmall.copy(
          fontWeight = FontWeight.Bold,
          lineHeight = 27.sp
        ),
        color = MaterialTheme.colorScheme.onSurface
      )

      val subQuestion = if (isFinnish) question.questionEn else question.questionFi
      Text(
        text = subQuestion,
        style = MaterialTheme.typography.bodySmall.copy(
          fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
          lineHeight = 17.sp
        ),
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
      )

      // Section header for choices
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 4.dp, bottom = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = if (isFinnish) "Valitse vastaus:" else "Select your choice:",
          style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (selectedAnswer != null) {
          Text(
            text = if (isFinnish) "(Napauta uudelleen poistaaksesi)" else "(Tap again to unclick)",
            style = MaterialTheme.typography.labelSmall,
            color = NordicPrimary
          )
        }
      }

      // Interactive multiple choice options (click to select, click again to unclick)
      val options = if (isFinnish) question.optionsFi else question.optionsEn
      val letters = listOf("A", "B", "C", "D")

      options.forEachIndexed { idx, opt ->
        val isSelected = selectedAnswer == idx
        val letter = letters.getOrElse(idx) { "$idx" }

        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isSelected) NordicIceBlue else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
          border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) NordicSkyBlue else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
          ),
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onSelectAnswer(idx) }
            .testTag("flashcard_option_${letter.lowercase()}")
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(if (isSelected) NordicSkyBlue else NordicIceBlue),
              contentAlignment = Alignment.Center
            ) {
              if (isSelected) {
                Icon(
                  imageVector = Icons.Default.Check,
                  contentDescription = "Selected",
                  tint = Color.White,
                  modifier = Modifier.size(16.dp)
                )
              } else {
                Text(
                  text = letter,
                  style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                  color = NordicPrimary
                )
              }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = opt,
              style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
              ),
              color = if (isSelected) NordicDeepSlate else MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.weight(1f)
            )
            if (isSelected) {
              Surface(
                shape = RoundedCornerShape(8.dp),
                color = NordicSkyBlue.copy(alpha = 0.18f),
                modifier = Modifier.padding(start = 6.dp)
              ) {
                Text(
                  text = if (isFinnish) "Valittu ✕" else "Chosen ✕",
                  style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                  ),
                  color = NordicSkyBlue,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // In-Card Action: Tap to Flip / Reveal Answer
    Surface(
      shape = RoundedCornerShape(14.dp),
      color = NordicWarmCream,
      border = BorderStroke(1.dp, Color(0xFFE8DCC2)),
      modifier = Modifier
        .fillMaxWidth()
        .clickable(onClick = onFlip)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Default.RotateRight,
          contentDescription = null,
          tint = NordicDeepSlate,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = if (isFinnish) "Käännä vastaus" else "Tap to flip & reveal answer",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = NordicDeepSlate
        )
      }
    }
  }
}

@Composable
fun FlashcardBackContent(
  question: Question,
  questionNumber: Int,
  totalQuestions: Int,
  isBookmarked: Boolean,
  isFinnish: Boolean,
  selectedAnswer: Int? = null,
  onSelectAnswer: (Int) -> Unit = {},
  onToggleBookmark: () -> Unit,
  onFlipBack: () -> Unit,
  onNext: () -> Unit,
  onPrevious: () -> Unit
) {
  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(18.dp)
  ) {
    // Top Bar of Back Card
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = NordicSoftGreen
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = NordicSuccessGreen,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = if (isFinnish) "Oikea vastaus" else "Correct Answer",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = NordicSuccessGreen
          )
        }
      }

      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "$questionNumber / $totalQuestions",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.width(6.dp))

        IconButton(
          onClick = onToggleBookmark,
          modifier = Modifier.size(34.dp)
        ) {
          Icon(
            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
            contentDescription = "Bookmark",
            tint = if (isBookmarked) Color(0xFFD68B00) else MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Scrollable explanation area
    Column(
      modifier = Modifier
        .weight(1f)
        .verticalScroll(rememberScrollState()),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      // If user selected an answer, display their choice with feedback and unclick button
      if (selectedAnswer != null) {
        val userChoiceText = if (isFinnish) {
          question.optionsFi.getOrElse(selectedAnswer) { "" }
        } else {
          question.optionsEn.getOrElse(selectedAnswer) { "" }
        }
        val isUserCorrect = selectedAnswer == question.correctIndex

        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isUserCorrect) NordicSoftGreen.copy(alpha = 0.4f) else Color(0xFFFFEBEE),
          border = BorderStroke(1.dp, if (isUserCorrect) NordicSuccessGreen else NordicErrorRed),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (isFinnish) {
                  if (isUserCorrect) "Oma valintasi: Oikein! ✓" else "Oma valintasi: Väärin ✗"
                } else {
                  if (isUserCorrect) "Your choice: Correct! ✓" else "Your choice: Incorrect ✗"
                },
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = if (isUserCorrect) NordicSuccessGreen else NordicErrorRed
              )
              Text(
                text = userChoiceText,
                style = MaterialTheme.typography.bodySmall,
                color = NordicDeepSlate
              )
            }
            TextButton(
              onClick = { onSelectAnswer(selectedAnswer) },
              modifier = Modifier.testTag("flashcard_unclick_back_button")
            ) {
              Text(
                text = if (isFinnish) "Poista" else "Unclick",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }
      }

      // Highlighted correct option
      val correctOption = if (isFinnish) {
        question.optionsFi[question.correctIndex]
      } else {
        question.optionsEn[question.correctIndex]
      }

      Surface(
        shape = RoundedCornerShape(14.dp),
        color = NordicSoftGreen.copy(alpha = 0.5f),
        border = BorderStroke(1.5.dp, NordicSuccessGreen),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = correctOption,
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              color = NordicSuccessGreen
            )
          )
        }
      }

      // Civic explanation & context
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = NordicIceBlue.copy(alpha = 0.6f),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Default.Lightbulb,
              contentDescription = null,
              tint = NordicPrimary,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (isFinnish) "Yhteiskuntatiedon selitys:" else "Official Civic Context:",
              style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                color = NordicPrimary
              )
            )
          }

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = if (isFinnish) question.explanationFi else question.explanationEn,
            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
            color = NordicDeepSlate
          )

          Spacer(modifier = Modifier.height(8.dp))

          val secondaryExp = if (isFinnish) question.explanationEn else question.explanationFi
          Text(
            text = secondaryExp,
            style = MaterialTheme.typography.bodySmall.copy(
              fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
              lineHeight = 18.sp
            ),
            color = NordicDeepSlate.copy(alpha = 0.7f)
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // In-Card Action: Tap to Flip back to Question
    Surface(
      shape = RoundedCornerShape(14.dp),
      color = NordicIceBlue,
      border = BorderStroke(1.dp, Color(0xFFD4E3F3)),
      modifier = Modifier
        .fillMaxWidth()
        .clickable(onClick = onFlipBack)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Default.RotateRight,
          contentDescription = null,
          tint = NordicPrimary,
          modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = if (isFinnish) "Palaa kysymykseen" else "Flip back to question",
          style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
          color = NordicPrimary
        )
      }
    }
  }
}
