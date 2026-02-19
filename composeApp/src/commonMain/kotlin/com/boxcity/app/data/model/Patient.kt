package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Patient(
    val id: String = "",
    val organizationId: String = "",
    val medicalRecordNumber: String? = null,
    val dadosBancarioId: String? = null,
    val name: String = "",
    val birthDate: String = "",
    val gender: String? = null,
    val maritalStatus: String? = null,
    val cpf: String? = null,
    val rg: String? = null,
    val healthInsuranceNumber: String? = null,
    val phone: String? = null,
    val email: String? = null,
    val bloodType: String? = null,
    val allergies: List<String>? = null,
    val chronicConditions: List<String>? = null,
    val origin: String? = null,
    val notes: String? = null,
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
    val createdAt: String? = null,
    val updatedAt: String? = null,
)

@Serializable
data class PatientAddress(
    val street: String = "",
    val number: String = "",
    val complement: String? = null,
    val district: String = "",
    val city: String = "",
    val state: String = "",
    val postalCode: String = "",
    val country: String? = null,
)
