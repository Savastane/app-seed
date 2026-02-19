package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Insurance
import com.boxcity.app.data.service.InsuranceService

class InsuranceRepository {
    suspend fun getByOrganization(orgId: String) = InsuranceService.getByOrganization(orgId)
    suspend fun getById(id: String) = InsuranceService.getById(id)
    suspend fun create(data: Insurance) = InsuranceService.create(data)
    suspend fun update(id: String, data: Insurance) = InsuranceService.update(id, data)
    suspend fun delete(id: String) = InsuranceService.delete(id)
}
