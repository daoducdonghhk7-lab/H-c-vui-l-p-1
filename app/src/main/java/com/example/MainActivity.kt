package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.UserManager
import com.example.ui.screens.EnglishZoneScreen
import com.example.ui.screens.MainDashboard
import com.example.ui.screens.MathZoneScreen
import com.example.ui.screens.VietnameseZoneScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.utils.SpeechHelper

class MainActivity : ComponentActivity() {
    private lateinit var speechHelper: SpeechHelper
    private lateinit var userManager: UserManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize helpers
        speechHelper = SpeechHelper(this)
        userManager = UserManager(this)
        
        enableEdgeToEdge()
        
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf("DASHBOARD") }
                
                when (currentScreen) {
                    "DASHBOARD" -> {
                        MainDashboard(
                            userManager = userManager,
                            speechHelper = speechHelper,
                            onNavigateToSubject = { subject ->
                                currentScreen = subject
                            }
                        )
                    }
                    "MATH" -> {
                        MathZoneScreen(
                            userManager = userManager,
                            speechHelper = speechHelper,
                            onBack = { currentScreen = "DASHBOARD" }
                        )
                    }
                    "VIETNAMESE" -> {
                        VietnameseZoneScreen(
                            userManager = userManager,
                            speechHelper = speechHelper,
                            onBack = { currentScreen = "DASHBOARD" }
                        )
                    }
                    "ENGLISH" -> {
                        EnglishZoneScreen(
                            userManager = userManager,
                            speechHelper = speechHelper,
                            onBack = { currentScreen = "DASHBOARD" }
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        speechHelper.shutdown()
        super.onDestroy()
    }
}

@androidx.compose.runtime.Composable
fun Greeting(name: String, modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier) {
    androidx.compose.material3.Text(text = "Hello $name!", modifier = modifier)
}
