package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Organization
import com.boxcity.app.data.service.OrganizationService

class OrganizationRepository {

    suspend fun getById(id: String): Result<Organization> {
        return OrganizationService.getById(id)
    }

    suspend fun update(id: String, data: Organization): Result<Organization> {
        return OrganizationService.update(id, data)
    }

    suspend fun create(data: Organization): Result<Organization> {
        return OrganizationService.create(data)
    }
}
