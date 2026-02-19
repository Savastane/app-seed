package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.model.Patient
import com.boxcity.app.data.repository.PatientRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PatientListUiState(
    val patients: List<Patient> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
)

class PatientListViewModel : ViewModel() {

    private val repository = PatientRepository()
    private val _uiState = MutableStateFlow(PatientListUiState())
    val uiState: StateFlow<PatientListUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        if (query.length >= 2) {
            search(query)
        }
    }

    fun search(query: String) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.search(query).onSuccess { patients ->
                _uiState.update { it.copy(patients = patients, isLoading = false, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun loadByOrganization(orgId: String) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getByOrganization(orgId).onSuccess { patients ->
                _uiState.update { it.copy(patients = patients, isLoading = false, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun deletePatient(id: String) {
        viewModelScope.launch {
            repository.delete(id).onSuccess {
                _uiState.update { state ->
                    state.copy(patients = state.patients.filter { it.id != id })
                }
            }
        }
    }
}
