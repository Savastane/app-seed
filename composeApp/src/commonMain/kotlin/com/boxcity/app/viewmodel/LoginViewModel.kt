package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.repository.AuthRepository
import com.boxcity.app.data.repository.SupabaseAuthRepository
import com.boxcity.app.data.store.AuthStore
import com.boxcity.app.domain.auth.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "demo@demo.com",
    val password: String = "cacau@2025",
    val error: String? = null,
    val isLoading: Boolean = false,
) {
    val isFormValid: Boolean get() = email.isNotBlank() && password.isNotBlank()
}

class LoginViewModel : ViewModel() {

    private val authRepository: AuthRepository = SupabaseAuthRepository()
    private val loginUseCase = LoginUseCase(authRepository)
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, error = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, error = null) }
    }

    fun onLogin(onSuccess: () -> Unit) {
        val state = _uiState.value
        if (!state.isFormValid) {
            _uiState.update { it.copy(error = "Por favor, preencha todos os campos") }
            return
        }

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = loginUseCase(state.email, state.password)
            result.onSuccess { loginResult ->
                AuthStore.login(loginResult.user, loginResult.token)
                _uiState.update { it.copy(isLoading = false) }
                onSuccess()
            }.onFailure { e ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Falha ao fazer login. Verifique suas credenciais."
                    )
                }
            }
        }
    }
}
