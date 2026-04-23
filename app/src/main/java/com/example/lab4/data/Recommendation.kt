package com.example.lab4.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Recommendation(
    val id: Int,
    val categoryId: Int,
    @param:StringRes val titleRes: Int,
    @param:StringRes val shortDescriptionRes: Int,
    @param:StringRes val detailsRes: Int,
    @param:StringRes val addressRes: Int,
    @param:DrawableRes val iconRes: Int
)
