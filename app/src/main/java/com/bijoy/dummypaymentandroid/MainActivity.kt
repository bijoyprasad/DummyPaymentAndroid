package com.bijoy.dummypaymentandroid

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import com.bijoy.dummypaymentandroid.ui.theme.DummyPaymentAndroidTheme
import com.bijoy.paymentauth.PaymentSDK

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DummyPaymentAndroidTheme {
                Greeting()
            }
        }
    }
}

@Composable
fun Greeting() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Button(
                onClick = {
                    PaymentSDK.launch(
                        onSuccess = { paymentId -> },
                        onError = { code, message -> }
                    )
                }
            ) {
                Text("Launch Payment SDK")
            }
        }
    }
}
