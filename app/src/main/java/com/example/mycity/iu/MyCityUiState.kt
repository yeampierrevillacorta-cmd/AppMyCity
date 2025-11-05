package com.example.mycity.iu

import com.example.mycity.data.Category
import com.example.mycity.data.DataSource
import com.example.mycity.data.Recommendation

/**
 * Data class que representa el estado de la UI para la app My City.
 */
data class MyCityUiState(
    val categories: List<Category> = DataSource.getCategories(),
    val currentCategory: Category? = null,
    val currentRecommendation: Recommendation? = null
)