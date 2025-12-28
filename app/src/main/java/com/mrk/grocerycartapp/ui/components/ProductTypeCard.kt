package com.mrk.grocerycartapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.mrk.grocerycartapp.model.ProductTypeModel
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.productTyGreen
import com.mrk.grocerycartapp.ui.theme.productTyYellow
import com.mrk.grocerycartapp.ui.theme.productTypeGrey
import com.mrk.grocerycartapp.ui.theme.splashColor


@Composable
fun ProductTypeCard(modifier: Modifier = Modifier,productTypeModel: ProductTypeModel) {

    Card(modifier = Modifier.width(248.dp).height(105.dp).padding(3.dp),
        colors = CardDefaults.cardColors(containerColor = productTypeModel.cardColor),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp) ) {

        Row(
            modifier = Modifier.padding(start = 20.dp).fillMaxSize(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Image(
                painter = painterResource(id = productTypeModel.image),
                contentDescription = "product Top ${productTypeModel.image}",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .width(72.dp)
                    .height(72.dp)
            )
            Text(
                modifier = Modifier.padding(start = 10.dp),
                text = productTypeModel.productType,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = productTypeGrey
                ),
            )
        }


    }
}


@Preview
@Composable
private fun ProductCardPreview() {
    ProductTypeCard(productTypeModel = ProductTypeModel(R.drawable.apple,"Pulses", productTyYellow))
}