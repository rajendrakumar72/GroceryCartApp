package com.mrk.grocerycartapp.ui.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.ui.components.AccountMenuCard
import com.mrk.grocerycartapp.ui.components.CartProductCard
import com.mrk.grocerycartapp.ui.theme.fontBlack
import com.mrk.grocerycartapp.ui.theme.fontGrey
import com.mrk.grocerycartapp.ui.theme.searchFieldGrey
import com.mrk.grocerycartapp.ui.theme.splashColor
import com.mrk.grocerycartapp.utils.accountMenuList
import com.mrk.grocerycartapp.utils.cartItemList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen(modifier: Modifier = Modifier) {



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
                            .height(30.dp),
                        title = { Text("") },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Image(
                            imageVector = Icons.Filled.Person,
                            contentDescription = null,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(fontGrey)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "Rajendrakumar M",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "rajendra72@gmail.com",
                                fontSize = 16.sp,
                                color = Color.Gray
                            )

                        }
                    }


                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            items(accountMenuList) { menu ->

                HorizontalDivider(thickness = 0.5.dp, color = fontGrey,
                    modifier = Modifier.padding(start = 10.dp, end = 10.dp))
                AccountMenuCard(accountMenuModel = menu)

                HorizontalDivider(thickness = 0.5.dp, color = fontGrey,
                    modifier = Modifier.padding(start = 10.dp, end = 10.dp))


            }

        }
        IconButton(
            onClick = { /* Checkout */ },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp),

            colors = IconButtonDefaults.iconButtonColors(containerColor = searchFieldGrey),
        ) {
            Row(modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {

                Image(painter = painterResource(R.drawable.logout_icon),
                    contentDescription = "",modifier= Modifier.size(18.dp))

                Spacer( modifier = Modifier.width(50.dp) )

                Text(
                    text = "Log Out",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = splashColor,
                )

            }
        }
    }
}

@Preview
@Composable
private fun AccountPreview() {
    AccountScreen()
}