package com.boxcity.app.domain.auth

import com.boxcity.app.data.repository.AuthRepository

class SignOutUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): Result<Unit> {
        return authRepository.signOut()
    }
}
