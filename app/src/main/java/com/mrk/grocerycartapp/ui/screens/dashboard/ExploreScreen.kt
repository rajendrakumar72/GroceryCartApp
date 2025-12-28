package com.mrk.grocerycartapp.ui.screens.dashboard

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.ui.components.ExploreProductCard
import com.mrk.grocerycartapp.ui.components.SearchBarField
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.utils.exploreProductList

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun ExploreScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        // 🔹 Header section
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                TopAppBar(
                    modifier = Modifier.fillMaxWidth(),
                    title = { Text("") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent
                    )
                )

                Text(
                    text = "Find Products",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = fontBlack
                )

                Spacer(modifier = Modifier.height(10.dp))

                SearchBarField(
                    textFieldState = rememberTextFieldState(),
                    {},
                    emptyList(),
                    hintText = "Search Store"
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        // 🔹 Grid items
        items(exploreProductList) { product ->
            ExploreProductCard(product) {
                Toast.makeText(context, product.productName, Toast.LENGTH_SHORT).show()
            }
        }
    }
}


@Preview
@Composable
private fun ExplorePreview() {
    ExploreScreen()
}