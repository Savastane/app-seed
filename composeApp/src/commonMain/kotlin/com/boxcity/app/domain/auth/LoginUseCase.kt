package com.boxcity.app.domain.auth

import com.boxcity.app.data.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String): Result<LoginResult> {
        if (email.isBlank() || password.isBlank()) {
            return Result.failure(
                AuthError.InvalidCredentials.asException(),
            )
        }

        return authRepository.login(
            email = email.trim(),
            password = password,
        )
    }
}
