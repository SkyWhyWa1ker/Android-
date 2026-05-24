package com.example.feature.movies.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.feature.movies.presentation.MovieDetailViewModel

@Composable
fun MovieDetailScreen(
    movieId: Int,
    onBackClick: () -> Unit,
    viewModel: MovieDetailViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            uiState.value.isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            uiState.value.error != null -> {
                Column(modifier = Modifier.align(Alignment.Center)) {
                    Text("Error: ${uiState.value.error}")
                    Button(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            }
            uiState.value.movieDetail != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    val detail = uiState.value.movieDetail!!
                    Text(detail.title, style = MaterialTheme.typography.headlineLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Rating: ${detail.voteAverage}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Release Date: ${detail.releaseDate ?: "N/A"}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Runtime: ${detail.runtime ?: "N/A"} min")
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(detail.overview ?: "")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.toggleFavorite() }) {
                        Text(if (uiState.value.isFavorite) "Remove from Favorites" else "Add to Favorites")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            }
        }
    }
}
