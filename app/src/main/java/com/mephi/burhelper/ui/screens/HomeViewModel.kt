package com.mephi.burhelper.ui.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

class HomeViewModel : ViewModel() {

    companion object {
        private const val DEEP_LINK_SCHEME = "burhelper"
        private const val DEEP_LINK_HOST_DOCUMENT = "document"
    }

    private val _uiState = MutableStateFlow<HomeUiState>(
        HomeUiState.Content(
            documents = listOf("Стандартный_Документ.docx"),
            searchQuery = ""
        )
    )
    val uiState = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { currentState ->
            if (currentState is HomeUiState.Content) {
                currentState.copy(searchQuery = query)
            } else currentState
        }
    }

    fun onCreateDocument() {
        _uiState.update { currentState ->

            val currentDocs = if (currentState is HomeUiState.Content) currentState.documents else emptyList()

            val newTitle = "Документ_${currentDocs.size + 1}.docx"
            HomeUiState.Content(
                documents = listOf(newTitle) + currentDocs,
                searchQuery = if (currentState is HomeUiState.Content) currentState.searchQuery else "",
            )
        }
    }

    //Удаление документа
    //Если список пуст - обновляем состояние
    fun onDeleteDocument(title: String) {
        _uiState.update { currentState ->
            if (currentState is HomeUiState.Content) {
                val newDocs = currentState.documents.filterNot { it == title }
                if (newDocs.isEmpty()) {
                    HomeUiState.Empty
                } else {
                    currentState.copy(documents = newDocs)
                }
            } else currentState
        }
    }

    fun onCreateDocumentFromTemplate(templateName: String) {
        _uiState.update { currentState ->
            val currentDocs = if (currentState is HomeUiState.Content) currentState.documents else emptyList()

            val number = currentDocs.size + 1
            val title = "${templateName}_$number.pdf"

            HomeUiState.Content(
                documents = listOf(title) + currentDocs,
                searchQuery = if (currentState is HomeUiState.Content) currentState.searchQuery else "",
            )
        }
    }

    //обработка ссылки
    fun onDocumentLinkReceived(title: String) {
        if (title.isBlank()) return

        _uiState.update { currentState ->
            val currentDocs = if (currentState is HomeUiState.Content) currentState.documents else emptyList()

            if (title in currentDocs) currentState
            else HomeUiState.Content(
                documents = listOf(title) + currentDocs,
                searchQuery = if (currentState is HomeUiState.Content) currentState.searchQuery else "",
            )
        }
    }

    //Тут будет логика поведения при ошибке
    fun loadDocuments() {
        //Пока просто ставим стейт в контент
        _uiState.value = HomeUiState.Content(
            documents = listOf("Стандартный_Документ.docx"),
            searchQuery = "",
        )
    }

    fun createShareLink(title: String): String {
        val encodedTitle = URLEncoder
            .encode(title, StandardCharsets.UTF_8.toString())
            .replace("+", "%20")
        return "$DEEP_LINK_SCHEME://$DEEP_LINK_HOST_DOCUMENT/$encodedTitle"
    }
}