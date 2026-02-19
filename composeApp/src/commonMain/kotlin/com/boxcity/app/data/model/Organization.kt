package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Organization(
    val id: String = "",
    val cnpj: String = "",
    val companyName: String = "",
    val tradeName: String = "",
    val address: String = "",
    val phone: String = "",
    val email: String = "",
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)
