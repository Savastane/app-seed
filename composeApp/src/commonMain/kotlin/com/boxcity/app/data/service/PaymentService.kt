package com.boxcity.app.data.service

import com.boxcity.app.data.model.Payment
import io.github.jan.supabase.postgrest.postgrest

object PaymentService {

    suspend fun getById(id: String): Result<Payment> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("payment")
                .select { filter { eq("id", id) } }
                .decodeSingle<Payment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByAppointment(appointmentId: String): Result<List<Payment>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("payment")
                .select { filter { eq("appointmentId", appointmentId) } }
                .decodeList<Payment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getByStatus(status: String): Result<List<Payment>> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("payment")
                .select { filter { eq("status", status) } }
                .decodeList<Payment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun create(data: Payment): Result<Payment> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("payment")
                .insert(data) { select() }
                .decodeSingle<Payment>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateStatus(id: String, status: String): Result<Unit> {
        return try {
            SupabaseConfig.client.postgrest
                .from("payment")
                .update(mapOf("status" to status)) {
                    filter { eq("id", id) }
                }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
