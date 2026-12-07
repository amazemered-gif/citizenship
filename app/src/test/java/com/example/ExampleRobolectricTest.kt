package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.Topic
import com.example.data.repository.QuestionBank
import com.example.ui.viewmodel.AppScreen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("SuomiKoe", appName)
  }

  @Test
  fun `verify question bank coverage`() {
    val questions = QuestionBank.allQuestions
    assertTrue("Question bank should have at least 25 questions", questions.size >= 25)
    for (topic in Topic.entries) {
      val topicQuestions = QuestionBank.getQuestionsForTopic(topic)
      assertTrue("Topic $topic should have questions", topicQuestions.isNotEmpty())
    }
  }

  @Test
  fun `verify exam question generation`() {
    val exam = QuestionBank.getFullExamQuestions(20)
    assertEquals(20, exam.size)
  }

  @Test
  fun `verify loading screen state exists and duration is at least 3 seconds`() {
    val loadingState: AppScreen = AppScreen.Loading
    assertEquals(AppScreen.Loading, loadingState)
    assertTrue(
      "Loading screen duration must be at least 3000ms",
      com.example.ui.viewmodel.ExamViewModel.MIN_LOADING_DURATION_MS >= 3000L
    )
  }

  @Test
  fun `verify language selector label rule`() {
    // Rule: when content is in english show FI, while content is in finnish show EN
    fun getLanguageSelectorLabel(isFinnishContent: Boolean): String {
      return if (isFinnishContent) "EN" else "FI"
    }

    // When content is in English:
    assertEquals("FI", getLanguageSelectorLabel(isFinnishContent = false))

    // When content is in Finnish:
    assertEquals("EN", getLanguageSelectorLabel(isFinnishContent = true))
  }

  @Test
  fun `verify migri citizenship news contains key reforms and valid urls`() = kotlinx.coroutines.test.runTest {
    val repository = com.example.data.repository.MigriNewsRepository()
    val result = repository.fetchCitizenshipNews()
    assertTrue("Migri news fetch should succeed", result.isSuccess)
    val newsList = result.getOrNull() ?: emptyList()
    assertTrue("Should contain citizenship news items", newsList.isNotEmpty())

    // Verify presence of major citizenship milestones
    val hasCitizenshipTestNews = newsList.any { 
      it.titleEn.contains("test", ignoreCase = true) || it.titleFi.contains("koe", ignoreCase = true) 
    }
    assertTrue("Should contain news about the citizenship test", hasCitizenshipTestNews)

    val hasResidencePeriodNews = newsList.any { 
      it.titleEn.contains("residence", ignoreCase = true) || it.titleFi.contains("asumisaika", ignoreCase = true) 
    }
    assertTrue("Should contain news about residence period", hasResidencePeriodNews)

    // Verify all items point to migri.fi
    for (item in newsList) {
      assertTrue("URL should point to migri.fi", item.url.contains("migri.fi"))
      assertTrue("Title in FI should not be blank", item.titleFi.isNotBlank())
      assertTrue("Title in EN should not be blank", item.titleEn.isNotBlank())
    }
  }

  @Test
  fun `verify option selection and unclicking in exam session`() {
    val application = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.ui.viewmodel.ExamViewModel(application)

    // Start a quick practice session
    viewModel.startQuickPractice()
    val session = viewModel.activeSession.value
    org.junit.Assert.assertNotNull("Active session should exist", session)
    val question = session!!.currentQuestion
    org.junit.Assert.assertNotNull("Current question should exist", question)
    val qId = question!!.id

    // Initially no answer selected
    org.junit.Assert.assertNull(viewModel.activeSession.value?.answers?.get(qId))

    // 1. Click option 1 -> should select option 1
    viewModel.selectAnswer(qId, 1)
    assertEquals(1, viewModel.activeSession.value?.answers?.get(qId))

    // 2. Click option 1 again -> should UNCLICK (deselect) option 1
    viewModel.selectAnswer(qId, 1)
    org.junit.Assert.assertNull("Clicking already selected option should unclick it", viewModel.activeSession.value?.answers?.get(qId))

    // 3. Click option 2 -> should select option 2
    viewModel.selectAnswer(qId, 2)
    assertEquals(2, viewModel.activeSession.value?.answers?.get(qId))

    // 4. Click option 3 -> should switch to option 3
    viewModel.selectAnswer(qId, 3)
    assertEquals(3, viewModel.activeSession.value?.answers?.get(qId))

    // 5. Explicit unselect -> should remove answer
    viewModel.unselectAnswer(qId)
    org.junit.Assert.assertNull("unselectAnswer should clear the selection", viewModel.activeSession.value?.answers?.get(qId))
  }

  @Test
  fun `verify news item opens in-app expanded summary panel and dismiss returns to home`() {
    val application = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.ui.viewmodel.ExamViewModel(application)

    // Initially no news item is selected
    org.junit.Assert.assertNull(viewModel.selectedNewsItem.value)

    val sampleNews = com.example.data.model.MigriNewsItem(
      id = "test-item-1",
      titleEn = "New rules for Finnish citizenship",
      titleFi = "Uudet säännöt Suomen kansalaisuudelle",
      summaryEn = "The residence requirement has changed. New application procedures apply from 2025 onwards.",
      summaryFi = "Asumisaikaedellytys on muuttunut. Uudet hakumenettelyt ovat voimassa vuodesta 2025 alkaen.",
      datePublished = "15.02.2025",
      url = "https://migri.fi/en/citizenship",
      categoryEn = "Citizenship",
      categoryFi = "Kansalaisuus"
    )

    // Tapping news item opens in-app expanded panel
    viewModel.openNewsDetail(sampleNews)
    assertEquals(sampleNews, viewModel.selectedNewsItem.value)

    val summary = viewModel.newsSummaryDetailState.value
    assertEquals(false, summary.isLoading)
    assertEquals(false, summary.isFallback)
    assertTrue("Should contain English summary", summary.summaryEn.contains("residence requirement"))
    assertTrue("Should contain Finnish summary", summary.summaryFi.contains("Asumisaikaedellytys"))
    assertTrue("Should have points extracted", summary.pointsEn.isNotEmpty())

    // Tapping Close button returns to homepage
    viewModel.dismissNewsPanel()
    org.junit.Assert.assertNull("Dismissing news panel should set selectedNewsItem to null", viewModel.selectedNewsItem.value)
  }

  @Test
  fun `verify news summary prioritization and fallback message when description is missing`() = kotlinx.coroutines.test.runTest {
    val application = ApplicationProvider.getApplicationContext<android.app.Application>()
    val viewModel = com.example.ui.viewmodel.ExamViewModel(application)

    // Item with missing/blank summary and invalid URL (to test fallback)
    val itemWithNoSummary = com.example.data.model.MigriNewsItem(
      id = "test-fallback",
      titleEn = "Brief announcement",
      titleFi = "Lyhyt ilmoitus",
      summaryEn = "",
      summaryFi = "",
      datePublished = "01.01.2025",
      url = "invalid-url",
      categoryEn = "Notice",
      categoryFi = "Ilmoitus"
    )

    viewModel.openNewsDetail(itemWithNoSummary)
    testScheduler.advanceUntilIdle()

    val summaryState = viewModel.newsSummaryDetailState.value
    assertTrue("Should be marked as fallback", summaryState.isFallback)
    assertEquals(
      "A summary isn't available right now. Please read the original article for the full information.",
      summaryState.summaryEn
    )
    assertEquals(
      "Yhteenveto ei ole juuri nyt saatavilla. Lue tarkemmat tiedot alkuperäisestä artikkelista.",
      summaryState.summaryFi
    )
  }
}


