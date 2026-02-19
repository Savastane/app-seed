package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Service
import com.boxcity.app.data.service.ServiceService

class ServiceRepository {
    suspend fun getById(id: String) = ServiceService.getById(id)
    suspend fun getByOrganization(orgId: String) = ServiceService.getByOrganization(orgId)
    suspend fun getByType(type: String) = ServiceService.getByType(type)
    suspend fun search(query: String) = ServiceService.search(query)
    suspend fun create(data: Service) = ServiceService.create(data)
    suspend fun update(id: String, data: Service) = ServiceService.update(id, data)
}
