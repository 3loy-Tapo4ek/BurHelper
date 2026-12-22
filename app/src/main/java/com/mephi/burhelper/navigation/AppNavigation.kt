package com.mephi.burhelper.navigation

import android.util.Log
import com.mephi.burhelper.ui.screens.StaffSelectionScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.mephi.burhelper.model.Waybill
import com.mephi.burhelper.ui.screens.CarSelectionScreen
import com.mephi.burhelper.ui.screens.DriverSelectionScreen
import com.mephi.burhelper.ui.screens.HomeScreen
import com.mephi.burhelper.ui.screens.HomeViewModel
import com.mephi.burhelper.ui.screens.InSelectionScreen
import com.mephi.burhelper.ui.screens.OutSelectionScreen
import com.mephi.burhelper.ui.screens.TemplateSelectionScreen
import com.mephi.burhelper.ui.screens.WizardViewModel
import kotlinx.serialization.Serializable

@Serializable
private data object Home : NavKey

@Serializable
private data object TemplateSelection : NavKey

@Serializable
private data object DriverSelection : NavKey

@Serializable
private data object StaffSelection : NavKey

@Serializable
private data object CarSelection : NavKey

@Serializable
private data object OutSelection : NavKey

@Serializable
private data object  InSelection : NavKey

@Composable
fun AppNavigation(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    homeViewModel: HomeViewModel,
    wizardViewModel: WizardViewModel,
    onShareDocument: (String) -> Unit
) {
    val backStack = rememberNavBackStack(Home)

    val home_uiState by homeViewModel.uiState.collectAsStateWithLifecycle()
    val wizard_uiState by wizardViewModel.uiState.collectAsStateWithLifecycle()

    val navigateBack: () -> Unit = {
        if (backStack.size > 1) {
            backStack.removeLastOrNull()
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = navigateBack,
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    uiState = home_uiState,
                    onSearchQueryChange = homeViewModel::onSearchQueryChange,
                    onToggleTheme = onToggleTheme,
                    onCreateDocument = {
                        backStack.add(TemplateSelection)
                    },
                    onShareDocument = { title ->
                        val link = homeViewModel.createShareLink(title)
                        onShareDocument(link)
                    },
                    onDeleteDocument = homeViewModel::onDeleteDocument,
                    onImportDocument = {},
                    onDocumentClick = {},
                    onRetry = homeViewModel::loadDocuments,
                    isDarkTheme = isDarkTheme,
                )
            }
            entry<TemplateSelection> {
                TemplateSelectionScreen(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onBack = navigateBack,
                    onTemplateSelected = {
                        backStack.add(DriverSelection)
                        wizardViewModel.startWizard()
                    }
                )
            }

            entry<DriverSelection> {
                DriverSelectionScreen(
                    uiState = wizard_uiState,
                    onNextStep = { backStack.add(StaffSelection) },
                    onRoleSelect = wizardViewModel::onRoleSelect,
                    onAddClick = wizardViewModel::onAddClick,
                    onDismissAddDialog = wizardViewModel::onDismissAddDialog,
                    onNameChange = wizardViewModel::onNameChange,
                    onConfirmAdd = wizardViewModel::onConfirmAdd,
                    onToggleTheme = onToggleTheme,
                    onBack = { navigateBack() },
                    isDarkTheme = isDarkTheme
                )
            }

            entry<StaffSelection> {
                StaffSelectionScreen(
                    uiState = wizard_uiState,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onBack = { navigateBack() },
                    onNextStep = { backStack.add(CarSelection)},
                    onRoleSelect = wizardViewModel::onRoleSelect,
                    onAddClick = wizardViewModel::onAddClick,
                    onNameChange = wizardViewModel::onNameChange,
                    onConfirmAdd = wizardViewModel::onConfirmAdd,
                    onDismissAddDialog = wizardViewModel::onDismissAddDialog,
                )
            }

            entry<CarSelection> {
                CarSelectionScreen(
                    uiState = wizard_uiState,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onBack = { navigateBack() },
                    onNextStep = {
                        wizardViewModel.prepareOutStep()
                        backStack.add(OutSelection)
                    },
                    onRoleSelect = wizardViewModel::onRoleSelect,
                    onAddClick = wizardViewModel::onAddClick,
                    onNameChange = wizardViewModel::onNameChange,
                    onConfirmAdd = wizardViewModel::onConfirmAdd,
                    onDismissAddDialog = wizardViewModel::onDismissAddDialog,
                )
            }

            entry<OutSelection> {
                OutSelectionScreen(
                    uiState = wizard_uiState,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onBack = { navigateBack() },
                    onNextStep = {
                        wizardViewModel.prepareInStep()
                        backStack.add(InSelection)
                    },
                    onOdometerChange = wizardViewModel::onOdometerChange,
                    onTimeChange = wizardViewModel::onTimeChange
                )
            }

            entry<InSelection> {
                InSelectionScreen(
                    uiState = wizard_uiState,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = onToggleTheme,
                    onBack = { navigateBack() },
                    onNextStep = {
                        val waybill = wizardViewModel.createWaybill()
                        Log.d("WaybillTest", waybill.toString())
                        homeViewModel.addDocument(waybill)
                        while (backStack.size > 1) {backStack.removeLastOrNull()}
                    },
                    onOdometerChange = wizardViewModel::onOdometerChange,
                    onTimeChange = wizardViewModel::onTimeChange
                )
            }
        }
    )
}