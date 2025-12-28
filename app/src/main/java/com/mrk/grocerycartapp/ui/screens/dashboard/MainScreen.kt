package com.mrk.grocerycartapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.createGraph
import com.mrk.grocerycartapp.routes.ScreenRoutes


@Composable
fun MainScreen() {

    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier
            .fillMaxSize().background(Color.White),
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->

        val graph =
            navController.createGraph(startDestination = ScreenRoutes.Shop.rout) {
                composable(route = ScreenRoutes.Cart.rout) {
                    CartScreen()
                }
                composable(route = ScreenRoutes.Account.rout) {
                    AccountScreen()
                }
                composable(route = ScreenRoutes.Shop.rout) {
                    ShopScreen()
                }
                composable(route = ScreenRoutes.Favourite.rout) {
                    FavouriteScreen()
                }

                composable(route = ScreenRoutes.Explore.rout) {
                    ExploreScreen()
                }
            }
        NavHost(
            navController = navController,
            graph = graph,
            modifier = Modifier.padding(innerPadding)
        )

    }
}

@Preview
@Composable
private fun MainScreenPreview() {
    MainScreen()
}