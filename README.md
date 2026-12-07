# SuomiKoe

**SuomiKoe** is an Android study companion built with Kotlin and Jetpack Compose to help users prepare for the **Finnish citizenship test** (*kansalaisuuskoe*) and civic knowledge requirements. It provides bilingual practice in **English and Finnish**, interactive swipe-and-flip flashcards, timed mock exams, local progress tracking, and official citizenship updates from the Finnish Immigration Service (**Migri**).

---

## Key Features

### 1. Study & Exam Modes
- **Quick Practice:** 10 randomized questions with a 15-minute timer.
- **Full Mock Exam:** 20 questions with a 30-minute countdown timer and a 70% passing threshold.
- **Topic Practice:** Untimed, focused practice sessions across five core civic knowledge categories.
- **Interactive 3D Flashcards (`TinderFlashcardDeck`):**
  - **Swipe navigation:** Swipe left for the next question and swipe right for the previous question—consistent whether the card is front-facing or flipped.
  - **3D Flip:** Tap to flip between the question and the answer with civic context explanations in both languages.
  - **Interactive choices:** Select or unclick (deselect) multiple-choice options directly on the card front, and review or clear your choice on the flipped back side.
- **Saved Questions & Missed Retry:** Bookmark difficult questions during any session to review or practice them later, or retry missed questions directly from the results screen.

### 2. Bilingual Support (EN / FI)
- Instant **FI / EN** language toggle across the app (`Home`, `Topics`, `Saved`, `Stats`, `Exam`, and `Results`).
- Language selector displays **`FI`** when content is shown in English and **`EN`** when content is shown in Finnish.
- Questions include subtle secondary-language translation hints to support civic vocabulary learning in both languages.

### 3. Migri Citizenship News & In-App Summary Panel
- Displays citizenship-related announcements and legal updates sourced from the Finnish Immigration Service (**Maahanmuuttovirasto / Migri**), combining live RSS feeds (`migri.fi/en/rss`, `migri.fi/fi/rss`) with a curated fallback dataset.
- **Expanded In-App Summary Panel:**
  - Tapping a news card opens an in-app summary panel instead of immediately leaving the app.
  - Displays the headline, source (`Migri`), publication date, concise bulleted summary, disclaimer notice, and a sticky **Close (`X`)** button that stays visible while scrolling.
  - **Summary priority & caching:** Uses existing feed descriptions first, falls back to fetching and extracting article paragraphs (cached in memory) when descriptions are missing, and displays a clear localized fallback notice if content cannot be retrieved.
  - Includes a **`Read original article on Migri ↗`** button to open the exact article URL in an external browser (disabled with an explanation if the URL is unavailable).

### 4. Progress & Local Persistence
- Powered by **Room** (`suomikoe_database`) to persist:
  - Bookmarked questions (`SavedQuestionEntity`)
  - Exam and practice history (`ResultHistoryEntity`)
  - Study streaks and cumulative question counts (`UserStatsEntity`)
- **Stats Screen:** Displays an Exam Readiness Score gauge, study streak, total questions answered, exams passed, and past session history.

---

## Civic Knowledge Topics

The built-in `QuestionBank` includes **30 bilingual questions** across 5 official topic areas:
1. **Constitution & Democracy** (*Perustuslaki ja demokratia*) — Parliament (*Eduskunta*), President, rule of law, and elections
2. **Society & Public Services** (*Yhteiskunta ja palvelut*) — Welfare, Kela, healthcare, taxes, schooling, and equality
3. **History & Independence** (*Historia ja itsenäisyys*) — 1917 Independence, Winter War, and modern milestones
4. **Geography & Environment** (*Maantiede ja luonto*) — Everyman's right (*Jokamiehenoikeus*), climate, and regions
5. **Rights, Duties & Daily Life** (*Oikeudet, velvollisuudet ja arki*) — Fundamental rights, national defence, and employment norms

---

## Tech Stack & Architecture

SuomiKoe follows an **MVVM** architecture with unidirectional state flow (`StateFlow` + `ViewModel`):

- **Language:** Kotlin (`2.2.10`), Java 11 bytecode target
- **UI:** Jetpack Compose, Material Design 3 (`SuomiKoeTheme` Nordic light & dark color schemes), Edge-to-Edge display
- **State & Concurrency:** `ViewModel`, Kotlin Coroutines & `StateFlow`
- **Local Storage:** Room (`2.7.0`) with KSP
- **Networking & Feed Parsing:** OkHttp (`4.10.0`) + Android `XmlPullParser`
- **Testing:** JUnit 4, Robolectric (`4.16.1`), `kotlinx-coroutines-test`
- **Min / Compile / Target SDK:** `minSdk = 24`, `compileSdk = 36`, `targetSdk = 36`

### Project Structure

```text
app/src/main/java/com/example/
├── MainActivity.kt                  # App entry point (edge-to-edge + SuomiKoeTheme)
├── data/
│   ├── db/
│   │   ├── AppDatabase.kt           # Room database definition
│   │   ├── Dao.kt                   # DAOs for bookmarks, results, and stats
│   │   └── Entity.kt                # Room entities
│   ├── model/
│   │   ├── MigriNewsItem.kt         # News item model
│   │   └── Question.kt              # Topic, Question, ExamMode, ExamSession, ExamResult
│   └── repository/
│       ├── AppRepository.kt         # Room data repository
│       ├── MigriNewsRepository.kt   # Migri RSS parser, article summary fetcher & cache
│       └── QuestionBank.kt          # Bilingual civic question bank
└── ui/
    ├── MainApp.kt                   # Root navigation & bottom bar scaffold
    ├── components/
    │   ├── CommonComponents.kt      # Nordic cards, buttons, OptionCard, progress bars
    │   └── FlashcardComponent.kt    # Swipeable & 3D flippable flashcard deck
    ├── screens/
    │   ├── LoadingScreen.kt         # Splash / loading screen (min 3s display)
    │   ├── HomeScreen.kt            # Home dashboard, Migri news list & summary panel
    │   ├── TopicsScreen.kt          # Topic modules (Quiz & Flashcards)
    │   ├── SavedQuestionsScreen.kt  # Bookmarked questions manager & practice
    │   ├── StatsScreen.kt           # Readiness score, streaks & history
    │   ├── ExamScreen.kt            # Quiz & Flashcard session screen
    │   └── ResultsScreen.kt         # Score summary & detailed question review
    ├── theme/                       # Material 3 colors, theme, and typography
    └── viewmodel/
        └── ExamViewModel.kt         # Central app & exam state management
```

---

## Permissions

Declared in `app/src/main/AndroidManifest.xml`:
- `android.permission.INTERNET` — Fetch live Migri RSS feeds and article summaries.
- `android.permission.ACCESS_NETWORK_STATE` — Network availability support.

---

## Getting Started

### Prerequisites
- Android Studio (with Android SDK 36 installed) or Gradle CLI
- JDK 11 or newer

### Build the App
```bash
./gradlew assembleDebug
```
*(Or `gradle assembleDebug` if using a system-installed Gradle.)*

### Run Unit Tests (Robolectric)
```bash
./gradlew :app:testDebugUnitTest
```

Unit tests in `app/src/test/java/com/example/ExampleRobolectricTest.kt` verify:
- App resource strings
- Question bank topic coverage and mock exam generation
- Minimum loading screen duration (`>= 3000ms`)
- Bilingual selector label behavior (`FI` / `EN`)
- Migri citizenship news structure and URLs
- Option selection, switching, and unclicking behavior
- Expanded news summary panel open/dismiss flow and fallback summary handling
