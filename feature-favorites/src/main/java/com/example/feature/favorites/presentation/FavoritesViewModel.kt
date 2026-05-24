package com.example.feature.favorites.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val movieRepository: MovieRepository
) : ViewModel() {

    val favorites: StateFlow<List<Movie>> = movieRepository.getFavoriteMovies()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
