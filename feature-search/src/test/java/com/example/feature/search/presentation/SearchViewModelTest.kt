package com.example.feature.search.presentation

import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.usecase.SearchMoviesUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchViewModelTest {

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
    fun searchPopulatesMovies() = runBlocking {
        // Arrange
        val mockMovie = Movie(1, "Found Movie", "/test.jpg", 7.5, "Desc")
        coEvery { searchMoviesUseCase("query", 1) } returns listOf(mockMovie)
        val viewModel = SearchViewModel(searchMoviesUseCase)

        // Act
        viewModel.search("query")
        Thread.sleep(100) // Wait for coroutine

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
