package com.mephi.burhelper.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.screens.WizardUiState

@Composable
fun WizardStepScaffold(
    step: WizardUiState.WizardStep,
    uiState: WizardUiState.Content,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onBack: () -> Unit,
    onNextStep: () -> Unit,
    onNameChange: (String) -> Unit = {},
    onConfirmAdd: () -> Unit = {},
    onDismissAddDialog: () -> Unit = {},
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            WizardTopBar(
                currentStep = step.ordinal + 1,
                totalSteps = WizardUiState.WizardStep.entries.size,
                isDarkTheme = isDarkTheme,
                onBack = onBack,
                onToggleTheme = onToggleTheme
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        horizontal = dimensionResource(R.dimen.padding_medium),
                        vertical = dimensionResource(R.dimen.spacing_small)
                    )
            ) {
                WizardBottomBar(
                    uiState = uiState,
                    step = step,
                    onNextStep = onNextStep
                )
            }
        }
    ) { innerPadding ->
        if (uiState.dialog != null) {
            AddDialog(
                greetingText = dialogTitle(uiState.dialog.addingRole),
                employeeName = uiState.dialog.inputValue,
                onNameChange = onNameChange,
                onConfirm = onConfirmAdd,
                onDismiss = onDismissAddDialog
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = dimensionResource(R.dimen.padding_medium))
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
        ) {
            content()
        }
    }
}

@Composable
private fun dialogTitle(role: WizardUiState.Role): String {
    return when (role) {
        WizardUiState.Role.DRIVER,
        WizardUiState.Role.SENIOR,
        WizardUiState.Role.MEDICINE,
        WizardUiState.Role.TECH,
        WizardUiState.Role.SECURITY,
        WizardUiState.Role.RESPONSIBLE -> stringResource(R.string.enter_employee)

        WizardUiState.Role.CAR -> stringResource(R.string.car)
        WizardUiState.Role.REG_SIGN -> stringResource(R.string.reg_sign)
    }
}