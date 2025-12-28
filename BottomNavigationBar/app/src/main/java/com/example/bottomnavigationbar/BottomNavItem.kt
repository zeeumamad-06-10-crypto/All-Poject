package com.example.bottomnavigationbar

import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val label: String,       // Text shown below the icon
    val icon: ImageVector,   // The icon itself (e.g. Icons.Filled.Home)
    val route: String        // Used for navigation (e.g. "home", "settings")
)
