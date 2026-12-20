package com.mephi.burhelper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.components.DocumentCard
import com.mephi.burhelper.ui.components.ExpandableFab
import com.mephi.burhelper.ui.theme.AppTheme

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    isDarkTheme: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onToggleTheme: () -> Unit,
    onCreateDocument: () -> Unit,
    onDeleteDocument: (String) -> Unit,
    onShareDocument: (String) -> Unit,
    onImportDocument: () -> Unit,
    onDocumentClick: (String) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            // FAB показываем когда есть контент или список пуст (чтобы можно было создать первый документ)
            if (uiState is HomeUiState.Content || uiState is HomeUiState.Empty) {
                ExpandableFab(
                    onCreateClick = onCreateDocument,
                    onImportClick = onImportDocument
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
        ) {
            HomeTopBar(
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )

            when (uiState) {
                is HomeUiState.Loading -> HomeLoadingContent(
                    modifier = Modifier.weight(1f)
                )

                is HomeUiState.Empty -> HomeEmptyContent(
                    modifier = Modifier.weight(1f)
                )

                is HomeUiState.Error -> HomeErrorContent(
                    message = uiState.message,
                    onRetry = onRetry,
                    modifier = Modifier.weight(1f)
                )

                is HomeUiState.Content -> HomeDocumentsContent(
                    documents = uiState.documents,
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    onDeleteDocument = onDeleteDocument,
                    onShareDocument = onShareDocument,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun HomeTopBar(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        Text(
            modifier = Modifier.align(Alignment.Center),
            text = stringResource(R.string.emblem_placeholder)
        )

        FilledTonalIconButton(
            modifier = Modifier.align(Alignment.CenterEnd),
            shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_medium)),
            onClick = onToggleTheme
        ) {
            Icon(
                imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                contentDescription = stringResource(R.string.toggle_theme)
            )
        }
    }
}

@Composable
private fun HomeDocumentsContent(
    documents: List<String>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onDeleteDocument: (String) -> Unit,
    onShareDocument: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val datePlaceholder = stringResource(R.string.document_date_placeholder)

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            singleLine = true,
            placeholder = { Text(text = stringResource(R.string.home_search_placeholder)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Menu,
                    contentDescription = stringResource(R.string.cd_filters)
                )
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = stringResource(R.string.cd_search)
                )
            },
            shape = CircleShape,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Text(
            text = stringResource(R.string.home_documents_title),
            style = MaterialTheme.typography.headlineLarge
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_large))
        ) {
            items(documents) { title ->
                DocumentCard(
                    title = title,
                    date = datePlaceholder,
                    onShareClick = { onShareDocument(title) },
                    onDeleteClick = { onDeleteDocument(title) }
                )
            }
        }
    }
}

@Composable
private fun HomeLoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun HomeEmptyContent(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.Description,
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.document_icon_size)),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_medium)))
        Text(
            text = stringResource(R.string.home_empty_title),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_xs)))
        Text(
            text = stringResource(R.string.home_empty_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun HomeErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.ErrorOutline,
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.document_icon_size)),
            tint = MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_medium)))
        Text(
            text = stringResource(R.string.home_error_title),
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_xs)))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_large)))
        Button(onClick = onRetry) {
            Text(text = stringResource(R.string.action_retry))
        }
    }
}

// --- Превьюшки

@Preview(showBackground = true, name = "Content")
@Composable
private fun HomeScreenContentPreview() {
    AppTheme(darkTheme = true) {
        HomeScreen(
            uiState = HomeUiState.Content(
                documents = listOf("Документ.docx", "Отчет.pdf", "Таблица.xlsx"),
                searchQuery = ""
            ),
            onSearchQueryChange = {},
            onToggleTheme = {},
            onCreateDocument = {},
            onDeleteDocument = {},
            onShareDocument = {},
            onImportDocument = {},
            onDocumentClick = {},
            onRetry = {},
            isDarkTheme = true
        )
    }
}

@Preview(showBackground = true, name = "Loading")
@Composable
private fun HomeScreenLoadingPreview() {
    AppTheme(darkTheme = true) {
        HomeScreen(
            uiState = HomeUiState.Loading,
            onSearchQueryChange = {},
            onToggleTheme = {},
            onCreateDocument = {},
            onDeleteDocument = {},
            onShareDocument = {},
            onImportDocument = {},
            onDocumentClick = {},
            onRetry = {},
            isDarkTheme = true
        )
    }
}

@Preview(showBackground = true, name = "Empty")
@Composable
private fun HomeScreenEmptyPreview() {
    AppTheme(darkTheme = true) {
        HomeScreen(
            uiState = HomeUiState.Empty,
            onSearchQueryChange = {},
            onToggleTheme = {},
            onCreateDocument = {},
            onDeleteDocument = {},
            onShareDocument = {},
            onImportDocument = {},
            onDocumentClick = {},
            onRetry = {},
            isDarkTheme = true
        )
    }
}

@Preview(showBackground = true, name = "Error")
@Composable
private fun HomeScreenErrorPreview() {
    AppTheme(darkTheme = true) {
        HomeScreen(
            uiState = HomeUiState.Error(
                message = "Не удалось загрузить список документов"
            ),
            onSearchQueryChange = {},
            onToggleTheme = {},
            onCreateDocument = {},
            onDeleteDocument = {},
            onShareDocument = {},
            onImportDocument = {},
            onDocumentClick = {},
            onRetry = {},
            isDarkTheme = true
        )
    }
}