package com.example.smarttaskmanager.presentation.navigation

sealed class Screen(
    val route: String
) {

    object Home : Screen("home")

    object Categories : Screen("categories")

    object Settings : Screen("settings")
}