package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.model.Insurance
import com.boxcity.app.data.repository.InsuranceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class InsuranceListUiState(
    val insurances: List<Insurance> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)

class InsuranceListViewModel : ViewModel() {

    private val repository = InsuranceRepository()
    private val _uiState = MutableStateFlow(InsuranceListUiState())
    val uiState: StateFlow<InsuranceListUiState> = _uiState.asStateFlow()

    fun loadByOrganization(orgId: String) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getByOrganization(orgId).onSuccess { insurances ->
                _uiState.update { it.copy(insurances = insurances, isLoading = false, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun deleteInsurance(id: String) {
        viewModelScope.launch {
            repository.delete(id).onSuccess {
                _uiState.update { state ->
                    state.copy(insurances = state.insurances.filter { it.id != id })
                }
            }
        }
    }
}
