package com.example.feature.movies.di

import com.example.feature.movies.data.repository.MovieRepositoryImpl
import com.example.feature.movies.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MoviesModule {

    @Singleton
    @Provides
    fun provideApiKey(): String = "94ed557268c77c1b03f45bd6bcf10ff6"

    @Singleton
    @Provides
    fun provideMovieRepository(
        impl: MovieRepositoryImpl
    ): MovieRepository = impl
}
