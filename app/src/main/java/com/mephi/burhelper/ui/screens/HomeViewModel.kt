package com.mephi.burhelper.ui.screens

import androidx.lifecycle.ViewModel
import com.mephi.burhelper.model.Waybill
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
        HomeUiState.Empty
    )
    val uiState = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { currentState ->
            if (currentState is HomeUiState.Content) {
                currentState.copy(searchQuery = query)
            } else currentState
        }
    }

    fun addDocument(document: Waybill?) {
        if (document == null) return

        _uiState.update { currentState ->
            when (currentState) {
                is HomeUiState.Content -> {
                    val currentDocs = currentState.documents

                    currentState.copy(
                        documents = listOf(document) + currentDocs
                    )
                }
                else -> HomeUiState.Content(documents = listOf(document))
            }
        }
    }

    //Удаление документа
    //Если список пуст - обновляем состояние
    fun onDeleteDocument(id: String) {
        _uiState.update { currentState ->
            if (currentState is HomeUiState.Content) {
                val newDocs = currentState.documents.filterNot { it.id == id }
                if (newDocs.isEmpty()) {
                    HomeUiState.Empty
                } else {
                    currentState.copy(documents = newDocs)
                }
            } else currentState
        }
    }

    //обработка ссылки
    fun onDocumentLinkReceived(title: String) {
//        if (title.isBlank()) return
//
//        _uiState.update { currentState ->
//            val currentDocs = if (currentState is HomeUiState.Content) currentState.documents else emptyList()
//
//            if (title in currentDocs) currentState
//            else HomeUiState.Content(
//                documents = listOf(title) + currentDocs,
//                searchQuery = if (currentState is HomeUiState.Content) currentState.searchQuery else "",
//            )
//        }
    }

    //Тут будет логика поведения при ошибке
    fun loadDocuments() {
//        //Пока просто ставим стейт в контент
//        _uiState.value = HomeUiState.Content(
//            documents = listOf("Стандартный_Документ.docx"),
//            searchQuery = "",
//        )
    }

    fun createShareLink(title: String): String {
        val encodedTitle = URLEncoder
            .encode(title, StandardCharsets.UTF_8.toString())
            .replace("+", "%20")
        return "$DEEP_LINK_SCHEME://$DEEP_LINK_HOST_DOCUMENT/$encodedTitle"
    }
}