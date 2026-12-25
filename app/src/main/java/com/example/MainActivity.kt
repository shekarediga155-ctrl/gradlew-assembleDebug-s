package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.navigation.ShekharBhaiApp
import com.example.ui.theme.ShekharBhaiTheme
import com.example.viewmodel.ShekharViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Configure Firebase App Check with launch intent before any UI or ViewModel creation.
        configureAppCheck(this, intent)

        // Step 2: Enable edge-to-edge display (never uses FLAG_SECURE; never blocks screenshots or lock screen).
        enableEdgeToEdge()

        // Step 3: Render SHEKHAR BHAI UI with language-aware fonts and theme.
        setContent {
            val vm: ShekharViewModel = viewModel()
            val prefs by vm.preferences.collectAsStateWithLifecycle()

            ShekharBhaiTheme(language = prefs.language) {
                ShekharBhaiApp(viewModel = vm)
            }
        }
    }
}
