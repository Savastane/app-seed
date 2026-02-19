package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Appointment(
    val id: String = "",
    val unitId: String = "",
    val patientId: String = "",
    val specialistId: String = "",
    val serviceId: String = "",
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val status: String = "scheduled",
    val notes: String = "",
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
)

object AppointmentStatus {
    const val SCHEDULED = "scheduled"
    const val CONFIRMED = "confirmed"
    const val COMPLETED = "completed"
    const val CANCELLED = "cancelled"
}
