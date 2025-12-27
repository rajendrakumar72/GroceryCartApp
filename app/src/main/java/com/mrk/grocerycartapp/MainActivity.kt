package com.mrk.grocerycartapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.mrk.grocerycartapp.routes.AppNav
import com.mrk.grocerycartapp.ui.screens.SplashScreen
import com.mrk.grocerycartapp.ui.theme.GroceryCartAppTheme
import androidx.core.content.edit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val sharedPref = getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        val isFirstLaunch = sharedPref.getBoolean("is_first_launch", true)
        setContent {
            GroceryCartAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController= rememberNavController()

                    AppNav(isFirstLaunch = isFirstLaunch) {

                            // 3. Mark onboarding as complete once the user clicks "Get Started"
                            sharedPref.edit { putBoolean("is_first_launch", false) }
                    }
                }
            }
        }
    }
}

