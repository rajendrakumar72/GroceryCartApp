package com.mrk.grocerycartapp.ui.screens

import android.window.SplashScreen
import android.window.SplashScreenView
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.mrk.grocerycartapp.R
import com.mrk.grocerycartapp.ui.theme.splashColor
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(modifier: Modifier= Modifier,onTimeout: () -> Unit){

    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }

    Column(modifier = Modifier.fillMaxSize().background(splashColor), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {

        Image(painter = painterResource(R.drawable.splash_logo), contentDescription = "Splash Logo")



        CircularProgressIndicator(color = Color.White)

    }
}


@Preview
@Composable
fun SplashScreenView(){
    SplashScreen(modifier = Modifier){}
}