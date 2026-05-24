package com.example.feature.movies.domain.repository

import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.model.MovieDetail
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getPopularMovies(page: Int): List<Movie>
    suspend fun searchMovies(query: String, page: Int): List<Movie>
    suspend fun getMovieDetails(movieId: Int): MovieDetail
    fun getFavoriteMovies(): Flow<List<Movie>>
    suspend fun addFavorite(movie: Movie)
    suspend fun removeFavorite(movieId: Int)
    suspend fun isFavorite(movieId: Int): Boolean
}
