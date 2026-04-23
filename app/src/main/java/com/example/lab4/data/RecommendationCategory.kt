package com.example.lab4.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class RecommendationCategory(
    val id: Int,
    @param:StringRes val titleRes: Int,
    @param:StringRes val summaryRes: Int,
    @param:DrawableRes val iconRes: Int
)
