package com.mrk.grocerycartapp.ui.components

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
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
import com.mrk.grocerycartapp.model.ProductModel
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.fontGrey
import com.mrk.grocerycartapp.ui.theme.splashColor


@Composable
fun GroceryItemCard(modifier: Modifier = Modifier,productModel: ProductModel) {

    Card(modifier = Modifier.height(248.dp).width(174.dp).padding(3.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp) ) {

        Column(modifier= Modifier.fillMaxWidth().padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top) {

            Image(
                painter = painterResource(id = productModel.image),
                contentDescription = "product Top ${productModel.image}",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .width(100.dp)
                    .height(80.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


        }

        Text(
            modifier = Modifier.padding(start = 10.dp),
            text = productModel.productName,
            style = TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = fontBlack
            ),
        )
        Spacer(modifier = Modifier.height(5.dp))


        Text(
            modifier = Modifier.padding(start = 10.dp),
            text = productModel.productQty,
            style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = fontGrey,
                lineHeight = 18.sp
            ),
        )

        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start) {
            Row(modifier = Modifier.fillMaxWidth().padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Text(
                    modifier = Modifier.padding(start = 10.dp),
                    text = productModel.productPrice,
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = fontBlack
                    ),
                )

                FloatingActionButton(onClick = {}, modifier =
                    Modifier.size(40.dp), containerColor = splashColor) {
                    Icon(Icons.Filled.Add, tint = Color.White,
                        contentDescription = "next")

                }
            }
        }

    }

}

@Preview(showBackground = true)
@Composable
private fun GroceryCardPreview() {

    GroceryItemCard(productModel = ProductModel(R.drawable.bannan,
        "Organic Bananas","\u20B945","7pcs, Priceg"))
}