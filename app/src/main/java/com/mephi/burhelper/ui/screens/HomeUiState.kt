package com.mephi.burhelper.ui.screens

sealed interface HomeUiState {

    data object Loading : HomeUiState

    data class Content(
        val documents: List<String>,
        val searchQuery: String
    ) : HomeUiState

    data object Empty : HomeUiState

    data class Error(
        val message: String
    ) : HomeUiState
}