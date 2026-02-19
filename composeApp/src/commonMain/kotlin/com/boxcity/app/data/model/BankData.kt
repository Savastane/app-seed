package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class BankData(
    val id: String = "",
    val organizationId: String = "",
    val bankName: String = "",
    val agency: String = "",
    val account: String = "",
    val pixKey: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)
