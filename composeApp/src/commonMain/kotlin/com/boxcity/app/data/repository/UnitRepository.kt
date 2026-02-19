package com.boxcity.app.data.repository

import com.boxcity.app.data.model.OrganizationUnit
import com.boxcity.app.data.service.UnitService

class UnitRepository {
    suspend fun getById(id: String) = UnitService.getById(id)
    suspend fun getByOrganization(orgId: String) = UnitService.getByOrganization(orgId)
    suspend fun create(data: OrganizationUnit) = UnitService.create(data)
    suspend fun update(id: String, data: OrganizationUnit) = UnitService.update(id, data)
}
