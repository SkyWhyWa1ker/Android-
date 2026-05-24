package com.example.feature.favorites.presentation

import androidx.lifecycle.ViewModel
import com.example.feature.movies.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {

    val favorites: StateFlow<List<com.example.feature.movies.domain.model.Movie>> =
        movieRepository.getFavoriteMovies() as StateFlow<List<com.example.feature.movies.domain.model.Movie>>
}
