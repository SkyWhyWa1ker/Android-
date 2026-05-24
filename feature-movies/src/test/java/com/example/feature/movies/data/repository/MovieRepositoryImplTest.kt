package com.example.feature.movies.data.repository

import com.example.core.database.dao.FavoriteMovieDao
import com.example.core.database.entity.FavoriteMovieEntity
import com.example.core.network.api.MovieService
import com.example.core.network.dto.MovieDto
import com.example.core.network.dto.PopularMoviesResponse
import com.example.feature.movies.domain.model.Movie
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieRepositoryImplTest {

    private val movieService = mockk<MovieService>()
    private val favoriteMovieDao = mockk<FavoriteMovieDao>(relaxed = true)
    private val repository = MovieRepositoryImpl(
        movieService = movieService,
        favoriteMovieDao = favoriteMovieDao,
        apiKey = "test_key"
    )

    @Test
    fun getPopularMovies_returnsMovieList() = runBlocking {
        // Arrange
        val mockMovieDto = MovieDto(
            id = 1,
            title = "Test Movie",
            posterPath = "/test.jpg",
            voteAverage = 8.5,
            overview = "Test overview"
        )
        val response = PopularMoviesResponse(
            results = listOf(mockMovieDto),
            page = 1,
            totalPages = 10
        )
        coEvery { movieService.getPopularMovies("test_key", 1) } returns response

        // Act
        val result = repository.getPopularMovies(1)

        // Assert
        assertEquals(1, result.size)
        assertEquals("Test Movie", result[0].title)
        coVerify { movieService.getPopularMovies("test_key", 1) }
    }

    @Test
    fun isFavorite_returnsFalseWhenNotFavorited() = runBlocking {
        // Arrange
        coEvery { favoriteMovieDao.isFavorite(1) } returns 0

        // Act
        val result = repository.isFavorite(1)

        // Assert
        assertEquals(false, result)
    }

    @Test
    fun isFavorite_returnsTrueWhenFavorited() = runBlocking {
        // Arrange
        coEvery { favoriteMovieDao.isFavorite(1) } returns 1

        // Act
        val result = repository.isFavorite(1)

        // Assert
        assertEquals(true, result)
    }
}
