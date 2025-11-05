package com.example.mycity.iu

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mycity.data.Category
import com.example.mycity.data.Recommendation

// (Nota: Este composable es un ejemplo. El Codelab te guía para construir uno
// que puede mostrar la lista Y el detalle al mismo tiempo en tablets)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationListScreen(
    category: Category,
    onRecommendationClick: (Recommendation) -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    // --- Parámetros extra para diseño de tablet ---
    showDetails: Boolean = false,
    currentRecommendation: Recommendation? = null
) {
    // Intercepta el botón "atrás" para la navegación manual
    BackHandler {
        onBackPressed()
    }

    // Para el diseño de tablet (Lista y Detalle)
    if (showDetails) {
        Row(modifier = modifier.fillMaxSize()) {
            // Panel 1: Lista
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(category.recommendations, key = { it.id }) { recommendation ->
                    RecommendationListItem(
                        recommendation = recommendation,
                        onItemClick = { onRecommendationClick(recommendation) }
                    )
                }
            }
            // Panel 2: Detalle (o un placeholder)
            Box(modifier = Modifier.weight(2f).padding(16.dp)) {
                if (currentRecommendation != null) {
                    RecommendationDetailScreen(
                        recommendation = currentRecommendation,
                        onBackPressed = { /* No hace nada aquí */ },
                        isTablet = true // Oculta el botón "atrás"
                    )
                } else {
                    Text("Selecciona un lugar de la lista")
                }
            }
        }
    } else {
        // --- Para el diseño de TELÉFONO (Solo Lista) ---
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(id = category.titleResourceId)) },
                    navigationIcon = {
                        IconButton(onClick = onBackPressed) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = "Atrás")
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = modifier.padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(category.recommendations, key = { it.id }) { recommendation ->
                    RecommendationListItem(
                        recommendation = recommendation,
                        onItemClick = { onRecommendationClick(recommendation) }
                    )
                }
            }
        }
    }
}

@Composable
fun RecommendationListItem(
    recommendation: Recommendation,
    onItemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onItemClick() }
    ) {
        Text(
            text = stringResource(id = recommendation.titleResourceId),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(16.dp)
        )
    }
}