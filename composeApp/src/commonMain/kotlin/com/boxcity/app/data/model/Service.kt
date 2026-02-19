package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
enum class ServiceType {
    Consulta, Procedimento, Tratamento, Exame, Sessão
}

@Serializable
data class Service(
    val id: String = "",
    val organizationId: String = "",
    val name: String = "",
    val type: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)
