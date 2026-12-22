package com.mephi.burhelper.ui.screens

import androidx.lifecycle.ViewModel
import com.mephi.burhelper.model.TripPoint
import com.mephi.burhelper.model.Waybill
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class WizardViewModel : ViewModel()
{
    private val _uiState = MutableStateFlow<WizardUiState>(
        WizardUiState.Content()
    )

    val uiState = _uiState.asStateFlow()

    //Приватные функции
    private fun withSelectedRole(
        currentState: WizardUiState.Content,
        role: WizardUiState.Role,
        value: String
    ) =
        when (role)
        {
            WizardUiState.Role.DRIVER -> currentState.copy(
                driverSelection = currentState.driverSelection.copy(selectedDriver = value)
            )

            WizardUiState.Role.SENIOR -> currentState.copy(
                driverSelection = currentState.driverSelection.copy(selectedSenior = value)
            )

            WizardUiState.Role.MEDICINE -> currentState.copy(
                staffSelection = currentState.staffSelection.copy(selectedMedicine = value)
            )

            WizardUiState.Role.TECH -> currentState.copy(
                staffSelection = currentState.staffSelection.copy(selectedTech = value)
            )

            WizardUiState.Role.SECURITY -> currentState.copy(
                staffSelection = currentState.staffSelection.copy(selectedSecurity = value)
            )

            WizardUiState.Role.RESPONSIBLE -> currentState.copy(
                staffSelection = currentState.staffSelection.copy(selectedResponsible = value)
            )

            WizardUiState.Role.CAR -> currentState.copy(
                carSelection = currentState.carSelection.copy(selectedCar = value)
            )

            WizardUiState.Role.REG_SIGN -> currentState.copy(
                carSelection = currentState.carSelection.copy(selectedRegSign = value)
            )
        }

    //Функции

    fun startWizard()
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                currentState.copy(
                    driverSelection = WizardUiState.DriverState(),
                    staffSelection = WizardUiState.StaffState(),
                    carSelection = WizardUiState.CarState(),
                    outSelection = WizardUiState.OutState(),
                    inSelection = WizardUiState.InState(),
                    dialog = null
                )
            } else
            {
                currentState
            }
        }
    }

    fun onRoleSelect(role: WizardUiState.Role, value: String)
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                withSelectedRole(currentState, role, value)
            } else
            {
                currentState
            }
        }
    }

    fun onOdometerChange(step: WizardUiState.WizardStep, value: String)
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                val validValue = value
                    .filter { it.isDigit() }
                    .take(7)
                when (step)
                {
                    WizardUiState.WizardStep.OUT_SELECTION ->
                        currentState.copy(
                            outSelection = currentState.outSelection.copy(odometer = validValue)
                        )

                    WizardUiState.WizardStep.IN_SELECTION ->
                        currentState.copy(
                            inSelection = currentState.inSelection.copy(odometer = validValue)
                        )

                    else -> currentState
                }
            } else
            {
                currentState
            }
        }
    }

    fun onTimeChange(step: WizardUiState.WizardStep, hour: Int, minute: Int)
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                when (step)
                {
                    WizardUiState.WizardStep.OUT_SELECTION ->
                        currentState.copy(
                            outSelection = currentState.outSelection.copy(
                                selectedHours = hour,
                                selectedMinutes = minute
                            )
                        )

                    WizardUiState.WizardStep.IN_SELECTION ->
                        currentState.copy(
                            inSelection = currentState.inSelection.copy(
                                selectedHours = hour,
                                selectedMinutes = minute
                            )
                        )

                    else -> currentState
                }
            } else
            {
                currentState
            }
        }
    }

    @OptIn(ExperimentalTime::class)
    fun prepareOutStep() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content &&
                (currentState.outSelection.selectedHours == null ||
                        currentState.outSelection.selectedMinutes == null)
            ) {
                val now = Clock.System.now()
                    .toLocalDateTime(TimeZone.currentSystemDefault())
                    .time

                currentState.copy(
                    outSelection = currentState.outSelection.copy(
                        selectedHours = now.hour,
                        selectedMinutes = now.minute
                    )
                )
            } else {
                currentState
            }
        }
    }

    @OptIn(ExperimentalTime::class)
    fun prepareInStep() {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content &&
                (currentState.inSelection.selectedHours == null ||
                        currentState.inSelection.selectedMinutes == null)
            ) {
                val now = Clock.System.now()
                    .toLocalDateTime(TimeZone.currentSystemDefault())
                    .time

                currentState.copy(
                    inSelection = currentState.inSelection.copy(
                        selectedHours = now.hour,
                        selectedMinutes = now.minute
                    )
                )
            } else {
                currentState
            }
        }
    }

    fun onAddClick(role: WizardUiState.Role)
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                currentState.copy(dialog = WizardUiState.Dialog(role))
            } else
            {
                currentState
            }
        }
    }

    fun onDismissAddDialog()
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                currentState.copy(dialog = null)
            } else
            {
                currentState
            }
        }
    }

    fun onNameChange(name: String)
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content)
            {
                currentState.copy(dialog = currentState.dialog?.copy(inputValue = name))
            } else
            {
                currentState
            }
        }
    }

    fun onConfirmAdd()
    {
        _uiState.update { currentState ->
            if (currentState is WizardUiState.Content && currentState.dialog != null)
            {

                val validValue =
                    currentState.dialog.inputValue.trim().takeIf(String::isNotEmpty) ?: return
                val role = currentState.dialog.addingRole
                val updatedList = (currentState.optionsForRole(role) + validValue).distinct()
                withSelectedRole(
                    currentState.copy(
                        roleLists = currentState.roleLists + (role to updatedList),
                        dialog = null
                    ),
                    role = role,
                    value = validValue
                )
            } else
            {
                currentState
            }
        }
    }

    fun createWaybill() = (_uiState.value as? WizardUiState.Content)?.toWaybill()

}