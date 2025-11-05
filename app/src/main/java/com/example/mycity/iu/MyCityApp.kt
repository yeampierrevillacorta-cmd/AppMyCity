package com.example.mycity.iu

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel



@Composable
fun MyCityApp(
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: MyCityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val contentType = when (windowWidthSizeClass) {
        WindowWidthSizeClass.Compact,
        WindowWidthSizeClass.Medium -> MyCityContentType.ListOnly
        WindowWidthSizeClass.Expanded -> MyCityContentType.ListAndDetail
        else -> MyCityContentType.ListOnly
    }

    if (contentType == MyCityContentType.ListAndDetail) {
        // Guardamos los valores del estado en variables locales
        val currentCategory = uiState.currentCategory
        val currentRecommendation = uiState.currentRecommendation

        Row(modifier = modifier.fillMaxSize()) {
            CategoryListScreen(
                categories = uiState.categories,
                onCategoryClick = { viewModel.updateCurrentCategory(it) },
                modifier = Modifier.weight(1f)
            )

            // Usamos la variable local 'currentCategory'
            if (currentCategory != null) {
                RecommendationListScreen(
                    category = currentCategory, // <-- Se usa la variable local
                    onRecommendationClick = { viewModel.updateCurrentRecommendation(it) },
                    onBackPressed = { viewModel.navigateToCategoryPage() },
                    modifier = Modifier.weight(1f),
                    showDetails = true,
                    // Usamos la variable local 'currentRecommendation'
                    currentRecommendation = currentRecommendation
                )
            }
        }
    } else {

        // Guardamos los valores del estado en variables locales
        val currentRecommendation = uiState.currentRecommendation
        val currentCategory = uiState.currentCategory


        if (currentRecommendation != null) {
            // 3. Mostrar pantalla de DETALLE
            RecommendationDetailScreen(
                recommendation = currentRecommendation, // <-- Se usa la variable local
                onBackPressed = { viewModel.navigateToListPage() }
            )
        } else if (currentCategory != null) {
            // 2. Mostrar lista de LUGARES
            RecommendationListScreen(
                category = currentCategory, // <-- Se usa la variable local
                onRecommendationClick = { viewModel.updateCurrentRecommendation(it) },
                onBackPressed = { viewModel.navigateToCategoryPage() }
            )
        } else {
            // 1. Mostrar lista de CATEGORÍAS
            CategoryListScreen(
                categories = uiState.categories,
                onCategoryClick = { viewModel.updateCurrentCategory(it) }
            )
        }
    }
}