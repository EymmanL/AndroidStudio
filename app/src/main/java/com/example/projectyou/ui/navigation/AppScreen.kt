package com.example.projectyou.ui.navigation

sealed interface AppScreen {
    data object HackerTerminal : AppScreen
    data object MagicalDashboard : AppScreen
}
