package com.example.testmediatracker.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.testmediatracker.screens.inventory.InventoryScreen
import com.example.testmediatracker.screens.media.AddMediaScreen
import com.example.testmediatracker.setup.SetUpScreen
import com.example.testmediatracker.statistics.StatisticsScreen

@Composable
fun MainNavigationGraph(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Overview.route, // The default screen
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(BottomNavItem.Inventory.route) {
            InventoryScreen()
        }
        composable(BottomNavItem.AddMedia.route) {
            AddMediaScreen()
        }
        composable(BottomNavItem.Overview.route) {
            StatisticsScreen()
        }
        composable(BottomNavItem.SetUp.route) {
            SetUpScreen()
        }
    }
}

