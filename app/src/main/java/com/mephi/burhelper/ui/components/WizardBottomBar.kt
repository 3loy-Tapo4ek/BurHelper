package com.mephi.burhelper.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.screens.WizardUiState

@Composable
fun WizardBottomBar(
    uiState: WizardUiState.Content,
    step: WizardUiState.WizardStep,
    modifier: Modifier = Modifier,
    onNextStep: () -> Unit,
) {
    Button(
        modifier = modifier.fillMaxWidth(),
        onClick = onNextStep,
        enabled = uiState.isStepValid(step)
    ) {
        Text(text = stringResource(R.string.next_step))

        Spacer(Modifier.width(dimensionResource(R.dimen.spacing_small)))

        Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
            contentDescription = stringResource(R.string.next_step)
        )
    }
}