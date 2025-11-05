package com.example.mycity.iu

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.mycity.data.Recommendation


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationDetailScreen(
    recommendation: Recommendation,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier,
    isTablet: Boolean = false // Para ocultar la TopBar en tablets
) {
    // Maneja el botón "atrás" solo si no es una tablet
    if (!isTablet) {
        BackHandler {
            onBackPressed()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Permite scroll si el texto es largo
    ) {
        // Solo muestra la TopBar con botón "atrás" si es un teléfono
        if (!isTablet) {
            TopAppBar(
                title = { Text(stringResource(id = recommendation.titleResourceId)) },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }

        Image(
            painter = painterResource(id = recommendation.imageResourceId),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentScale = ContentScale.Crop
        )
        Text(
            text = stringResource(id = recommendation.titleResourceId),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = stringResource(id = recommendation.recommendationDetailsResourceId),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}