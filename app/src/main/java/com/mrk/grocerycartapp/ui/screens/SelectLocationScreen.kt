package com.mrk.grocerycartapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.ui.components.CustomDropdown
import com.mrk.grocerycartapp.ui.theme.splashColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationScreen(modifier: Modifier = Modifier) {

        val mCities = listOf("Delhi", "Mumbai", "Chennai", "Kolkata", "Hyderabad", "Bengaluru", "Pune")

    Box(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.White)){

        Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top){

            TopAppBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.Transparent),
                title = { Text(text = " ") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.Transparent,
                ),
                navigationIcon = {
                    IconButton(onClick = {

                    }) {
                        Icon(imageVector = Icons.Filled.KeyboardArrowLeft, contentDescription = "")
                    }
                }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Image(
                painter = painterResource(id = R.drawable.location),
                contentDescription = "Location Top",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .width(250.dp)
                    .fillMaxHeight(0.3f)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Select Your Location",
                style = TextStyle(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 29.sp
                )
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Swithch on your location to stay in tune with\n" +"\n"+
                        "              what’s happening in your area\n",
                color = Color.LightGray,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 15.sp,
                )
            )


            Spacer(modifier = Modifier.height(20.dp))
            CustomDropdown(mCities = mCities, label = "Your Zone")

            Spacer(modifier = Modifier.height(5.dp))

            CustomDropdown(mCities = mCities, label = "Types of your area")

            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = {  },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp).padding(start = 8.dp, end = 8.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = splashColor
                )
            ) {
                Text(
                    text = "Submit",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}


@Preview
@Composable
fun SelectLocationPreview(modifier: Modifier = Modifier) {
    LocationScreen()
}