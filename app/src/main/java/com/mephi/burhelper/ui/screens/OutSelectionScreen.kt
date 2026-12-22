package com.mephi.burhelper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.components.WizardStepScaffold
import kotlin.time.Clock
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun OutSelectionScreen(
    uiState: WizardUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onOdometerChange: (WizardUiState.WizardStep, String) -> Unit,
    onTimeChange: (WizardUiState.WizardStep, Int, Int) -> Unit,
    onBack: () -> Unit,
    onNextStep: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is WizardUiState.Content -> {
            WizardStepScaffold(
                step = WizardUiState.WizardStep.OUT_SELECTION,
                uiState = uiState,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = onBack,
                onNextStep = onNextStep,
                modifier = modifier
            ) {
                OutContent(
                    uiState = uiState,
                    onOdometerChange = onOdometerChange,
                    onTimeChange = onTimeChange
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OutContent(
    uiState: WizardUiState.Content,
    onOdometerChange: (WizardUiState.WizardStep, String) -> Unit,
    onTimeChange: (WizardUiState.WizardStep, Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val step = WizardUiState.WizardStep.OUT_SELECTION

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        Text(
            text = stringResource(R.string.pick_out),
            style = MaterialTheme.typography.headlineLarge
        )

        OutlinedTextField(
            value = uiState.outSelection.odometer ?: stringResource(R.string.odometer_placeholder),
            onValueChange = { newValue -> onOdometerChange(step, newValue) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.odometer)) },
            placeholder = { Text(stringResource(R.string.odometer_placeholder)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        val timePickerState = rememberTimePickerState(
            initialHour = uiState.outSelection.selectedHours ?: 0,
            initialMinute = uiState.outSelection.selectedMinutes ?: 0,
            is24Hour = true
        )

        LaunchedEffect(timePickerState.hour, timePickerState.minute) {
            onTimeChange(step, timePickerState.hour, timePickerState.minute)
        }

        TimeInput(
            state = timePickerState
        )
    }
}