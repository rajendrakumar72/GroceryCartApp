package com.mrk.grocerycartapp.ui.screens

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrk.grocerycartapp.model.Country
import com.mrk.grocerycartapp.ui.components.MobileNumberInput
import com.mrk.grocerycartapp.ui.theme.splashColor
import com.mrk.grocerycartapp.utils.countryList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhoneNumberSignIn(modifier: Modifier = Modifier) {

    var phoneNumber by remember { mutableStateOf("") }
    var selectedCountry by remember {
        mutableStateOf(Country("91", "IN", "India"))
    }
    Box(modifier = Modifier.fillMaxSize().background(color = Color.White)) {


        Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top){

            TopAppBar(
                modifier = Modifier.fillMaxWidth().background(color = Color.Transparent),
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

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Enter your mobile number",
                style = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.Bold),

                modifier = Modifier.padding(start = 10.dp),)

            Spacer(modifier = Modifier.height(40.dp))

            Text(text = "Mobile number",
                style = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.LightGray),

                modifier = Modifier.padding(start = 12.dp),)
            MobileNumberInput(
                selectedCountry = selectedCountry,
                phoneNumber = phoneNumber,
                onNumberChange = {
                    if (it.all { char -> char.isDigit() } && it.length <= 11) {
                        phoneNumber = it
                    }
                },
                countries = countryList,
                onCountrySelected = { selectedCountry = it }
            )


        }

        }

        Column(modifier = Modifier.fillMaxSize().padding(bottom = 70.dp, end = 20.dp), verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End) {

//            Button(onClick = {
//
//            }, modifier = Modifier.size(67.dp),
//                shape = CircleShape, colors =
//                    ButtonDefaults.buttonColors(containerColor = splashColor)) {
//
//            }

            FloatingActionButton(onClick = { }, shape =CircleShape, containerColor = splashColor) {
                Icon(Icons.Filled.KeyboardArrowRight, tint = Color.White,
                    contentDescription = "next")
            }


        }


    }




@Preview
@Composable
private fun PhoneNumberSignInPreview() {

    PhoneNumberSignIn()

}