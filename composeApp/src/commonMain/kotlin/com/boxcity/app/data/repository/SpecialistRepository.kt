package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Specialist
import com.boxcity.app.data.model.SpecialistService as SpecialistServiceModel
import com.boxcity.app.data.service.SpecialistService

class SpecialistRepository {
    suspend fun getByOrganization(orgId: String) = SpecialistService.getByOrganization(orgId)
    suspend fun getById(id: String) = SpecialistService.getById(id)
    suspend fun create(data: Specialist) = SpecialistService.create(data)
    suspend fun update(id: String, data: Specialist) = SpecialistService.update(id, data)
    suspend fun delete(id: String) = SpecialistService.delete(id)
    suspend fun getServicesBySpecialist(specialistId: String) = SpecialistService.getServicesBySpecialist(specialistId)
    suspend fun addService(data: SpecialistServiceModel) = SpecialistService.addServiceToSpecialist(data)
    suspend fun removeService(id: String) = SpecialistService.removeServiceFromSpecialist(id)
}
