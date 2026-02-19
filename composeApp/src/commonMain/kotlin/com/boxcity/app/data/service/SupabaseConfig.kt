package com.boxcity.app.data.service

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

object SupabaseConfig {
    const val SCHEMA = "partner"
    private val mutex = Mutex()
    @Volatile
    private var initializedClient: SupabaseClient? = null

    suspend fun initialize(
        supabaseUrl: String,
        supabaseAnonKey: String,
    ) {
        if (initializedClient != null) return

        mutex.withLock {
            if (initializedClient != null) return

            initializedClient = createSupabaseClient(
                supabaseUrl = supabaseUrl,
                supabaseKey = supabaseAnonKey,
            ) {
                install(Auth)
                install(Postgrest) {
                    defaultSchema = SCHEMA
                }
            }
        }
    }

    val client: SupabaseClient
        get() = initializedClient
            ?: error("SupabaseConfig nao inicializado. Chame SupabaseConfig.initialize(url, key) antes de usar os services.")
}
