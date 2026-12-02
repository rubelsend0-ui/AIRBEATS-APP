package com.aurora.music.models

import com.aurora.music.innertube.models.YTItem
import com.aurora.music.db.entities.LocalItem

data class SimilarRecommendation(
    val title: LocalItem,
    val items: List<YTItem>,
)
