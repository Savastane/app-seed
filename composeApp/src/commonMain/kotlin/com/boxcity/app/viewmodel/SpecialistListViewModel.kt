package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.model.Specialist
import com.boxcity.app.data.repository.SpecialistRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SpecialistListUiState(
    val specialists: List<Specialist> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)

class SpecialistListViewModel : ViewModel() {

    private val repository = SpecialistRepository()
    private val _uiState = MutableStateFlow(SpecialistListUiState())
    val uiState: StateFlow<SpecialistListUiState> = _uiState.asStateFlow()

    fun loadByOrganization(orgId: String) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            repository.getByOrganization(orgId).onSuccess { specialists ->
                _uiState.update { it.copy(specialists = specialists, isLoading = false, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun deleteSpecialist(id: String) {
        viewModelScope.launch {
            repository.delete(id).onSuccess {
                _uiState.update { state ->
                    state.copy(specialists = state.specialists.filter { it.id != id })
                }
            }
        }
    }
}
