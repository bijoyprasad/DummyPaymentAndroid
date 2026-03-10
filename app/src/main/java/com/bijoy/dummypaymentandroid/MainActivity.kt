package com.bijoy.dummypaymentandroid

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import com.bijoy.dummypaymentandroid.ui.theme.DummyPaymentAndroidTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DummyPaymentAndroidTheme {
                MainScreen()
            }
        }
    }
}

