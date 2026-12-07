package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.NordicDeepSlate
import com.example.ui.theme.NordicErrorRed
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.theme.NordicSkyBlue
import com.example.ui.theme.NordicSoftGreen
import com.example.ui.theme.NordicSuccessGreen
import com.example.ui.theme.NordicWarmCream

@Composable
fun NordicCard(
  modifier: Modifier = Modifier,
  backgroundColor: Color = MaterialTheme.colorScheme.surface,
  borderColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
  shape: RoundedCornerShape = RoundedCornerShape(18.dp),
  onClick: (() -> Unit)? = null,
  content: @Composable () -> Unit
) {
  val clickModifier = if (onClick != null) {
    Modifier
      .clip(shape)
      .clickable(onClick = onClick)
  } else {
    Modifier
  }

  Surface(
    modifier = modifier.then(clickModifier),
    shape = shape,
    color = backgroundColor,
    tonalElevation = 1.dp,
    border = BorderStroke(1.dp, borderColor)
  ) {
    content()
  }
}

@Composable
fun NordicPrimaryButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
  icon: ImageVector? = null,
  testTag: String = "primary_button"
) {
  Button(
    onClick = onClick,
    enabled = enabled,
    modifier = modifier
      .height(52.dp)
      .testTag(testTag),
    shape = RoundedCornerShape(16.dp),
    colors = ButtonDefaults.buttonColors(
      containerColor = NordicPrimary,
      contentColor = Color.White,
      disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f),
      disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
    )
  ) {
    if (icon != null) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(20.dp)
      )
      Spacer(modifier = Modifier.width(8.dp))
    }
    Text(
      text = text,
      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
    )
  }
}

@Composable
fun NordicSecondaryButton(
  text: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
  testTag: String = "secondary_button"
) {
  OutlinedButton(
    onClick = onClick,
    modifier = modifier
      .height(52.dp)
      .testTag(testTag),
    shape = RoundedCornerShape(16.dp),
    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
    colors = ButtonDefaults.outlinedButtonColors(
      contentColor = MaterialTheme.colorScheme.onSurface
    )
  ) {
    if (icon != null) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        modifier = Modifier.size(20.dp)
      )
      Spacer(modifier = Modifier.width(8.dp))
    }
    Text(
      text = text,
      style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
    )
  }
}

@Composable
fun OptionCard(
  optionLetter: String,
  optionText: String,
  isSelected: Boolean,
  isDisabled: Boolean = false,
  isReviewMode: Boolean = false,
  isCorrect: Boolean = false,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  testTag: String = "option_card"
) {
  val isDark = MaterialTheme.colorScheme.background.red < 0.2f

  val (bgColor, borderColor, textColor, badgeBg, badgeTextColor) = when {
    isReviewMode && isCorrect -> {
      // Highlight correct answer in green
      val bg = if (isDark) Color(0xFF1B3828) else NordicSoftGreen.copy(alpha = 0.7f)
      val border = NordicSuccessGreen
      val text = if (isDark) Color(0xFFD4F0DF) else Color(0xFF123B22)
      arrayOf(bg, border, text, NordicSuccessGreen, Color.White)
    }
    isReviewMode && isSelected && !isCorrect -> {
      // Highlight user wrong selection in red
      val bg = if (isDark) Color(0xFF381F24) else Color(0xFFFFEAEA)
      val border = NordicErrorRed
      val text = if (isDark) Color(0xFFFFD5D5) else Color(0xFF5C1414)
      arrayOf(bg, border, text, NordicErrorRed, Color.White)
    }
    isSelected -> {
      // Active user selected state
      val bg = if (isDark) Color(0xFF1D3552) else NordicIceBlue
      val border = NordicSkyBlue
      val text = if (isDark) Color(0xFFE4F0FF) else NordicDeepSlate
      arrayOf(bg, border, text, NordicSkyBlue, Color.White)
    }
    else -> {
      // Normal unselected state
      val bg = MaterialTheme.colorScheme.surface
      val border = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
      val text = MaterialTheme.colorScheme.onSurface
      val badge = if (isDark) MaterialTheme.colorScheme.surfaceVariant else Color(0xFFEEF3F8)
      val badgeTxt = MaterialTheme.colorScheme.onSurfaceVariant
      arrayOf(bg, border, text, badge, badgeTxt)
    }
  }

  val finalBorderColor = borderColor as Color
  val finalBgColor = bgColor as Color
  val finalTextColor = textColor as Color
  val finalBadgeBg = badgeBg as Color
  val finalBadgeTextColor = badgeTextColor as Color

  Surface(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable(enabled = !isDisabled, onClick = onClick)
      .testTag(testTag),
    shape = RoundedCornerShape(16.dp),
    color = finalBgColor,
    border = BorderStroke(if (isSelected || (isReviewMode && isCorrect)) 2.dp else 1.dp, finalBorderColor),
    tonalElevation = if (isSelected) 2.dp else 0.dp
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Option Letter badge (A, B, C, D)
      Box(
        modifier = Modifier
          .size(36.dp)
          .clip(CircleShape)
          .background(finalBadgeBg),
        contentAlignment = Alignment.Center
      ) {
        if (isReviewMode && isCorrect) {
          Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "Correct",
            tint = Color.White,
            modifier = Modifier.size(18.dp)
          )
        } else if (isReviewMode && isSelected && !isCorrect) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Incorrect",
            tint = Color.White,
            modifier = Modifier.size(18.dp)
          )
        } else {
          Text(
            text = optionLetter,
            style = MaterialTheme.typography.titleMedium.copy(
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp
            ),
            color = finalBadgeTextColor
          )
        }
      }

      Spacer(modifier = Modifier.width(14.dp))

      Text(
        text = optionText,
        style = MaterialTheme.typography.bodyLarge.copy(
          lineHeight = 22.sp,
          fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
        ),
        color = finalTextColor,
        modifier = Modifier.weight(1f)
      )
    }
  }
}

@Composable
fun StatChip(
  label: String,
  value: String,
  icon: ImageVector? = null,
  backgroundColor: Color = NordicIceBlue,
  contentColor: Color = NordicDeepSlate,
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(12.dp),
    color = backgroundColor
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = contentColor,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
      }
      Column {
        Text(
          text = value,
          style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
          color = contentColor
        )
        Text(
          text = label,
          style = MaterialTheme.typography.labelSmall,
          color = contentColor.copy(alpha = 0.8f)
        )
      }
    }
  }
}

@Composable
fun SimpleProgressBar(
  progress: Float,
  modifier: Modifier = Modifier,
  color: Color = NordicSkyBlue,
  trackColor: Color = Color(0xFFE2E8F0)
) {
  LinearProgressIndicator(
    progress = { progress.coerceIn(0f, 1f) },
    modifier = modifier
      .fillMaxWidth()
      .height(6.dp)
      .clip(RoundedCornerShape(3.dp)),
    color = color,
    trackColor = trackColor
  )
}
