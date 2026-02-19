package com.boxcity.app.data.service

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

object AuthService {

    suspend fun signIn(email: String, password: String): Result<String> {
        return try {
            SupabaseConfig.client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            val session = SupabaseConfig.client.auth.currentSessionOrNull()
            Result.success(session?.accessToken ?: "")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signUp(email: String, password: String, fullName: String): Result<String> {
        return try {
            SupabaseConfig.client.auth.signUpWith(Email) {
                this.email = email
                this.password = password
                this.data = kotlinx.serialization.json.buildJsonObject {
                    put("full_name", kotlinx.serialization.json.JsonPrimitive(fullName))
                }
            }
            Result.success("OK")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signOut(): Result<Unit> {
        return try {
            SupabaseConfig.client.auth.signOut()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCurrentUserId(): String? {
        return try {
            SupabaseConfig.client.auth.currentUserOrNull()?.id
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getCurrentUserEmail(): String? {
        return try {
            SupabaseConfig.client.auth.currentUserOrNull()?.email
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getSession(): Boolean {
        return try {
            SupabaseConfig.client.auth.currentSessionOrNull() != null
        } catch (e: Exception) {
            false
        }
    }
}
