package com.mephi.burhelper.ui.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class WizardViewModel : ViewModel()
{
    private val _uiState = MutableStateFlow<WizardUiState>(
        WizardUiState.Content(
            driverList = emptyList(),
            seniorList = emptyList(),
            selectedDriver = null,
            selectedSenior = null,
            addingRole = null,
            employeeName = "",
        )
    )

    val uiState = _uiState.asStateFlow()

    //Функции

    fun startWizard() {
        _uiState.update { currentState ->
            WizardUiState.Content(
                driverList = emptyList(),
                seniorList = emptyList(),
                selectedDriver = null,
                selectedSenior = null,
                addingRole = null,
                employeeName = ""
            )
        }
    }

    fun onDriverSelect(driver: String) {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(selectedDriver = driver)
            } else {
                currentState
            }
        }
    }

    fun onSeniorSelect(senior: String) {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(selectedSenior = senior)
            } else {
                currentState
            }
        }
    }

    fun onDriverAddClick() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(addingRole = WizardUiState.EmployeeRole.DRIVER)
            } else {
                currentState
            }
        }
    }

    fun onSeniorAddClick() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(addingRole = WizardUiState.EmployeeRole.SENIOR)
            } else {
                currentState
            }
        }
    }

    fun onDismissAddDialog() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(addingRole = null)
            } else {
                currentState
            }
        }
    }

    fun onNameChange(name: String) {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                currentState.copy(employeeName = name)
            } else {
                currentState
            }
        }
    }

    fun onConfirmAddEmployee() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content) {
                val validName = currentState.employeeName.trim().takeIf(String::isNotEmpty) ?: return

                when(currentState.addingRole) {
                    WizardUiState.EmployeeRole.DRIVER -> {
                        currentState.copy(
                            driverList = (currentState.driverList + validName).distinct(),
                            selectedDriver = currentState.employeeName,
                            addingRole = null,
                            employeeName = ""
                            )
                    }
                    WizardUiState.EmployeeRole.SENIOR -> {
                        currentState.copy(
                            seniorList = (currentState.seniorList + validName).distinct(),
                            selectedSenior = currentState.employeeName,
                            addingRole = null,
                            employeeName = ""
                        )
                    }
                    else -> currentState
                }
            } else {
                currentState
            }
        }
    }

}