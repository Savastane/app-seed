package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.model.Organization
import com.boxcity.app.data.repository.OrganizationRepository
import com.boxcity.app.data.store.OrganizationStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OrganizationEditUiState(
    val organization: Organization = Organization(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val savedSuccessfully: Boolean = false,
)

class OrganizationEditViewModel : ViewModel() {

    private val repository = OrganizationRepository()
    private val _uiState = MutableStateFlow(OrganizationEditUiState())
    val uiState: StateFlow<OrganizationEditUiState> = _uiState.asStateFlow()

    init {
        val org = OrganizationStore.state.value.organization
        if (org != null) {
            _uiState.update { it.copy(organization = org) }
        }
    }

    fun onFieldChange(field: String, value: String) {
        val org = _uiState.value.organization
        val updated = when (field) {
            "tradeName" -> org.copy(tradeName = value)
            "companyName" -> org.copy(companyName = value)
            "cnpj" -> org.copy(cnpj = value)
            "address" -> org.copy(address = value)
            "phone" -> org.copy(phone = value)
            "email" -> org.copy(email = value)
            else -> org
        }
        _uiState.update { it.copy(organization = updated, error = null) }
    }

    fun save() {
        val org = _uiState.value.organization
        _uiState.update { it.copy(isSaving = true, error = null) }

        viewModelScope.launch {
            val result = if (org.id.isNotEmpty()) {
                repository.update(org.id, org)
            } else {
                repository.create(org)
            }

            result.onSuccess { saved ->
                OrganizationStore.setOrganization(saved)
                _uiState.update { it.copy(isSaving = false, savedSuccessfully = true) }
            }.onFailure { e ->
                _uiState.update { it.copy(isSaving = false, error = e.message) }
            }
        }
    }
}
