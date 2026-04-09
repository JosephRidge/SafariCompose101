package com.jayr.safaricompose101.ui.screens.authentication.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.jayr.safaricompose101.R


@Composable
fun LoginScreen(){
//    lottie animation
    LottieAnimationWidget()
//    input for email
//    input for password
//    button
}

@Composable
fun LottieAnimationWidget() {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.login))

    val progress by animateLottieCompositionAsState(
        composition,
        iterations = LottieConstants.IterateForever )
    LottieAnimation(
        composition = composition,
        progress = { progress },
    )
}










//Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//    Greeting(
//        name = "Android",
//        modifier = Modifier.padding(innerPadding)
//    )
//}