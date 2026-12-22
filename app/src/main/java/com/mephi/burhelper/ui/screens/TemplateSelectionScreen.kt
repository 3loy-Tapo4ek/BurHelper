package com.mephi.burhelper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.theme.AppTheme

@Composable
fun TemplateSelectionScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onBack: () -> Unit,
    onTemplateSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val waybillTitle = stringResource(R.string.waybill)

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_large))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = onBack,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_medium)),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = stringResource(R.string.emblem_placeholder))
                }

                FilledTonalIconButton(
                    onClick = onToggleTheme,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_medium)),
                ) {
                    Icon(
                        imageVector = if (isDarkTheme) {
                            Icons.Outlined.LightMode
                        } else {
                            Icons.Outlined.DarkMode
                        },
                        contentDescription = stringResource(R.string.toggle_theme)
                    )
                }
            }

            Text(
                text = stringResource(R.string.create_document),
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = stringResource(R.string.standard_templates),
                style = MaterialTheme.typography.titleMedium
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onTemplateSelected(waybillTitle) }
            ) {
                Text(
                    text = waybillTitle,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TemplateSelectionScreenPreview() {
    AppTheme(darkTheme = true) {
        TemplateSelectionScreen(
            isDarkTheme = true,
            onToggleTheme = {},
            onBack = {},
            onTemplateSelected = {}
        )
    }
}