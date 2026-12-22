package com.mephi.burhelper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.components.Chooser
import com.mephi.burhelper.ui.components.WizardStepScaffold

@Composable
fun CarSelectionScreen(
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
                step = WizardUiState.WizardStep.CAR_SELECTION,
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
                CarContent(
                    uiState = uiState,
                    onRoleSelect = onRoleSelect,
                    onAddClick = onAddClick
                )
            }
        }
    }
}


@Composable
private fun CarContent(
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
            text = stringResource(R.string.pick_car),
            style = MaterialTheme.typography.headlineLarge
        )

        Chooser(
            label = stringResource(R.string.car),
            placeholder = stringResource(R.string.car_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.CAR),
            selectedValue = uiState.carSelection.selectedCar,
            onOptionSelect = { selectedValue -> onRoleSelect(WizardUiState.Role.CAR, selectedValue) },
            onAddClick = {onAddClick(WizardUiState.Role.CAR)}
        )

        Chooser(
            label = stringResource(R.string.reg_sign),
            placeholder = stringResource(R.string.reg_sign_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.REG_SIGN),
            selectedValue = uiState.carSelection.selectedRegSign,
            onOptionSelect = {selectedValue -> onRoleSelect(WizardUiState.Role.REG_SIGN, selectedValue) },
            onAddClick = { onAddClick(WizardUiState.Role.REG_SIGN) }
        )
    }
}