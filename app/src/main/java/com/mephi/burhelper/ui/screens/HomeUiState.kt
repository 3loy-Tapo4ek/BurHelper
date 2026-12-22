package com.mephi.burhelper.ui.screens

import com.mephi.burhelper.model.Waybill

sealed interface HomeUiState {

    data object Loading : HomeUiState

    data class Content(
        val documents: List<Waybill> = emptyList(),
        val searchQuery: String = ""
    ) : HomeUiState

    data object Empty : HomeUiState

    data class Error(
        val message: String
    ) : HomeUiState
}