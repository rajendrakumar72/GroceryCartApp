package com.mrk.grocerycartapp.routes

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mrk.grocerycartapp.ui.screens.SignInNumberScreen
import com.mrk.grocerycartapp.ui.screens.OnboardingScreen
import com.mrk.grocerycartapp.ui.screens.OtpScreen
import com.mrk.grocerycartapp.ui.screens.PhoneNumberSignIn
import com.mrk.grocerycartapp.ui.screens.SplashScreen
import com.mrk.grocerycartapp.ui.screens.dashboard.MainScreen


@Composable
fun AppNav(modifier: Modifier = Modifier,isFirstLaunch: Boolean,onOnboardingComplete: () -> Unit) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.SPLASH_SCREEN){
        composable(Routes.SPLASH_SCREEN){
//            SplashScreen(){
//                val destination = if (isFirstLaunch) Routes.ONBOARDING_SCREEN else Routes.LOGIN_SCREEN
//
//                navController.navigate(destination) {
//                    // Pop Splash off the backstack so user can't go back to it
//                    popUpTo(Routes.SPLASH_SCREEN) { inclusive = true }
//                }
//            }
                MainScreen()
        }

        composable(Routes.ONBOARDING_SCREEN){
            OnboardingScreen(onGetStartedClick = {
                // Update "isFirstLaunch" in your DB/Prefs here
                onOnboardingComplete()
                navController.navigate(Routes.LOGIN_SCREEN) {
                    popUpTo(Routes.ONBOARDING_SCREEN) { inclusive = true }
                }
            })
        }

        composable(Routes.LOGIN_SCREEN) {
            SignInNumberScreen()
        }

        composable(Routes.PHONE_NUMBER_SIGNIN) {
            PhoneNumberSignIn()
        }

        composable(Routes.OTP_SCREEN) {
            OtpScreen()
        }
    }

}