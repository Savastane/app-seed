package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Payment(
    val id: String = "",
    val appointmentId: String = "",
    val method: String = "",
    val amount: Double = 0.0,
    val date: String = "",
    val status: String = "pending",
    val reference: String = "",
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
)

object PaymentMethod {
    const val HEALTH_INSURANCE = "HealthInsurance"
    const val REDECITY = "RedeCity"
    const val CASH = "Cash"
    const val CARD = "Card"
    const val PIX = "PIX"
}

object PaymentStatus {
    const val PENDING = "pending"
    const val COMPLETED = "completed"
    const val REFUNDED = "refunded"
}
