package com.boxcity.app.domain.auth

sealed interface AuthError {
    data object InvalidCredentials : AuthError
    data object Network : AuthError
    data object Unknown : AuthError
}

fun AuthError.asException(): Exception {
    val message = when (this) {
        AuthError.InvalidCredentials -> "Credenciais inválidas. Verifique e tente novamente."
        AuthError.Network -> "Falha de rede. Verifique sua conexão e tente novamente."
        AuthError.Unknown -> "Erro inesperado ao autenticar."
    }
    return IllegalStateException(message)
}
