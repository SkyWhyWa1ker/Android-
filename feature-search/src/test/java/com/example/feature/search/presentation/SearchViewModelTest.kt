package com.example.feature.search.presentation

import com.example.feature.search.MainDispatcherRule
import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.usecase.SearchMoviesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SearchViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val searchMoviesUseCase = mockk<SearchMoviesUseCase>()

    @Test
    fun searchWithEmptyQueryReturnsEmpty() {
        // Arrange
        val viewModel = SearchViewModel(searchMoviesUseCase)

        // Act
        viewModel.search("")

        // Assert
        assertEquals(0, viewModel.uiState.value.movies.size)
    }

    @Test
    fun searchPopulatesMovies() = runTest {
        // Arrange
        val mockMovie = Movie(1, "Found Movie", "/test.jpg", 7.5, "Desc")
        coEvery { searchMoviesUseCase("query", 1) } returns listOf(mockMovie)
        val viewModel = SearchViewModel(searchMoviesUseCase)

        // Act
        viewModel.search("query")

        // Assert
        assertEquals(1, viewModel.uiState.value.movies.size)
    }

    @Test
    fun updateSearchQueryChangesState() {
        // Arrange
        val viewModel = SearchViewModel(searchMoviesUseCase)

        // Act
        viewModel.updateSearchQuery("test query")

        // Assert
        assertEquals("test query", viewModel.uiState.value.searchQuery)
    }
}
