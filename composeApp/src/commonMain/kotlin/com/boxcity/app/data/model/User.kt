package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String = "",
    val organizationId: String = "",
    val email: String = "",
    val name: String = "",
    val role: String = "admin",
    val phone: String? = null,
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)

@Serializable
data class UserOrganization(
    val userId: String = "",
    val organizationId: String = "",
    val role: String = "member",
    val createdAt: String? = null,
    val updatedAt: String? = null,
)
