package com.example.data.model

data class MigriNewsItem(
  val id: String,
  val titleEn: String,
  val titleFi: String,
  val summaryEn: String,
  val summaryFi: String,
  val datePublished: String,
  val url: String,
  val categoryEn: String,
  val categoryFi: String,
  val isImportant: Boolean = false,
  val source: String = "Maahanmuuttovirasto (Migri)"
)
