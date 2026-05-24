package com.example.feature.movies.domain.usecase

import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.repository.MovieRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetPopularMoviesUseCaseTest {

    private val movieRepository = mockk<MovieRepository>()
    private val useCase = GetPopularMoviesUseCase(movieRepository)

    @Test
    fun invoke_callsRepositoryGetPopularMovies() = runBlocking {
        // Arrange
        val mockMovie = Movie(
            id = 1,
            title = "Popular Movie",
            posterPath = "/test.jpg",
            voteAverage = 8.0,
            overview = "Overview"
        )
        coEvery { movieRepository.getPopularMovies(1) } returns listOf(mockMovie)

        // Act
        val result = useCase(1)

        // Assert
        assertEquals(1, result.size)
        assertEquals("Popular Movie", result[0].title)
    }
}
