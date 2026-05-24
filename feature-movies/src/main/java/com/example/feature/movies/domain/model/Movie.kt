package com.example.feature.movies.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val overview: String?
)

data class MovieDetail(
    val id: Int,
    val title: String,
    val posterPath: String?,
    val voteAverage: Double,
    val overview: String?,
    val releaseDate: String?,
    val runtime: Int?
)
