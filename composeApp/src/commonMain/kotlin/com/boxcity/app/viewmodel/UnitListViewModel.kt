package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.model.OrganizationUnit
import com.boxcity.app.data.repository.UnitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UnitListUiState(
    val units: List<OrganizationUnit> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)

class UnitListViewModel : ViewModel() {

    private val repository = UnitRepository()
    private val _uiState = MutableStateFlow(UnitListUiState())
    val uiState: StateFlow<UnitListUiState> = _uiState.asStateFlow()

    fun loadByOrganization(orgId: String) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getByOrganization(orgId).onSuccess { units ->
                _uiState.update { it.copy(units = units, isLoading = false, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
