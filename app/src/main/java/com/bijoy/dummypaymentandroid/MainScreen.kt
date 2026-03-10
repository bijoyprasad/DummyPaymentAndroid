package com.bijoy.dummypaymentandroid

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.bijoy.paymentauth.launchPaymentSDK

@Composable
fun MainScreen() {
    var paymentState by remember { mutableStateOf<PaymentState>(PaymentState.Idle) }

    when (val state = paymentState) {
        is PaymentState.Idle -> HomeScreen(
            onLaunch = {
                launchPaymentSDK(
                    onSuccess = { paymentId ->
                        paymentState = PaymentState.Success(paymentId)
                    },
                    onError = { code, message ->
                        paymentState = PaymentState.Failure(code, message)
                    }
                )
            }
        )
        is PaymentState.Success -> PaymentSuccessScreen(
            paymentId = state.paymentId,
            onDone = { paymentState = PaymentState.Idle }
        )
        is PaymentState.Failure -> PaymentFailureScreen(
            code = state.code,
            message = state.message,
            onRetry = { paymentState = PaymentState.Idle }
        )
    }
}

@Composable
fun HomeScreen(onLaunch: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = onLaunch) {
                Text("Launch Payment SDK")
            }
        }
    }
}