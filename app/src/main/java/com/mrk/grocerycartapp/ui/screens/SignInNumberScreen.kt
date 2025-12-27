package com.mrk.grocerycartapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.mrk.grocerycartapp.model.Country
import com.mrk.grocerycartapp.ui.components.MobileNumberInput
import com.mrk.grocerycartapp.ui.components.SocialButton
import com.mrk.grocerycartapp.ui.theme.fbBtnBlue
import com.mrk.grocerycartapp.ui.theme.googleBtnBlue
import com.mrk.grocerycartapp.utils.countryList

@Composable
fun SignInNumberScreen() {
    var phoneNumber by remember { mutableStateOf("") }
    var selectedCountry by remember {
        mutableStateOf(Country("91", "IN", "India"))
    }

    // Using a single Column instead of multiple overlapping Columns
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // 1. Top Image Section
        Image(
            painter = painterResource(id = R.drawable.login_top_img),
            contentDescription = "Login Top",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.42f) // Takes 40% of screen height
        )

        // 2. Main Content Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Get your groceries\nwith nectar",
                style = TextStyle(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 32.sp
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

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

        // 3. Dynamic Spacer: This pushes everything below it to the bottom
        Spacer(modifier = Modifier.weight(0.3f))

        // 4. Social Media Section (Now properly at the bottom)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Or connect with social media",
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Gray
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Google Button
            SocialButton(
                text = "Continue with Google",
                icon = R.drawable.google_logo,
                backgroundColor = googleBtnBlue
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Facebook Button
            SocialButton(
                text = "Continue with Facebook",
                icon = R.drawable.fb_logo,
                backgroundColor = fbBtnBlue
            )
        }
    }
}



@Preview
@Composable
private fun SignInNumberPreview() {

    SignInNumberScreen()
}