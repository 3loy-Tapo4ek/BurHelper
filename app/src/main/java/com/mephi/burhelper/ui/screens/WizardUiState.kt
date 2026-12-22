package com.mephi.burhelper.ui.screens

sealed interface WizardUiState
{
    enum class Role {
        DRIVER,
        SENIOR,
        MEDICINE,
        TECH,
        SECURITY,
        RESPONSIBLE,
        CAR,
        REG_SIGN
    }

    enum class WizardStep {
        DRIVER_SELECTION,
        STAFF_SELECTION,
        CAR_SELECTION,
        OUT_SELECTION,
        IN_SELECTION
    }

    data class Dialog(
        val addingRole: Role,
        val inputValue: String = ""
    )

    data class DriverState(
        val selectedDriver: String? = null,
        val selectedSenior: String? = null
    ) {
        fun isValid() = selectedDriver != null && selectedSenior != null
    }

    data class StaffState(
        val selectedMedicine: String? = null,
        val selectedTech: String? = null,
        val selectedSecurity: String? = null,
        val selectedResponsible: String? = null
    ) {
        fun isValid() = selectedMedicine != null && selectedTech != null
                && selectedSecurity != null && selectedResponsible != null
    }

    data class CarState(
        val selectedCar: String? = null,
        val selectedRegSign: String? = null
    ) {
        fun isValid() = selectedCar != null && selectedRegSign != null
    }

    data class OutState(
        val odometer: String? = null,
        val selectedHours: Int? = null,
        val selectedMinutes: Int? = null
    ) {
        fun isValid() = odometer?.toIntOrNull() != null &&
                selectedHours != null &&
                selectedMinutes != null
    }

    data class InState(
        val odometer: String? = null,
        val selectedHours: Int? = null,
        val selectedMinutes: Int? = null
    ) {
        fun isValid() = odometer?.toIntOrNull() != null &&
                selectedHours != null &&
                selectedMinutes != null
    }

    data class Content(
        val roleLists: Map<Role, List<String>> = emptyMap(),

        val driverSelection: DriverState = DriverState(),
        val staffSelection: StaffState = StaffState(),
        val carSelection: CarState = CarState(),
        val outSelection: OutState = OutState(),
        val inSelection: InState = InState(),

        val dialog: Dialog? = null
    ) : WizardUiState {
        fun optionsForRole(role: Role) = roleLists[role].orEmpty()

        fun isStepValid(step: WizardStep) = when (step) {
            WizardStep.DRIVER_SELECTION -> driverSelection.isValid()
            WizardStep.STAFF_SELECTION -> staffSelection.isValid()
            WizardStep.CAR_SELECTION -> carSelection.isValid()
            WizardStep.OUT_SELECTION -> outSelection.isValid()
            WizardStep.IN_SELECTION -> inSelection.isValid()
        }
    }
}