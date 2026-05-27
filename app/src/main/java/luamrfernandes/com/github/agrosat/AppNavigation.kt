package luamrfernandes.com.github.agrosat

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import luamrfernandes.com.github.agrosat.screens.AlertsScreen
import luamrfernandes.com.github.agrosat.screens.DashboardScreen
import luamrfernandes.com.github.agrosat.screens.HomeScreen
import luamrfernandes.com.github.agrosat.screens.PropertiesScreen
import luamrfernandes.com.github.agrosat.screens.PropertyDetailScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("dashboard") {
            DashboardScreen(navController = navController)
        }
        composable("properties") {
            PropertiesScreen(navController = navController)
        }
        composable(
            route = "property_detail/{propertyId}",
            arguments = listOf(
                navArgument("propertyId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val propertyId = backStackEntry.arguments?.getString("propertyId") ?: ""
            PropertyDetailScreen(
                navController = navController,
                propertyId = propertyId
            )
        }
        composable("alerts") {
            AlertsScreen(navController = navController)
        }
    }
}
