package com.example.mycity.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Recommendation(
    val id: Long,
    @StringRes val titleResourceId: Int,
    @DrawableRes val imageResourceId: Int,
    @StringRes val recommendationDetailsResourceId: Int
)