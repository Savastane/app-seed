package com.boxcity.app.data.store

import com.boxcity.app.data.model.Organization
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class OrganizationState(
    val organization: Organization? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)

object OrganizationStore {
    private val _state = MutableStateFlow(OrganizationState())
    val state: StateFlow<OrganizationState> = _state.asStateFlow()

    fun setOrganization(organization: Organization) {
        _state.value = _state.value.copy(organization = organization, error = null)
    }

    fun updateOrganization(data: Organization) {
        _state.value = _state.value.copy(organization = data, error = null)
    }

    fun clear() {
        _state.value = OrganizationState()
    }

    fun setError(error: String?) {
        _state.value = _state.value.copy(error = error)
    }
}
