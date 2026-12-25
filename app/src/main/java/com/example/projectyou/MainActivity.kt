package com.example.projectyou

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.projectyou.ui.dashboard.MagicalDashboardScreen
import com.example.projectyou.ui.navigation.AppScreen
import com.example.projectyou.ui.terminal.HackerTerminalScreen
import com.example.projectyou.ui.theme.ChristmasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppContent()
        }
    }
}

@Composable
fun AppContent() {
    var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.HackerTerminal) }

    Crossfade(
        targetState = currentScreen,
        animationSpec = tween(500),
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            AppScreen.HackerTerminal -> {
                HackerTerminalScreen(
                    onAccessGranted = {
                        currentScreen = AppScreen.MagicalDashboard
                    }
                )
            }
            AppScreen.MagicalDashboard -> {
                ChristmasTheme {
                    MagicalDashboardScreen(
                        onRelockTerminal = {
                            currentScreen = AppScreen.HackerTerminal
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    AppContent()
}
