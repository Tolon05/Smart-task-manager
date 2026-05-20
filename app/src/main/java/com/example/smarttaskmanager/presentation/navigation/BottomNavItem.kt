package com.example.smarttaskmanager.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

val bottomNavItems = listOf(
    BottomNavItem(
        title = "Home",
        icon = Icons.Default.Home,
        route = Screen.Home.route
    ),

    BottomNavItem(
        title = "Categories",
        icon = Icons.Default.Apps,
        route = Screen.Categories.route
    ),

//    BottomNavItem(
//        title = "Favorites",
//        icon = Icons.Default.Favorite,
//        route = Screen.Favorites.route
//    ),

    BottomNavItem(
        title = "Settings",
        icon = Icons.Default.Settings,
        route = Screen.Settings.route
    )
)