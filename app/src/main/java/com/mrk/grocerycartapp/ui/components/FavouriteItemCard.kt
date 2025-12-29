package com.mrk.grocerycartapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.model.FavouriteModel
import com.mrk.grocerycartapp.ui.theme.fontBlack

@Composable
fun FavoriteItemCard(favouriteModel: FavouriteModel,modifier: Modifier = Modifier) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {

        Box {
            Row(
                modifier = Modifier
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // 🔹 Product Image
                Image(
                    painter = painterResource(id = favouriteModel.image),
                    contentDescription = favouriteModel.productName,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.width(12.dp))

                // 🔹 Product Info
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = favouriteModel.productName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = favouriteModel.productInfo,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                }

                Text(
                    text = "\u20B9 ${favouriteModel.price}",
                    fontSize = 16.sp,
                    color = fontBlack
                )

                Spacer(modifier = Modifier.width(4.dp))

                Icon(
                    imageVector = Icons.Filled.KeyboardArrowRight,
                    contentDescription = ""
                )

            }
        }
    }
}

@Preview
@Composable
private fun FavouriteItemCard() {
    FavoriteItemCard(favouriteModel= FavouriteModel(R.drawable.coke,"Coke","5 Pics","55"))
}

