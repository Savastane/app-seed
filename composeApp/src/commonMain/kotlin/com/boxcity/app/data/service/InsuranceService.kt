package com.boxcity.app.data.service

import com.boxcity.app.data.model.Insurance
import io.github.jan.supabase.postgrest.postgrest

object InsuranceService {

    suspend fun getByOrganization(organizationId: String): Result<List<Insurance>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("insurance")
                .select {
                    filter { eq("OrganizationId", organizationId) }
                    order("created_at", io.github.jan.supabase.postgrest.query.Order.DESCENDING)
                }
                .decodeList<Insurance>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getById(id: String): Result<Insurance> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("insurance")
                .select { filter { eq("Id", id) } }
                .decodeSingle<Insurance>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Insurance): Result<Insurance> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("insurance")
                .insert(data) { select() }
                .decodeSingle<Insurance>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Insurance): Result<Insurance> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("insurance")
                .update(data) {
                    filter { eq("Id", id) }
                    select()
                }
                .decodeSingle<Insurance>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun delete(id: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("insurance")
                .delete { filter { eq("Id", id) } }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
