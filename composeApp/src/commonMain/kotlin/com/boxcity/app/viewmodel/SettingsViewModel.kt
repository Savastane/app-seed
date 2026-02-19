package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.repository.AuthRepository
import com.boxcity.app.data.repository.SupabaseAuthRepository
import com.boxcity.app.data.store.AuthStore
import com.boxcity.app.data.store.OrganizationStore
import com.boxcity.app.domain.auth.SignOutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SettingsUiState(
    val userName: String = "",
    val userEmail: String = "",
    val userRole: String = "",
    val organizationName: String = "",
    val userInitial: String = "U",
)

class SettingsViewModel : ViewModel() {

    private val authRepository: AuthRepository = SupabaseAuthRepository()
    private val signOutUseCase = SignOutUseCase(authRepository)
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        val authState = AuthStore.state.value
        val orgState = OrganizationStore.state.value
        val user = authState.user

        _uiState.value = SettingsUiState(
            userName = user?.name ?: "",
            userEmail = user?.email ?: "",
            userRole = when (user?.role) {
                "admin" -> "Administrador"
                "manager" -> "Gerente"
                "specialist" -> "Especialista"
                "receptionist" -> "Recepcionista"
                else -> "Usuário"
            },
            organizationName = orgState.organization?.tradeName ?: "Sua Organização",
            userInitial = user?.name?.firstOrNull()?.uppercase() ?: "U",
        )
    }

    fun onLogout(onLoggedOut: () -> Unit) {
        viewModelScope.launch {
            signOutUseCase()
            AuthStore.logout()
            OrganizationStore.clear()
            onLoggedOut()
        }
    }
}
