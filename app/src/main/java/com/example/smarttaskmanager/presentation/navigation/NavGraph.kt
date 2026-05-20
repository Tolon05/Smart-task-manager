package com.example.smarttaskmanager.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.smarttaskmanager.presentation.screens.CategoryScreen
import com.example.smarttaskmanager.presentation.screens.HomeScreen
import com.example.smarttaskmanager.presentation.screens.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {
            HomeScreen()
        }

        composable(Screen.Categories.route) {
            CategoryScreen()
        }

        composable(Screen.Settings.route) {
            SettingsScreen()
        }
    }
}