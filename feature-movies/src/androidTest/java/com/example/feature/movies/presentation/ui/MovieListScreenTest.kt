package com.example.feature.movies.presentation.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class MovieListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun movieCardDisplaysTitle() {
        // Arrange
        val mockMovie = com.example.feature.movies.domain.model.Movie(
            id = 1,
            title = "Test Movie Title",
            posterPath = null,
            voteAverage = 8.0,
            overview = "Test overview"
        )

        // Act
        composeTestRule.setContent {
            MovieCard(mockMovie) { }
        }

        // Assert
        composeTestRule.onNodeWithText("Test Movie Title").assertExists()
    }

    @Test
    fun movieCardDisplaysRating() {
        // Arrange
        val mockMovie = com.example.feature.movies.domain.model.Movie(
            id = 2,
            title = "Another Movie",
            posterPath = null,
            voteAverage = 7.5,
            overview = "Overview"
        )

        // Act
        composeTestRule.setContent {
            MovieCard(mockMovie) { }
        }

        // Assert
        composeTestRule.onNodeWithText("Rating: 7.5").assertExists()
    }
}
