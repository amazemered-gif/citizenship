package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.NordicPrimary

@Composable
fun LoadingScreen(
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxSize()
      .background(
        brush = Brush.verticalGradient(
          colors = listOf(
            Color(0xFFFAFCFF),
            Color(0xFFF1F6FB),
            Color(0xFFE2ECF5)
          )
        )
      )
  ) {
    // Bottom misty Nordic lake and pines illustration matching screen.png
    Image(
      painter = painterResource(id = R.drawable.loading_bg_misty_lake),
      contentDescription = null,
      contentScale = ContentScale.Crop,
      modifier = Modifier
        .fillMaxWidth()
        .height(310.dp)
        .align(Alignment.BottomCenter)
    )

    // Center content matching screen.png layout
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center
    ) {
      Spacer(modifier = Modifier.weight(0.7f))

      // Finnish pine trees & calm water emblem
      Image(
        painter = painterResource(id = R.drawable.ic_finnish_pine_emblem),
        contentDescription = "Finnish emblem",
        modifier = Modifier.size(68.dp)
      )

      Spacer(modifier = Modifier.height(28.dp))

      // Elegant Headline: "Building your Finnish future"
      Text(
        text = "Building your\nFinnish future",
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        color = Color(0xFF152A42),
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(14.dp))

      // Subtitle: "Loading your learning experience..."
      Text(
        text = "Loading your learning experience...",
        fontSize = 15.sp,
        lineHeight = 22.sp,
        color = Color(0xFF6B7F96),
        fontWeight = FontWeight.Normal,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(36.dp))

      // Minimalist circular loading ring
      CircularProgressIndicator(
        modifier = Modifier.size(42.dp),
        color = NordicPrimary,
        strokeWidth = 3.dp,
        trackColor = Color(0xFFE0EBF5)
      )

      Spacer(modifier = Modifier.weight(1.3f))
    }
  }
}
