package com.example.feature.movies.domain.usecase

import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.model.MovieDetail
import com.example.feature.movies.domain.repository.MovieRepository
import javax.inject.Inject

class GetPopularMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(page: Int = 1): List<Movie> {
        return repository.getPopularMovies(page)
    }
}

class SearchMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(query: String, page: Int = 1): List<Movie> {
        return repository.searchMovies(query, page)
    }
}

class GetMovieDetailsUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): MovieDetail {
        return repository.getMovieDetails(movieId)
    }
}

class AddFavoriteUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movie: Movie) {
        repository.addFavorite(movie)
    }
}

class RemoveFavoriteUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int) {
        repository.removeFavorite(movieId)
    }
}
