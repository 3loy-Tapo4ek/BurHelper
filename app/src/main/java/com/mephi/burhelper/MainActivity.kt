package com.mephi.burhelper

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mephi.burhelper.navigation.AppNavigation
import com.mephi.burhelper.ui.screens.HomeViewModel
import com.mephi.burhelper.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Deeplink on start
        handleLink(intent)?.let(viewModel::onDocumentLinkReceived)

        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            AppTheme(darkTheme = uiState.isDarkTheme) {
                //Starting navigation
                AppNavigation(
                    viewModel = viewModel,
                    onShareDocument = ::shareText
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent) // Обновляем Intent в Activity
        handleLink(intent)?.let(viewModel::onDocumentLinkReceived)
    }

    //Логика платформы (диплинки)

    private fun shareText(text: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(
            Intent.createChooser(sendIntent, getString(R.string.share_document))
        )
    }

    private fun handleLink(intent: Intent?): String? =
        intent?.data
            ?.takeIf { it.scheme == "burhelper" && it.host == "document" }
            ?.pathSegments
            ?.firstOrNull()
            ?.takeIf(String::isNotBlank)
}