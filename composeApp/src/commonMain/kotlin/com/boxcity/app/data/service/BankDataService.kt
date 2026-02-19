package com.boxcity.app.data.service

import com.boxcity.app.data.model.BankData
import io.github.jan.supabase.postgrest.postgrest

object BankDataService {

    suspend fun getById(id: String): Result<BankData> {
        return try {
            val result = SupabaseConfig.client.postgrest
                .from("bankdata")
                .select { filter { eq("id", id) } }
                .decodeSingle<BankData>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createOrUpdate(data: BankData): Result<BankData> {
        return try {
            val result = if (data.id.isNotEmpty()) {
                SupabaseConfig.client.postgrest
                    .from("bankdata")
                    .update(data) {
                        filter { eq("id", data.id) }
                        select()
                    }
                    .decodeSingle<BankData>()
            } else {
                SupabaseConfig.client.postgrest
                    .from("bankdata")
                    .insert(data) { select() }
                    .decodeSingle<BankData>()
            }
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
