package com.boxcity.app.data.store

import com.boxcity.app.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AuthState(
    val user: User? = null,
    val token: String? = null,
    val isAuthenticated: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
)

object AuthStore {
    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state.asStateFlow()

    fun login(user: User, token: String) {
        _state.value = _state.value.copy(
            user = user,
            token = token,
            isAuthenticated = true,
            error = null,
        )
    }

    fun logout() {
        _state.value = AuthState()
    }

    fun updateUser(data: User) {
        _state.value = _state.value.copy(user = data)
    }

    fun setLoading(loading: Boolean) {
        _state.value = _state.value.copy(isLoading = loading)
    }

    fun setError(error: String?) {
        _state.value = _state.value.copy(error = error)
    }
}
