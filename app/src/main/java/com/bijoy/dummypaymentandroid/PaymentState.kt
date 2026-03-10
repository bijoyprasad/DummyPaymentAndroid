package com.bijoy.dummypaymentandroid

sealed class PaymentState {
    object Idle : PaymentState()
    data class Success(val paymentId: String) : PaymentState()
    data class Failure(val code: Int, val message: String) : PaymentState()
}