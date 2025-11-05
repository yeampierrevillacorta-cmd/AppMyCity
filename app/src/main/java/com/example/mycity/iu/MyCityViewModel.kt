package com.example.mycity.iu

import androidx.lifecycle.ViewModel
import com.example.mycity.data.Category
import com.example.mycity.data.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {

    // Estado de la UI privado y mutable
    private val _uiState = MutableStateFlow(MyCityUiState())
    // Estado de la UI público y de solo lectura
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    /**
     * Actualiza la categoría seleccionada en el estado.
     */
    fun updateCurrentCategory(category: Category) {
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = category,
                currentRecommendation = null // Resetea la recomendación al cambiar de categoría
            )
        }
    }

    /**
     * Actualiza la recomendación (lugar) seleccionada en el estado.
     */
    fun updateCurrentRecommendation(recommendation: Recommendation) {
        _uiState.update { currentState ->
            currentState.copy(
                currentRecommendation = recommendation
            )
        }
    }

    fun navigateToListPage() {
        _uiState.update { currentState ->
            currentState.copy(
                currentRecommendation = null
            )
        }
    }

    /**
     * Navega de vuelta a la lista de categorías (desde una lista de lugares).
     */
    fun navigateToCategoryPage() {
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = null,
                currentRecommendation = null
            )
        }
    }
}