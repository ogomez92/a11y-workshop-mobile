package com.example.a11yworkshop

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a11yworkshop.ui.DemoScreen
import com.example.a11yworkshop.ui.HomeScreen

@Composable
fun A11yWorkshopApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onDemoClick = { id -> navController.navigate("demo/$id") })
        }
        composable("demo/{demoId}") { backStackEntry ->
            DemoScreen(
                demoId = backStackEntry.arguments?.getString("demoId"),
                onBack = { navController.popBackStack() },
            )
        }
    }
}
