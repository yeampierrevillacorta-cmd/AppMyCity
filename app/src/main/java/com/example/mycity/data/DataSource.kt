package com.example.mycity.data

import com.example.mycity.R

/**
 * Contiene los datos estáticos para la app My City.
 */
object DataSource {

    // --- Lista de Lugares (Recomendaciones) ---
    private val coffeeShops = listOf(
        Recommendation(
            id = 1L,
            titleResourceId = R.string.coffee_shop_1_title,
            imageResourceId = R.drawable.coffee_image_1,
            recommendationDetailsResourceId = R.string.coffee_shop_1_details
        ),
        Recommendation(
            id = 2L,
            titleResourceId = R.string.coffee_shop_2_title,
            imageResourceId = R.drawable.coffee_image_2,
            recommendationDetailsResourceId = R.string.coffee_shop_2_details
        )
    )

    private val parks = listOf(
        Recommendation(
            id = 3L,
            titleResourceId = R.string.park_1_title,
            imageResourceId = R.drawable.park_image_1,
            recommendationDetailsResourceId = R.string.park_1_details
        ),
        Recommendation(
            id = 4L,
            titleResourceId = R.string.park_2_title,
            imageResourceId = R.drawable.park_image_2,
            recommendationDetailsResourceId = R.string.park_2_details
        )
    )
    // --- Lista de Categorías ---
    private val categories = listOf(
        Category(
            id = 1L,
            titleResourceId = R.string.category_coffee_shops,
            recommendations = coffeeShops
        ),
        Category(
            id = 2L,
            titleResourceId = R.string.category_parks,
            recommendations = parks
        )
    )

    fun getCategories(): List<Category> = categories
}