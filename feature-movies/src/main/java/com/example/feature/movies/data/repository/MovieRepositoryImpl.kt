package com.example.feature.movies.data.repository

import com.example.core.database.dao.FavoriteMovieDao
import com.example.core.network.api.MovieService
import com.example.feature.movies.data.mapper.toDomain
import com.example.feature.movies.data.mapper.toEntity
import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.model.MovieDetail
import com.example.feature.movies.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val movieService: MovieService,
    private val favoriteMovieDao: FavoriteMovieDao,
    private val apiKey: String
) : MovieRepository {

    override suspend fun getPopularMovies(page: Int): List<Movie> {
        val response = movieService.getPopularMovies(apiKey, page)
        return response.results.map { it.toDomain() }
    }

    override suspend fun searchMovies(query: String, page: Int): List<Movie> {
        val response = movieService.searchMovies(apiKey, query, page)
        return response.results.map { it.toDomain() }
    }

    override suspend fun getMovieDetails(movieId: Int): MovieDetail {
        val response = movieService.getMovieDetails(movieId, apiKey)
        return response.toDomain()
    }

    override fun getFavoriteMovies(): Flow<List<Movie>> {
        return favoriteMovieDao.getAllFavorites().map { favorites ->
            favorites.map { it.toDomain() }
        }
    }

    override suspend fun addFavorite(movie: Movie) {
        favoriteMovieDao.addFavorite(movie.toEntity())
    }

    override suspend fun removeFavorite(movieId: Int) {
        val favorite = favoriteMovieDao.getFavoriteMovie(movieId) ?: return
        favoriteMovieDao.removeFavorite(favorite)
    }

    override suspend fun isFavorite(movieId: Int): Boolean {
        return favoriteMovieDao.isFavorite(movieId) > 0
    }
}
