package com.example.core.database

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.core.database.entity.FavoriteMovieEntity
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FavoriteMovieDaoTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var database: AppDatabase
    private lateinit var dao: com.example.core.database.dao.FavoriteMovieDao

    @Before
    fun setupDatabase() {
        val context = InstrumentationRegistry.getInstrumentation().context
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = database.favoriteMovieDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun insertAndRetrieveFavoriteMovie() = runBlocking {
        // Arrange
        val movie = FavoriteMovieEntity(
            movieId = 1,
            title = "Test Movie",
            posterPath = "/test.jpg",
            voteAverage = 8.0
        )

        // Act
        dao.addFavorite(movie)
        val result = dao.getFavoriteMovie(1)

        // Assert
        assert(result != null)
        assert(result?.title == "Test Movie")
    }

    @Test
    fun isFavoriteReturnsTrueWhenExists() = runBlocking {
        // Arrange
        val movie = FavoriteMovieEntity(
            movieId = 2,
            title = "Test",
            posterPath = null,
            voteAverage = 7.0
        )
        dao.addFavorite(movie)

        // Act
        val result = dao.isFavorite(2)

        // Assert
        assert(result > 0)
    }

    @Test
    fun isFavoriteReturnsFalseWhenNotExists() = runBlocking {
        // Act
        val result = dao.isFavorite(999)

        // Assert
        assert(result == 0)
    }
}
