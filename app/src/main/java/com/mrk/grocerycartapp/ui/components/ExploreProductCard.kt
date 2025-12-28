package com.mrk.grocerycartapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.model.ExploreModel
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.productTyPink


@Composable
fun ExploreProductCard(
    exploreModel: ExploreModel,
    onClick: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier
            .width(175.dp).height(189.dp)
            .padding(7.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, exploreModel.color.copy(alpha = 1f)),
        colors = CardDefaults.outlinedCardColors(containerColor = exploreModel.color.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 1. Product Image
            Image(
                painter = painterResource(id = exploreModel.image),
                contentDescription = exploreModel.productName,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = exploreModel.productName,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = fontBlack,
                maxLines = 2,

            )
            
        }
    }
}

@Preview
@Composable
private fun ExploreCardPreview() {

    ExploreProductCard(exploreModel = ExploreModel(R.drawable.fruitsandveg,
        "Vegetables & Fruits", productTyPink
    )) { }
    
}