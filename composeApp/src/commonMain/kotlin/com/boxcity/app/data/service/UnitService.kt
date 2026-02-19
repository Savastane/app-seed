package com.boxcity.app.data.service

import com.boxcity.app.data.model.OrganizationUnit
import io.github.jan.supabase.postgrest.postgrest

object UnitService {

    suspend fun getById(id: String): Result<OrganizationUnit> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("unit")
                .select { filter { eq("id", id) } }
                .decodeSingle<OrganizationUnit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByOrganization(organizationId: String): Result<List<OrganizationUnit>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("unit")
                .select {
                    filter {
                        eq("organizationId", organizationId)
                        eq("isdeleted", false)
                    }
                }
                .decodeList<OrganizationUnit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: OrganizationUnit): Result<OrganizationUnit> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("unit")
                .insert(data) { select() }
                .decodeSingle<OrganizationUnit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: OrganizationUnit): Result<OrganizationUnit> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("unit")
                .update(data) {
                    filter { eq("id", id) }
                    select()
                }
                .decodeSingle<OrganizationUnit>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
