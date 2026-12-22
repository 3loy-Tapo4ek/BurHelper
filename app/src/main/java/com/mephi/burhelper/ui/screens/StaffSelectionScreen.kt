package com.mephi.burhelper.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
fun StaffSelectionScreen(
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
                step = WizardUiState.WizardStep.STAFF_SELECTION,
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
                StaffContent(
                    uiState = uiState,
                    onRoleSelect = onRoleSelect,
                    onAddClick = onAddClick
                )
            }
        }
    }
}


@Composable
private fun StaffContent(
    modifier: Modifier = Modifier,
    uiState: WizardUiState.Content,
    onRoleSelect: (WizardUiState.Role, String) -> Unit,
    onAddClick: (WizardUiState.Role) -> Unit,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        Text(
            text = stringResource(R.string.pick_staff),
            style = MaterialTheme.typography.headlineLarge
        )

        Chooser(
            label = stringResource(R.string.medicine),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.MEDICINE),
            selectedValue = uiState.staffSelection.selectedMedicine,
            onOptionSelect = { selectedValue -> onRoleSelect(WizardUiState.Role.MEDICINE, selectedValue) },
            onAddClick = {onAddClick(WizardUiState.Role.MEDICINE)}
        )

        Chooser(
            label = stringResource(R.string.tech),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.TECH),
            selectedValue = uiState.staffSelection.selectedTech,
            onOptionSelect = {selectedValue -> onRoleSelect(WizardUiState.Role.TECH, selectedValue) },
            onAddClick = { onAddClick(WizardUiState.Role.TECH) }
        )

        Chooser(
            label = stringResource(R.string.security),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.SECURITY),
            selectedValue = uiState.staffSelection.selectedSecurity,
            onOptionSelect = {selectedValue -> onRoleSelect(WizardUiState.Role.SECURITY, selectedValue) },
            onAddClick = { onAddClick(WizardUiState.Role.SECURITY) }
        )

        Chooser(
            label = stringResource(R.string.responsible),
            placeholder = stringResource(R.string.employee_placeholder),
            options = uiState.optionsForRole(WizardUiState.Role.RESPONSIBLE),
            selectedValue = uiState.staffSelection.selectedResponsible,
            onOptionSelect = {selectedValue -> onRoleSelect(WizardUiState.Role.RESPONSIBLE, selectedValue) },
            onAddClick = { onAddClick(WizardUiState.Role.RESPONSIBLE) }
        )
    }
}