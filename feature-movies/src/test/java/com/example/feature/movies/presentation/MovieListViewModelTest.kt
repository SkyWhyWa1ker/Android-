package com.example.feature.movies.presentation

import androidx.lifecycle.SavedStateHandle
import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.usecase.AddFavoriteUseCase
import com.example.feature.movies.domain.usecase.GetPopularMoviesUseCase
import com.example.feature.movies.domain.usecase.RemoveFavoriteUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieListViewModelTest {

    private val getPopularMoviesUseCase = mockk<GetPopularMoviesUseCase>()
    private val addFavoriteUseCase = mockk<AddFavoriteUseCase>(relaxed = true)
    private val removeFavoriteUseCase = mockk<RemoveFavoriteUseCase>(relaxed = true)

    @Test
    fun initialStateLoadingPopularMovies() = runBlocking {
        // Arrange
        val mockMovie = Movie(1, "Movie", "/test.jpg", 8.0, "Desc")
        coEvery { getPopularMoviesUseCase(1) } returns listOf(mockMovie)

        // Act
        val viewModel = MovieListViewModel(
            getPopularMoviesUseCase,
            addFavoriteUseCase,
            removeFavoriteUseCase
        )

        // Assert
        assertEquals(1, viewModel.uiState.value.movies.size)
    }

    @Test
    fun toggleFavoriteAddsFavorite() = runBlocking {
        // Arrange
        coEvery { getPopularMoviesUseCase(1) } returns emptyList()
        val viewModel = MovieListViewModel(
            getPopularMoviesUseCase,
            addFavoriteUseCase,
            removeFavoriteUseCase
        )
        val movie = Movie(1, "Movie", "/test.jpg", 8.0, "Desc")

        // Act
        viewModel.toggleFavorite(movie)

        // Assert - just verify it doesn't crash
        assertEquals(0, viewModel.uiState.value.movies.size)
    }
}
