package com.mephi.burhelper.ui.screens


sealed interface WizardUiState
{

    enum class EmployeeRole {DRIVER, SENIOR}
    data class Content(
        val driverList: List<String>,
        val seniorList: List<String>,
        val selectedDriver: String?,
        val selectedSenior: String?,
        val addingRole: EmployeeRole?,
        val employeeName: String
    ) : WizardUiState {

        fun isFilled() = selectedDriver != null && selectedSenior != null
    }
}