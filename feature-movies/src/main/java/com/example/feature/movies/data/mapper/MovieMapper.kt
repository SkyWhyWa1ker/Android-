package com.example.feature.movies.data.mapper

import com.example.core.database.entity.FavoriteMovieEntity
import com.example.core.network.dto.MovieDetailDto
import com.example.core.network.dto.MovieDto
import com.example.feature.movies.domain.model.Movie
import com.example.feature.movies.domain.model.MovieDetail

fun MovieDto.toDomain(): Movie = Movie(
    id = id,
    title = title,
    posterPath = posterPath,
    voteAverage = voteAverage,
    overview = overview
)

fun MovieDetailDto.toDomain(): MovieDetail = MovieDetail(
    id = id,
    title = title,
    posterPath = posterPath,
    voteAverage = voteAverage,
    overview = overview,
    releaseDate = releaseDate,
    runtime = runtime
)

fun FavoriteMovieEntity.toDomain(): Movie = Movie(
    id = movieId,
    title = title,
    posterPath = posterPath,
    voteAverage = voteAverage,
    overview = null
)

fun Movie.toEntity(): FavoriteMovieEntity = FavoriteMovieEntity(
    movieId = id,
    title = title,
    posterPath = posterPath,
    voteAverage = voteAverage
)
