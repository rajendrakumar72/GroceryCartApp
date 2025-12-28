package com.mrk.grocerycartapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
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
import com.mrk.grocerycartapp.model.CartItemModel

@Composable
fun CartProductCard(
    cartItemModel: CartItemModel,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit,
) {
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
                    painter = painterResource(id = cartItemModel.image),
                    contentDescription = cartItemModel.productName,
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
                        text = cartItemModel.productName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )

                    Text(
                        text = cartItemModel.productInfo,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 🔹 Quantity Selector
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        QuantityButton(text = "-", onClick = onDecrease)

                        Text(
                            text = cartItemModel.qty.toString(),
                            modifier = Modifier.padding(horizontal = 12.dp),
                            fontWeight = FontWeight.Medium
                        )

                        QuantityButton(
                            text = "+",
                            onClick = onIncrease,
                            isPrimary = true
                        )
                    }
                }

                // 🔹 Price
                Text(
                    text = cartItemModel.productPrice,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            // 🔹 Close Icon
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Remove",
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .size(18.dp)
                    .clickable { onRemove() },
                tint = Color.Gray
            )
        }
    }
}


@Composable
fun QuantityButton(
    text: String,
    onClick: () -> Unit,
    isPrimary: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(
                if (isPrimary) Color(0xFF4CAF50) else Color(0xFFF2F2F2)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = if (isPrimary) Color.White else Color.Black
        )
    }
}

@Preview
@Composable
private fun CartCardPreview() {
    CartProductCard(
        cartItemModel = CartItemModel(image = R.drawable.coke, productName = "Coke",
            productPrice = "$4.99", qty = 5,"5 Pcs"),
        onIncrease = {},
        onDecrease = {},
        onRemove = {}
    )

}