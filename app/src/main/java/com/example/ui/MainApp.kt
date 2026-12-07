package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.screens.ExamScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoadingScreen
import com.example.ui.screens.ResultsScreen
import com.example.ui.screens.SavedQuestionsScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.screens.TopicsScreen
import com.example.ui.theme.NordicIceBlue
import com.example.ui.theme.NordicPrimary
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.ExamViewModel

@Composable
fun MainApp(
  viewModel: ExamViewModel,
  modifier: Modifier = Modifier
) {
  val currentScreen by viewModel.currentScreen.collectAsState()
  val isFinnish by viewModel.isFinnishLanguage.collectAsState()

  val showBottomNav = currentScreen is AppScreen.Home ||
    currentScreen is AppScreen.Topics ||
    currentScreen is AppScreen.SavedQuestions ||
    currentScreen is AppScreen.Stats

  // Handle system back on non-home root screens
  if (currentScreen is AppScreen.Topics ||
      currentScreen is AppScreen.SavedQuestions ||
      currentScreen is AppScreen.Stats) {
    BackHandler {
      viewModel.navigateTo(AppScreen.Home)
    }
  }

  Scaffold(
    contentWindowInsets = WindowInsets.safeDrawing,
    bottomBar = {
      if (showBottomNav) {
        NavigationBar(
          containerColor = MaterialTheme.colorScheme.surface,
          tonalElevation = 4.dp,
          modifier = Modifier.testTag("bottom_nav_bar")
        ) {
          NavigationBarItem(
            selected = currentScreen is AppScreen.Home,
            onClick = { viewModel.navigateTo(AppScreen.Home) },
            icon = {
              Icon(
                imageVector = if (currentScreen is AppScreen.Home) Icons.Filled.Home else Icons.Outlined.Home,
                contentDescription = if (isFinnish) "Koti" else "Home",
                modifier = Modifier.size(22.dp)
              )
            },
            label = { Text(if (isFinnish) "Koti" else "Home") },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = NordicPrimary,
              selectedTextColor = NordicPrimary,
              indicatorColor = NordicIceBlue
            ),
            modifier = Modifier.testTag("nav_home")
          )

          NavigationBarItem(
            selected = currentScreen is AppScreen.Topics,
            onClick = { viewModel.navigateTo(AppScreen.Topics) },
            icon = {
              Icon(
                imageVector = if (currentScreen is AppScreen.Topics) Icons.Filled.MenuBook else Icons.Outlined.MenuBook,
                contentDescription = if (isFinnish) "Aiheet" else "Topics",
                modifier = Modifier.size(22.dp)
              )
            },
            label = { Text(if (isFinnish) "Aiheet" else "Topics") },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = NordicPrimary,
              selectedTextColor = NordicPrimary,
              indicatorColor = NordicIceBlue
            ),
            modifier = Modifier.testTag("nav_topics")
          )

          NavigationBarItem(
            selected = currentScreen is AppScreen.SavedQuestions,
            onClick = { viewModel.navigateTo(AppScreen.SavedQuestions) },
            icon = {
              Icon(
                imageVector = if (currentScreen is AppScreen.SavedQuestions) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = if (isFinnish) "Tallennetut" else "Saved",
                modifier = Modifier.size(22.dp)
              )
            },
            label = { Text(if (isFinnish) "Tallennetut" else "Saved") },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = NordicPrimary,
              selectedTextColor = NordicPrimary,
              indicatorColor = NordicIceBlue
            ),
            modifier = Modifier.testTag("nav_saved")
          )

          NavigationBarItem(
            selected = currentScreen is AppScreen.Stats,
            onClick = { viewModel.navigateTo(AppScreen.Stats) },
            icon = {
              Icon(
                imageVector = if (currentScreen is AppScreen.Stats) Icons.Filled.BarChart else Icons.Outlined.BarChart,
                contentDescription = if (isFinnish) "Tilastot" else "Stats",
                modifier = Modifier.size(22.dp)
              )
            },
            label = { Text(if (isFinnish) "Tilastot" else "Stats") },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = NordicPrimary,
              selectedTextColor = NordicPrimary,
              indicatorColor = NordicIceBlue
            ),
            modifier = Modifier.testTag("nav_stats")
          )
        }
      }
    }
  ) { innerPadding ->
    Box(
      modifier = modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      when (val screen = currentScreen) {
        is AppScreen.Loading -> LoadingScreen()
        is AppScreen.Home -> HomeScreen(viewModel = viewModel)
        is AppScreen.Topics -> TopicsScreen(viewModel = viewModel)
        is AppScreen.SavedQuestions -> SavedQuestionsScreen(viewModel = viewModel)
        is AppScreen.Stats -> StatsScreen(viewModel = viewModel)
        is AppScreen.Exam -> ExamScreen(viewModel = viewModel)
        is AppScreen.Results -> ResultsScreen(result = screen.result, viewModel = viewModel)
      }
    }
  }
}
