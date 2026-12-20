package com.mephi.burhelper.ui.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward

import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mephi.burhelper.R
import com.mephi.burhelper.ui.components.Chooser
import com.mephi.burhelper.ui.components.WizardTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DriverSelectionScreen(
    uiState: WizardUiState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onBack: () -> Unit,
    onNextStep: () -> Unit,
    onDriverSelect: (String) -> Unit,
    onSeniorSelect: (String) -> Unit,
    onDriverAddClick: () -> Unit,
    onSeniorAddClick: () -> Unit,
    onNameChange: (String) -> Unit,
    onConfirmAddEmployee: () -> Unit,
    onDismissAddDialog: () -> Unit,
    modifier: Modifier = Modifier
)
{
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding(),

        topBar = {
            WizardTopBar(
                currentStep = 1f,
                totalSteps = 5f,
                isDarkTheme = isDarkTheme,
                onBack = onBack,
                onToggleTheme = onToggleTheme
            )
        },

        bottomBar = {
            if (uiState is WizardUiState.Content) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onNextStep,
                    enabled = uiState.isFilled()
                ) {
                    Text(text = stringResource(R.string.next_step))

                    Spacer(Modifier.width(dimensionResource(R.dimen.spacing_small)))

                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = stringResource(R.string.next_step)
                    )
                }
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
            when (uiState)
            {
                is WizardUiState.Content ->
                {
                    if (uiState.addingRole != null) {
                        AddEmployeeDialog(
                            employeeName = uiState.employeeName,
                            onNameChange = onNameChange,
                            onConfirm = onConfirmAddEmployee,
                            onDismiss = onDismissAddDialog
                        )
                    }

                    DriverContent(
                        modifier = Modifier.weight(1f),
                        driverOptions = uiState.driverList,
                        selectedDriver = uiState.selectedDriver,
                        seniorOptions = uiState.seniorList,
                        selectedSenior = uiState.selectedSenior,
                        onDriverSelect = onDriverSelect,
                        onSeniorSelect = onSeniorSelect,
                        onDriverAddClick = onDriverAddClick,
                        onSeniorAddClick = onSeniorAddClick
                    )
                }
            }
        }
    }
}


@Composable
private fun DriverContent(
    modifier: Modifier = Modifier,
    driverOptions: List<String>,
    selectedDriver: String?,
    seniorOptions: List<String>,
    selectedSenior: String?,
    onDriverSelect: (String) -> Unit,
    onSeniorSelect: (String) -> Unit,
    onDriverAddClick: () -> Unit,
    onSeniorAddClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        Text(
            text = stringResource(R.string.pick_driver),
            style = MaterialTheme.typography.headlineLarge
        )

        Chooser(
            label = stringResource(R.string.driver),
            placeholder = stringResource(R.string.employee_placeholder),
            options = driverOptions,
            selectedValue = selectedDriver,
            onOptionSelect = { selectedDriver -> onDriverSelect(selectedDriver) },
            onAddClick = onDriverAddClick
        )

        Chooser(
            label = stringResource(R.string.senior),
            placeholder = stringResource(R.string.employee_placeholder),
            options = seniorOptions,
            selectedValue = selectedSenior,
            onOptionSelect = {selectedSenior -> onSeniorSelect(selectedSenior) },
            onAddClick = onSeniorAddClick
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddEmployeeDialog(
    employeeName: String,
    onNameChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier
    ) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_medium)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
            ) {
                Text(
                    text = stringResource(R.string.enter_employee),
                    style = MaterialTheme.typography.headlineSmall
                )

                OutlinedTextField(
                    value = employeeName,
                    onValueChange = onNameChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(text = stringResource(R.string.cancel))
                    }
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacing_small)))
                    Button(
                        onClick = onConfirm,
                        enabled = employeeName.isNotBlank()
                    ) {
                        Text(text = stringResource(R.string.add))
                    }
                }
            }
        }
    }
}