package com.mephi.burhelper.ui.screens

sealed interface HomeUiState {
    val isDarkTheme: Boolean

    data class Loading(override val isDarkTheme: Boolean) : HomeUiState

    data class Content(
        val documents: List<String>,
        val searchQuery: String,
        override val isDarkTheme: Boolean
    ) : HomeUiState

    data class Empty(override val isDarkTheme: Boolean) : HomeUiState

    data class Error(
        val message: String,
        override val isDarkTheme: Boolean
    ) : HomeUiState
}