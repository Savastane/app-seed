package com.boxcity.app.data.service

import com.boxcity.app.data.model.Patient
import io.github.jan.supabase.postgrest.postgrest

object PatientService {

    suspend fun getById(id: String): Result<Patient> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("patient")
                .select {
                    filter {
                        eq("id", id)
                        eq("is_deleted", false)
                    }
                }
                .decodeSingle<Patient>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun search(query: String): Result<List<Patient>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("patient")
                .select {
                    filter {
                        eq("is_deleted", false)
                        or {
                            ilike("name", "%$query%")
                            eq("cpf", query)
                        }
                    }
                }
                .decodeList<Patient>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByOrganization(organizationId: String): Result<List<Patient>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("patient")
                .select {
                    filter {
                        eq("organizationId", organizationId)
                        eq("is_deleted", false)
                    }
                }
                .decodeList<Patient>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Patient): Result<Patient> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("patient")
                .insert(data) { select() }
                .decodeSingle<Patient>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Patient): Result<Patient> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("patient")
                .update(data) {
                    filter { eq("id", id) }
                    select()
                }
                .decodeSingle<Patient>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun delete(id: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("patient")
                .update(mapOf("is_deleted" to true)) {
                    filter { eq("id", id) }
                }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
