package com.mephi.burhelper.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R

@Composable
fun ExpandableFab(
    onCreateClick: () -> Unit,
    onImportClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_xs))
    ) {
        if (isExpanded) {
            ExtendedFloatingActionButton(
                onClick = {
                    isExpanded = false // Закрываем меню после клика
                    onCreateClick()
                },
                text = { Text(text = stringResource(R.string.fab_create_document)) },
                icon = { Icon(Icons.Outlined.Add, contentDescription = null) }
            )

            ExtendedFloatingActionButton(
                onClick = {
                    isExpanded = false // Закрываем меню после клика
                    onImportClick()
                },
                text = { Text(text = stringResource(R.string.fab_import_template)) },
                icon = { Icon(Icons.Outlined.Upload, contentDescription = null) }
            )
        }

        FloatingActionButton(
            onClick = { isExpanded = !isExpanded }
        ) {
            Icon(
                imageVector = Icons.Outlined.Add,
                contentDescription = stringResource(R.string.fab_add_description)
            )
        }
    }
}