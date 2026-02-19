package com.boxcity.app.data.service

import com.boxcity.app.data.model.Appointment
import io.github.jan.supabase.postgrest.postgrest

object AppointmentService {

    suspend fun getByDate(date: String): Result<List<Appointment>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("appointment")
                .select {
                    filter {
                        eq("date", date)
                        eq("isActive", true)
                    }
                }
                .decodeList<Appointment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getById(id: String): Result<Appointment> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("appointment")
                .select { filter { eq("id", id) } }
                .decodeSingle<Appointment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Appointment): Result<Appointment> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("appointment")
                .insert(data) { select() }
                .decodeSingle<Appointment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun update(id: String, data: Appointment): Result<Appointment> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("appointment")
                .update(data) {
                    filter { eq("id", id) }
                    select()
                }
                .decodeSingle<Appointment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun cancel(id: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("appointment")
                .update(mapOf("status" to "cancelled")) {
                    filter { eq("id", id) }
                }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
