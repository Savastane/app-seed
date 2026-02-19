package com.boxcity.app.data.service

import com.boxcity.app.data.model.Specialist
import com.boxcity.app.data.model.SpecialistService as SpecialistServiceModel
import io.github.jan.supabase.postgrest.postgrest

object SpecialistService {

    suspend fun getByOrganization(organizationId: String): Result<List<Specialist>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialist")
                .select {
                    filter {
                        eq("organizationId", organizationId)
                        eq("isdeleted", false)
                    }
                }
                .decodeList<Specialist>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getById(id: String): Result<Specialist> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialist")
                .select { filter { eq("id", id) } }
                .decodeSingle<Specialist>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Specialist): Result<Specialist> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialist")
                .insert(data) { select() }
                .decodeSingle<Specialist>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Specialist): Result<Specialist> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialist")
                .update(data) {
                    filter { eq("id", id) }
                    select()
                }
                .decodeSingle<Specialist>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun delete(id: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("specialist")
                .update(mapOf("isdeleted" to true)) {
                    filter { eq("id", id) }
                }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getServicesBySpecialist(specialistId: String): Result<List<SpecialistServiceModel>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialistservice")
                .select { filter { eq("specialistId", specialistId) } }
                .decodeList<SpecialistServiceModel>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addServiceToSpecialist(data: SpecialistServiceModel): Result<SpecialistServiceModel> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("specialistservice")
                .insert(data) { select() }
                .decodeSingle<SpecialistServiceModel>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeServiceFromSpecialist(id: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("specialistservice")
                .delete { filter { eq("id", id) } }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
