package com.example.testmediatracker.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val label: String
) {
    object Inventory : BottomNavItem(
        route = "inventory",
        icon = Icons.Default.List,
        label = "Inventory"
    )

    object AddMedia : BottomNavItem(
        route = "addMedia",
        icon = Icons.Default.Add,
        label = "Add Media"
    )

    object Overview : BottomNavItem(
        route = "overview",
        icon = Icons.Default.Home,
        label = "Overview"
    )

    object SetUp : BottomNavItem(
        route = "setUp",
        icon = Icons.Default.Settings,
        label = "Set Up"
    )
}