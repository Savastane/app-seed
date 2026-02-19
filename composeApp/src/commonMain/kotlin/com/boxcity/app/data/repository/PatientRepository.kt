package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Patient
import com.boxcity.app.data.service.PatientService

class PatientRepository {
    suspend fun getById(id: String) = PatientService.getById(id)
    suspend fun search(query: String) = PatientService.search(query)
    suspend fun getByOrganization(orgId: String) = PatientService.getByOrganization(orgId)
    suspend fun create(data: Patient) = PatientService.create(data)
    suspend fun update(id: String, data: Patient) = PatientService.update(id, data)
    suspend fun delete(id: String) = PatientService.delete(id)
}
