package com.example.data.repository

import android.util.Log
import android.util.Xml
import com.example.data.model.MigriNewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit

class MigriNewsRepository(
  private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
    .connectTimeout(8, TimeUnit.SECONDS)
    .readTimeout(10, TimeUnit.SECONDS)
    .build()
) {

  private val curatedCitizenshipNews: List<MigriNewsItem> = listOf(
    MigriNewsItem(
      id = "migri-citizenship-test-2027",
      titleEn = "Citizenship test to become requirement for Finnish citizenship in 2027",
      titleFi = "Kansalaisuuskoe tulee osaksi Suomen kansalaisuuden edellytyksiä vuonna 2027",
      summaryEn = "Parliament has approved changes to the Citizenship Act introducing a mandatory test assessing knowledge of Finnish society, institutions, and constitution. Applies to applications submitted on or after March 1, 2027.",
      summaryFi = "Eduskunnan hyväksymä kansalaisuuslain muutos tuo uuden kansalaisuuskokeen. Koe arvioi hakijan tietoa suomalaisesta yhteiskunnasta, perusoikeuksista ja järjestelmästä. Uudet vaatimukset koskevat 1.3.2027 alkaen jätettyjä hakemuksia.",
      datePublished = "28.01.2025",
      url = "https://migri.fi/en/-/citizenship-test-to-become-requirement-for-finnish-citizenship-in-2027",
      categoryEn = "Citizenship Test",
      categoryFi = "Kansalaisuuskoe",
      isImportant = true
    ),
    MigriNewsItem(
      id = "migri-residence-period-8-years",
      titleEn = "Required period of residence extended to 8 years from 1 October 2024",
      titleFi = "Asumisaikaedellytys piteni 8 vuoteen 1.10.2024 alkaen",
      summaryEn = "The required period of continuous residence for naturalisation was extended from 5 to 8 years. Only residence with a continuous residence permit is counted, with tightened rules on maximum allowed days abroad.",
      summaryFi = "Suomen kansalaisuuden saamiseksi vaadittava asumisaika on pidentynyt 5 vuodesta 8 vuoteen. Suomessa oleskeluun hyväksytään vain oleskeluluvalla vietetty aika ja ulkomaanpäivien määrää on rajattu.",
      datePublished = "01.10.2024",
      url = "https://migri.fi/en/-/required-period-of-residence-extended-to-8-years-from-1-october-2024",
      categoryEn = "Citizenship Act",
      categoryFi = "Kansalaisuuslaki",
      isImportant = true
    ),
    MigriNewsItem(
      id = "migri-study-materials-prep",
      titleEn = "Learning materials for the citizenship test prepared with University of Helsinki",
      titleFi = "Kansalaisuuskokeen oppimateriaalit valmistellaan Helsingin yliopiston kanssa",
      summaryEn = "Migri and the University of Helsinki are preparing the official study syllabus and question bank. Study materials will be based on civic orientation and made available to all applicants free of charge.",
      summaryFi = "Maahanmuuttovirasto ja Helsingin yliopisto valmistelevat kansalaisuuskokeen kysymyspankkia ja julkista oppimateriaalia. Materiaali perustuu suomalaiseen yhteiskuntaorientaatioon ja se on kaikille vapaasti saatavilla.",
      datePublished = "14.11.2024",
      url = "https://migri.fi/en/citizenship-test",
      categoryEn = "Study Materials",
      categoryFi = "Oppimateriaalit",
      isImportant = false
    ),
    MigriNewsItem(
      id = "migri-income-integrity-reform",
      titleEn = "Tighter income and integrity requirements for Finnish citizenship",
      titleFi = "Kansalaisuuden toimeentulo- ja nuhteettomuusedellytyksiä tiukennetaan",
      summaryEn = "Government proposals introduce enhanced integrity checks, stricter assessment of criminal history and tax obligations, alongside active proof of independent economic self-sufficiency.",
      summaryFi = "Kansalaisuuden myöntämisen toimeentuloedellytykseen ja nuhteettomuuteen tehdään lisätiukennuksia hallitusohjelman mukaisesti. Hakijalta edellytetään aktiivista toimeentuloa ja verovelvoitteiden hoitamista.",
      datePublished = "18.12.2024",
      url = "https://migri.fi/en/-/stricter-integrity-and-livelihood-requirements-for-citizenship",
      categoryEn = "Legal Reform",
      categoryFi = "Lainmuutos",
      isImportant = false
    ),
    MigriNewsItem(
      id = "migri-enter-finland-speedup",
      titleEn = "Enter Finland e-service guidance & citizenship application processing times",
      titleFi = "Enter Finland -asiointipalvelun ohjeet ja kansalaisuushakemusten käsittelyajat",
      summaryEn = "Check your application status and attachments via Enter Finland. Automated processing speeds up decisions when language certificates and verified identity documents are submitted promptly.",
      summaryFi = "Tarkista hakemuksesi tila ja liitteet Enter Finlandissa. Nopeutat käsittelyä vastaamalla lisäselvityspyyntöihin ajoissa ja toimittamalla viralliset kielitodistukset kerralla kuntoon.",
      datePublished = "05.02.2025",
      url = "https://migri.fi/en/citizenship-application",
      categoryEn = "Customer Bulletin",
      categoryFi = "Asiakastiedote",
      isImportant = false
    ),
    MigriNewsItem(
      id = "migri-language-skills-yki",
      titleEn = "Language proficiency requirement: accepted certificates and YKI levels",
      titleFi = "Kielitaitoedellytys kansalaisuudessa: hyväksytyt todistukset ja YKI-tutkinto",
      summaryEn = "Finnish citizenship requires satisfactory spoken and written proficiency (at least skill level 3 in the National Certificate of Language Proficiency YKI) in Finnish or Swedish.",
      summaryFi = "Kansalaisuushakemukseen tarvitaan vähintään taitotaso 3 yleisestä kielitutkinnosta (YKI) suomen tai ruotsin kielessä. Myös suomalainen perusopetuksen tai toisen asteen päättötodistus voidaan hyväksyä.",
      datePublished = "22.01.2025",
      url = "https://migri.fi/en/language-skills",
      categoryEn = "Language Skills",
      categoryFi = "Kielitaito",
      isImportant = false
    ),
    MigriNewsItem(
      id = "migri-citizenship-declaration-rules",
      titleEn = "Citizenship declarations: Nordic citizens and young adults",
      titleFi = "Kansalaisuusilmoitukset: Pohjoismaiden kansalaiset ja nuoret",
      summaryEn = "Certain groups such as Nordic citizens and individuals aged 18–22 who have lived in Finland for long periods can acquire citizenship through the streamlined declaration process.",
      summaryFi = "Tiettyjen ryhmien, kuten 18–22-vuotiaiden pitkään Suomessa asuneiden tai Pohjoismaiden kansalaisten, on mahdollista saada kansalaisuus kevyemmällä ilmoitusmenettelyllä hakemuksen sijaan.",
      datePublished = "08.01.2025",
      url = "https://migri.fi/en/declaration",
      categoryEn = "Declarations",
      categoryFi = "Ilmoitusmenettely",
      isImportant = false
    )
  )

  suspend fun fetchCitizenshipNews(): Result<List<MigriNewsItem>> = withContext(Dispatchers.IO) {
    try {
      val liveNews = fetchLiveMigriRssNews()
      val merged = mergeWithCurated(liveNews)
      Result.success(merged)
    } catch (e: Exception) {
      Log.w("MigriNewsRepository", "Failed to fetch live RSS news, falling back to curated: ${e.message}")
      Result.success(curatedCitizenshipNews)
    }
  }

  private fun fetchLiveMigriRssNews(): List<MigriNewsItem> {
    val items = mutableListOf<MigriNewsItem>()
    val feedUrls = listOf(
      "https://migri.fi/en/rss",
      "https://migri.fi/fi/rss"
    )

    for (feedUrl in feedUrls) {
      try {
        val request = Request.Builder()
          .url(feedUrl)
          .header("User-Agent", "Mozilla/5.0 (Android; Mobile) SuomiKoe/1.0")
          .build()

        val response = okHttpClient.newCall(request).execute()
        if (response.isSuccessful) {
          val bodyString = response.body?.string()
          if (!bodyString.isNullOrBlank()) {
            val parsed = parseRssXml(bodyString, feedUrl.contains("/fi/"))
            items.addAll(parsed)
          }
        }
      } catch (e: Exception) {
        Log.d("MigriNewsRepository", "Feed $feedUrl fetch failed: ${e.message}")
      }
    }
    return items
  }

  private fun parseRssXml(xml: String, isFiFeed: Boolean): List<MigriNewsItem> {
    val result = mutableListOf<MigriNewsItem>()
    try {
      val parser = Xml.newPullParser()
      parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false)
      parser.setInput(StringReader(xml))

      var eventType = parser.eventType
      var insideItem = false
      var currentTitle = ""
      var currentLink = ""
      var currentDesc = ""
      var currentPubDate = ""

      while (eventType != XmlPullParser.END_DOCUMENT) {
        val tagName = parser.name
        when (eventType) {
          XmlPullParser.START_TAG -> {
            if (tagName.equals("item", ignoreCase = true) || tagName.equals("entry", ignoreCase = true)) {
              insideItem = true
              currentTitle = ""
              currentLink = ""
              currentDesc = ""
              currentPubDate = ""
            } else if (insideItem) {
              when (tagName.lowercase(Locale.ROOT)) {
                "title" -> currentTitle = parser.nextText().trim()
                "link" -> {
                  val href = parser.getAttributeValue(null, "href")
                  currentLink = if (!href.isNullOrBlank()) href else parser.nextText().trim()
                }
                "description", "summary" -> currentDesc = cleanHtml(parser.nextText().trim())
                "pubdate", "published", "updated" -> currentPubDate = parser.nextText().trim()
              }
            }
          }
          XmlPullParser.END_TAG -> {
            if (tagName.equals("item", ignoreCase = true) || tagName.equals("entry", ignoreCase = true)) {
              insideItem = false
              if (currentTitle.isNotBlank() && currentLink.isNotBlank()) {
                val isCitizenshipRelated = isCitizenshipTopic(currentTitle, currentDesc)
                if (isCitizenshipRelated) {
                  val formattedDate = formatPubDate(currentPubDate)
                  result.add(
                    MigriNewsItem(
                      id = "migri-live-${currentLink.hashCode()}",
                      titleEn = if (isFiFeed) currentTitle else currentTitle,
                      titleFi = if (isFiFeed) currentTitle else currentTitle,
                      summaryEn = if (isFiFeed) currentDesc else currentDesc,
                      summaryFi = if (isFiFeed) currentDesc else currentDesc,
                      datePublished = formattedDate,
                      url = currentLink,
                      categoryEn = if (currentTitle.contains("test", ignoreCase = true) || currentTitle.contains("koe", ignoreCase = true)) "Citizenship Test" else "Citizenship",
                      categoryFi = if (currentTitle.contains("test", ignoreCase = true) || currentTitle.contains("koe", ignoreCase = true)) "Kansalaisuuskoe" else "Kansalaisuus",
                      isImportant = currentTitle.contains("test", ignoreCase = true) || currentTitle.contains("koe", ignoreCase = true) || currentTitle.contains("laki", ignoreCase = true)
                    )
                  )
                }
              }
            }
          }
        }
        eventType = parser.next()
      }
    } catch (e: Exception) {
      Log.e("MigriNewsRepository", "XML parse error: ${e.message}")
    }
    return result
  }

  private fun isCitizenshipTopic(title: String, desc: String): Boolean {
    val keywords = listOf(
      "citizenship", "kansalaisuus", "kansalais", "kansalaisen", "kansalaisuuslaki",
      "citizenship act", "citizenship test", "kansalaisuuskoe", "yki", "kielitaito",
      "asumisaika", "residence period", "enter finland", "naturalisation", "migri"
    )
    val text = "$title $desc".lowercase(Locale.ROOT)
    return keywords.any { text.contains(it) }
  }

  private fun cleanHtml(html: String): String {
    return html.replace(Regex("<.*?>"), " ")
      .replace("&nbsp;", " ")
      .replace("&amp;", "&")
      .replace("&quot;", "\"")
      .replace("&#39;", "'")
      .replace(Regex("\\s+"), " ")
      .trim()
  }

  private fun formatPubDate(rawDate: String): String {
    if (rawDate.isBlank()) return SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(System.currentTimeMillis())
    return try {
      val rfcFormat = SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH)
      val date = rfcFormat.parse(rawDate)
      if (date != null) {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(date)
      } else {
        rawDate.take(16)
      }
    } catch (e: Exception) {
      rawDate.take(16)
    }
  }

  private fun mergeWithCurated(liveNews: List<MigriNewsItem>): List<MigriNewsItem> {
    val result = mutableListOf<MigriNewsItem>()
    val seenUrls = mutableSetOf<String>()

    // Add live citizenship news first
    for (item in liveNews) {
      if (seenUrls.add(item.url)) {
        result.add(item)
      }
    }

    // Add curated items if not already added
    for (item in curatedCitizenshipNews) {
      if (seenUrls.add(item.url)) {
        result.add(item)
      }
    }

    return result
  }

  private val articleSummaryCache = mutableMapOf<String, Pair<String, String>>()

  suspend fun fetchArticleSummary(url: String): Pair<String, String>? = withContext(Dispatchers.IO) {
    if (url.isBlank() || !url.startsWith("http")) return@withContext null
    articleSummaryCache[url]?.let { return@withContext it }

    try {
      val request = Request.Builder()
        .url(url)
        .header("User-Agent", "Mozilla/5.0 (Android; Mobile) SuomiKoe/1.0")
        .build()
      val response = okHttpClient.newCall(request).execute()
      if (!response.isSuccessful) return@withContext null
      val html = response.body?.string() ?: return@withContext null
      val extracted = extractArticleText(html)
      if (extracted.isNotBlank()) {
        val result = Pair(extracted, extracted)
        articleSummaryCache[url] = result
        result
      } else {
        null
      }
    } catch (e: Exception) {
      Log.d("MigriNewsRepository", "Failed to fetch article content for $url: ${e.message}")
      null
    }
  }

  private fun extractArticleText(html: String): String {
    val pRegex = Regex("<p[^>]*>(.*?)</p>", RegexOption.DOT_MATCHES_ALL)
    val matches = pRegex.findAll(html)
    val paragraphs = matches.map { cleanHtml(it.groupValues[1]) }
      .filter { it.length > 35 && !it.startsWith("Cookie") && !it.contains("Evästeet") && !it.contains("JavaScript") }
      .take(3)
      .toList()
    return paragraphs.joinToString("\n\n")
  }
}

