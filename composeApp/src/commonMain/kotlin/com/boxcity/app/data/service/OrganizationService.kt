package com.boxcity.app.data.service

import com.boxcity.app.data.model.Organization
import io.github.jan.supabase.postgrest.postgrest

object OrganizationService {

    suspend fun getById(id: String): Result<Organization> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("organization")
                .select { filter { eq("id", id) } }
                .decodeSingle<Organization>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Organization): Result<Organization> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("organization")
                .update(data) { filter { eq("id", id) } }
                .decodeSingle<Organization>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Organization): Result<Organization> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("organization")
                .insert(data) { select() }
                .decodeSingle<Organization>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
