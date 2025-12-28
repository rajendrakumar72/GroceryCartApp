package com.mrk.grocerycartapp.ui.screens.dashboard

import android.graphics.drawable.Drawable
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.routes.ScreenRoutes
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.splashColor

@Composable
fun BottomNavigationBar(
    navController: NavController
) {
    val selectedNavigationIndex = rememberSaveable {
        mutableIntStateOf(0)
    }

    val navigationItems = listOf(
        NavigationItem(
            title = "Shop",
            icon = R.drawable.shop,
            route = ScreenRoutes.Shop.rout
        ),
        NavigationItem(
            title = "Explore",
            icon = R.drawable.explore,
            route = ScreenRoutes.Explore.rout
        ),
        NavigationItem(
            title = "Cart",
            icon = R.drawable.cart,
            route = ScreenRoutes.Cart.rout
        ),
        NavigationItem(
            title = "Favourite",
            icon = R.drawable.favrouite,
            route = ScreenRoutes.Favourite.rout
        ) ,
        NavigationItem(
            title = "Account",
            icon = R.drawable.account,
            route = ScreenRoutes.Account.rout
        )


    )

    NavigationBar(
        containerColor = Color.White
    ) {
        navigationItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedNavigationIndex.intValue == index,
                onClick = {
                    selectedNavigationIndex.intValue = index
                    navController.navigate(item.route)
                },
                icon = {
                    Icon(painter = painterResource(item.icon),
                        contentDescription = item.title, modifier = Modifier.size(24.dp))
                },
                label = {
                    Text(
                        item.title,
                        color = if (index == selectedNavigationIndex.intValue)
                            splashColor
                        else fontBlack
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = splashColor, // The Nectar Green
                    selectedTextColor = splashColor,
                    unselectedIconColor =fontBlack,
                    unselectedTextColor = fontBlack,
                    indicatorColor = Color.White
                )

            )
        }
    }
}

@Preview
@Composable
private fun BottomPreview() {
    BottomNavigationBar(rememberNavController())
    
}
data class NavigationItem(
    val title: String,
    val icon: Int,
    val route: String
)