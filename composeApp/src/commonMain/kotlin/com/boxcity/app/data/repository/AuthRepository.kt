package com.boxcity.app.data.repository

import com.boxcity.app.data.model.User
import com.boxcity.app.data.service.AuthService
import com.boxcity.app.domain.auth.AuthError
import com.boxcity.app.domain.auth.LoginResult
import com.boxcity.app.domain.auth.asException

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<LoginResult>
    suspend fun signUp(email: String, password: String, fullName: String): Result<String>
    suspend fun signOut(): Result<Unit>
    suspend fun hasSession(): Boolean
}

class SupabaseAuthRepository(
    private val authService: AuthService = AuthService,
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<LoginResult> {
        return authService.signIn(email, password)
            .mapCatching { token ->
                val userId = authService.getCurrentUserId() ?: ""
                val userEmail = authService.getCurrentUserEmail() ?: email
                LoginResult(
                    user = User(
                        id = userId,
                        organizationId = "",
                        email = userEmail,
                        name = userEmail.substringBefore("@"),
                        role = "admin",
                        isActive = true,
                        isDeleted = false,
                    ),
                    token = token,
                )
            }
            .mapErrorToAuthDomain()
    }

    override suspend fun signUp(email: String, password: String, fullName: String): Result<String> {
        return authService.signUp(email, password, fullName).mapErrorToAuthDomain()
    }

    override suspend fun signOut(): Result<Unit> {
        return authService.signOut().mapErrorToAuthDomain()
    }

    override suspend fun hasSession(): Boolean {
        return authService.getSession()
    }
}

private fun <T> Result<T>.mapErrorToAuthDomain(): Result<T> {
    return fold(
        onSuccess = { Result.success(it) },
        onFailure = { throwable ->
            val message = throwable.message.orEmpty()
            val authError = when {
                message.contains("invalid", ignoreCase = true) ||
                    message.contains("credentials", ignoreCase = true) ||
                    message.contains("password", ignoreCase = true) -> AuthError.InvalidCredentials

                message.contains("network", ignoreCase = true) ||
                    message.contains("timeout", ignoreCase = true) -> AuthError.Network

                else -> AuthError.Unknown
            }
            Result.failure(authError.asException())
        }
    )
}
