package com.boxcity.app.data.service

import com.boxcity.app.data.model.Service
import io.github.jan.supabase.postgrest.postgrest

object ServiceService {

    suspend fun getById(id: String): Result<Service> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .select { filter { eq("id", id) } }
                .decodeSingle<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByOrganization(organizationId: String): Result<List<Service>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .select {
                    filter {
                        eq("organizationId", organizationId)
                        eq("isdeleted", false)
                    }
                }
                .decodeList<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByType(type: String): Result<List<Service>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .select {
                    filter {
                        eq("type", type)
                        eq("isdeleted", false)
                    }
                }
                .decodeList<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun search(query: String): Result<List<Service>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .select {
                    filter {
                        ilike("name", "%$query%")
                        eq("isdeleted", false)
                    }
                }
                .decodeList<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Service): Result<Service> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .insert(data) { select() }
                .decodeSingle<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Service): Result<Service> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("service")
                .update(data) {
                    filter { eq("id", id) }
                    select()
                }
                .decodeSingle<Service>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
