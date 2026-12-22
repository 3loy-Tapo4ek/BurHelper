package com.mephi.burhelper.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.components.Chooser
import com.mephi.burhelper.ui.components.WizardStepScaffold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverSelectionScreen(
    uiState: WizardUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onBack: () -> Unit,
    onNextStep: () -> Unit,
    onRoleSelect: (WizardUiState.Role, String) -> Unit,
    onAddClick: (WizardUiState.Role) -> Unit,
    onNameChange: (String) -> Unit,
    onConfirmAdd: () -> Unit,
    onDismissAddDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is WizardUiState.Content -> {
            WizardStepScaffold(
                step = WizardUiState.WizardStep.DRIVER_SELECTION,
                uiState = uiState,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = onBack,
                onNextStep = onNextStep,
                onNameChange = onNameChange,
                onConfirmAdd = onConfirmAdd,
                onDismissAddDialog = onDismissAddDialog,
                modifier = modifier
            ) {
                DriverContent(
                    uiState = uiState,
                    onRoleSelect = onRoleSelect,
                    onAddClick = onAddClick
                )
            }
        }
    }
}


@Composable
private fun DriverContent(
    modifier: Modifier = Modifier,
    uiState: WizardUiState.Content,
    onRoleSelect: (WizardUiState.Role, String) -> Unit,
    onAddClick: (WizardUiState.Role) -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        Text(
            text = stringResource(R.string.pick_driver),
            style = MaterialTheme.typography.headlineLarge
        )

        Chooser(
            label = stringResource(R.string.driver),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.DRIVER),
            selectedValue = uiState.driverSelection.selectedDriver,
            onOptionSelect = { selectedValue -> onRoleSelect(WizardUiState.Role.DRIVER, selectedValue) },
            onAddClick = {onAddClick(WizardUiState.Role.DRIVER)}
        )

        Chooser(
            label = stringResource(R.string.senior),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.SENIOR),
            selectedValue = uiState.driverSelection.selectedSenior,
            onOptionSelect = {selectedValue -> onRoleSelect(WizardUiState.Role.SENIOR, selectedValue) },
            onAddClick = { onAddClick(WizardUiState.Role.SENIOR) }
        )
    }
}