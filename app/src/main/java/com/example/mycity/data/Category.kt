package com.example.mycity.data

import androidx.annotation.StringRes

/**
 * Una clase de datos para una categoría de recomendaciones.
 */
data class Category(
    val id: Long,
    @StringRes val titleResourceId: Int,
    val recommendations: List<Recommendation>
)