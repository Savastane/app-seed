package com.boxcity.app.domain.auth

import com.boxcity.app.data.repository.AuthRepository

class SignUpUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        fullName: String,
    ): Result<String> {
        if (email.isBlank() || password.isBlank() || fullName.isBlank()) {
            return Result.failure(AuthError.InvalidCredentials.asException())
        }

        return authRepository.signUp(
            email = email.trim(),
            password = password,
            fullName = fullName.trim(),
        )
    }
}
