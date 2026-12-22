package com.mephi.burhelper.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.screens.WizardUiState

@Composable
fun WizardTopBar(
    modifier: Modifier = Modifier,
    currentStep: Int,
    totalSteps: Int,
    isDarkTheme: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit
) {
    Row (
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = dimensionResource(R.dimen.padding_medium)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = spacedBy(dimensionResource(R.dimen.spacing_xs))
    ) {
        FilledTonalIconButton(
            shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_medium)),
            onClick = onBack
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = stringResource(R.string.back)
            )
        }

        val animatedProgress by animateFloatAsState(
            targetValue = currentStep.toFloat() / totalSteps.toFloat()
        )

        LinearProgressIndicator(
            modifier = Modifier.weight(1f),
            progress = { animatedProgress },
        )

        FilledTonalIconButton(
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

@Preview
@Composable
fun WizardTopBarPreview(){
    WizardTopBar(
        currentStep = WizardUiState.WizardStep.DRIVER_SELECTION.ordinal,
        totalSteps = WizardUiState.WizardStep.entries.size,
        isDarkTheme = true,
        onToggleTheme = {},
        onBack = {}
    )
}