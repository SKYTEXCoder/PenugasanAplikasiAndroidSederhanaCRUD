package com.skytexcoder.penugasanaplikasiandroidsederhanacrud

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun PenugasanAplikasiAndroidSederhanaCRUDApplicationNavigation() {
    val navigationController = rememberNavController()
    val inventoryItemsViewModel: InventoryItemsViewModel = viewModel()
    NavHost(
        navController = navigationController,
        startDestination = "login_screen_layout_view_composable_route"
    ) {
        val dashboardRoute = "item_inventory_status_list_dashboard_screen_composable_route"
        composable("login_screen_layout_view_composable_route") {
            LoginScreen(navigationController = navigationController)
        }
        composable(
            route = "$dashboardRoute/{username}",
            arguments = listOf(navArgument("username") { type = NavType.StringType })
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: "User"
            ItemInventoryStatusListDashboardScreen(
                navigationController = navigationController,
                viewModel = inventoryItemsViewModel,
                loggedInUsername = username
            )
        }
        composable("add_or_edit_new_item_details_form_screen_composable_route") {
            AddOREditNewItemDetailsFormScreen(
                navigationController = navigationController,
                viewModel = inventoryItemsViewModel)
        }
    }
}