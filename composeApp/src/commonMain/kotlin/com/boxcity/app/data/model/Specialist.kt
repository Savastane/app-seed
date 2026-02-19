package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Specialist(
    val id: String = "",
    val organizationId: String = "",
    val cpf: String = "",
    val name: String = "",
    val rg: String = "",
    val credential: String = "",
    val birthDate: String = "",
    val notes: String = "",
    val isactive: Boolean = true,
    val isdeleted: Boolean = false,
    val createdat: String? = null,
    val updatedat: String? = null,
)

@Serializable
data class SpecialistService(
    val id: String = "",
    val organizationId: String = "",
    val specialistId: String = "",
    val serviceId: String = "",
)

@Serializable
data class SpecialistSchedule(
    val id: String = "",
    val unitId: String = "",
    val specialistId: String = "",
    val dayOfWeek: Int = 0,
    val startTime: String = "",
    val endTime: String = "",
    val intervalMinutes: Int = 30,
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
)
