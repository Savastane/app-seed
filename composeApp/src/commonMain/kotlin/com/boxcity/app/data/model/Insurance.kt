package com.boxcity.app.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Insurance(
    @SerialName("Id") val id: String = "",
    @SerialName("OrganizationId") val organizationId: String = "",
    @SerialName("RazaoSocial") val razaoSocial: String = "",
    @SerialName("Fantasia") val fantasia: String? = null,
    @SerialName("Documento") val documento: String? = null,
    @SerialName("Email") val email: String? = null,
    @SerialName("Celular") val celular: String? = null,
    @SerialName("Endereco") val endereco: String? = null,
    @SerialName("created_at") val createdAt: String? = null,
    @SerialName("updated_at") val updatedAt: String? = null,
)

@Serializable
data class HealthInsurance(
    val id: String = "",
    val organizationId: String = "",
    val cnpj: String = "",
    val companyName: String = "",
    val tradeName: String = "",
    val address: String = "",
    val phone: String = "",
    val email: String = "",
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
)
