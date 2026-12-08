package com.syncstay.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.syncstay.app.ui.screens.dashboard.DashboardScreen
import com.syncstay.app.ui.screens.properties.PropertiesScreen
import com.syncstay.app.ui.screens.propertydetail.PropertyDetailScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Properties : Screen("properties")
    object PropertyDetail : Screen("property_detail/{propertyId}") {
        fun createRoute(propertyId: Long) = "property_detail/$propertyId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToProperties = {
                    navController.navigate(Screen.Properties.route)
                },
                onPropertyClick = { id ->
                    navController.navigate(Screen.PropertyDetail.createRoute(id))
                }
            )
        }

        composable(Screen.Properties.route) {
            PropertiesScreen(
                onBack = { navController.popBackStack() },
                onPropertyClick = { id ->
                    navController.navigate(Screen.PropertyDetail.createRoute(id))
                }
            )
        }

        composable(Screen.PropertyDetail.route) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId")?.toLongOrNull() ?: 0L
            PropertyDetailScreen(
                propertyId = propertyId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
