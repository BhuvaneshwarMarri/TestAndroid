package com.example.testmediatracker

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.testmediatracker.navigation.BottomNavBar
import com.example.testmediatracker.navigation.MainNavigationGraph


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediaTrackerApp() {
    val navController = rememberNavController()
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Media Tracker") })
        },
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { innerPadding ->
        MainNavigationGraph(navController = navController, innerPadding = innerPadding)

    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Media Tracker App"
)
@Composable
fun PreviewMediaTrackerApp() {
    MediaTrackerApp()
}
