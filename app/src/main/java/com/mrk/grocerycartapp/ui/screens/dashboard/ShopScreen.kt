package com.mrk.grocerycartapp.ui.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.ui.components.SearchBarField
import com.mrk.grocerycartapp.ui.components.DashboardOfferSlider
import com.mrk.grocerycartapp.ui.components.GroceryItemCard
import com.mrk.grocerycartapp.ui.components.ProductTypeCard
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.splashColor
import com.mrk.grocerycartapp.utils.bannerAddList
import com.mrk.grocerycartapp.utils.productList
import com.mrk.grocerycartapp.utils.productMeatList
import com.mrk.grocerycartapp.utils.productTypeList

@Composable
fun ShopScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize().background(Color.White)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ){

       Column(modifier= Modifier.fillMaxWidth(), verticalArrangement = Arrangement.Top,
           horizontalAlignment = Alignment.CenterHorizontally) {
           Image(
               painter = painterResource(id = R.drawable.carrot_color),
               contentDescription = "logo color Top",
               contentScale = ContentScale.Fit,
               modifier = Modifier
                   .height(55.dp)
                   .width(48.dp)

           )

           Spacer(modifier = Modifier.height(10.dp))

           Row(
               modifier = Modifier.padding(5.dp),
               verticalAlignment = Alignment.CenterVertically,
               horizontalArrangement = Arrangement.spacedBy(2.dp)
           ) {
               Icon(
                   imageVector = Icons.Filled.LocationOn,
                   contentDescription = "Add Icon",
                   tint = Color.LightGray,
                   modifier = Modifier.size(24.dp)
               )
               Text(
                   text = "Theni, TamilNadu ",
                   style = TextStyle(
                       fontSize = 18.sp,
                       fontWeight = FontWeight.SemiBold,
                       color = Color.LightGray
                   ),
               )
           }

           Spacer(modifier = Modifier.height(10.dp))

           SearchBarField(textFieldState = rememberTextFieldState(),{},
               emptyList())

           Spacer(modifier = Modifier.height(20.dp))

           DashboardOfferSlider(offers = bannerAddList)



       }
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.padding(5.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Text(
                text = "Exclusive Offer",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = fontBlack
                ),
            )
            Text(
                text = "See all",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = splashColor
                ),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(modifier = Modifier.fillMaxWidth().height(250.dp)) {

            items(productList){product->

                GroceryItemCard(productModel = product)

            }
        }


        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.padding(5.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Text(
                text = "Best Selling",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = fontBlack
                ),
            )
            Text(
                text = "See all",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = splashColor
                ),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(modifier = Modifier.fillMaxWidth().height(250.dp)) {

            items(productList){product->

                GroceryItemCard(productModel = product)

            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.padding(5.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Text(
                text = "Groceries",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = fontBlack
                ),
            )
            Text(
                text = "See all",
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = splashColor
                ),
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(modifier = Modifier.fillMaxWidth().height(150.dp)) {

            items(productTypeList){product->

                ProductTypeCard(productTypeModel = product)

            }
        }

        LazyRow(modifier = Modifier.fillMaxWidth().height(250.dp)) {

            items(productMeatList){product->

                GroceryItemCard(productModel = product)

            }
        }

    }
}

@Preview
@Composable
private fun ShopPreview() {
    ShopScreen()
}