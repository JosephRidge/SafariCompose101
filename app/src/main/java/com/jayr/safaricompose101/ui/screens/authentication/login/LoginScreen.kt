package com.jayr.safaricompose101.ui.screens.authentication.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.jayr.safaricompose101.R


@Composable
fun LoginScreen() {

    Column{
//    lottie animation
        LottieAnimationWidget()
//    input for email
        UserInputWidget()
//    input for password
//    button
    }

}

@Composable
fun LottieAnimationWidget() {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.login)
    )
    val progress by animateLottieCompositionAsState(
        composition,
        iterations = LottieConstants.IterateForever
    )
    LottieAnimation(
        composition = composition,
        progress = { progress },
        modifier = Modifier.size(350.dp)
    )
}


@Composable
fun UserInputWidget(){
//    var text = ""
    var textInput by remember { mutableStateOf(TextFieldValue(""))}
    OutlinedTextField(
        value = textInput,
        onValueChange = {
            textInput = it
        }
    )
}


//Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//    Greeting(
//        name = "Android",
//        modifier = Modifier.padding(innerPadding)
//    )
//}