package com.mrk.grocerycartapp.routes

sealed class ScreenRoutes(val rout: String) {
    object Shop: ScreenRoutes("shop_screen")
    object Account: ScreenRoutes("account_screen")
    object Cart: ScreenRoutes("cart_screen")
    object Favourite: ScreenRoutes("favourite_screen")
    object Explore: ScreenRoutes("explore_screen")
}