package com.mrk.grocerycartapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.ui.components.CartProductCard
import com.mrk.grocerycartapp.ui.components.FavoriteItemCard
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.fontGrey
import com.mrk.grocerycartapp.ui.theme.splashColor
import com.mrk.grocerycartapp.utils.cartItemList
import com.mrk.grocerycartapp.utils.favouriteList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavouriteScreen(modifier: Modifier = Modifier) {

    Box(modifier = Modifier.fillMaxWidth()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {

            // 🔹 Fixed Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    TopAppBar(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        title = { Text("") },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Favourite",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = fontBlack
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // 🔹 Cart Items (Scrollable)
            items(favouriteList) { favourite ->

                HorizontalDivider(thickness = 0.5.dp, color = fontGrey, modifier = Modifier.padding(start = 5.dp, end = 5.dp))
                Spacer(modifier= Modifier.height(15.dp))
                FavoriteItemCard(
                    favouriteModel = favourite
                )
                Spacer(modifier= Modifier.height(15.dp))

                HorizontalDivider(thickness = 0.5.dp, color = fontGrey, modifier = Modifier.padding(start = 5.dp, end = 5.dp))


            }

        }

    }
}

@Preview
@Composable
private fun FavoritePreview() {
    FavouriteScreen()
}