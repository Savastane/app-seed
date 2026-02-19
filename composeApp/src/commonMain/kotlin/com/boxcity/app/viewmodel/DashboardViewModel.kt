package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import com.boxcity.app.data.store.AuthStore
import com.boxcity.app.data.store.OrganizationStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DashboardStats(
    val appointmentsToday: Int = 12,
    val patientsTotal: Int = 156,
    val revenueMonth: String = "R$ 15.600,00",
    val pendingAppointments: Int = 3,
)

data class UpcomingAppointment(
    val time: String,
    val patient: String,
    val service: String,
    val status: String,
)

data class DashboardUiState(
    val userName: String = "",
    val organizationName: String = "",
    val stats: DashboardStats = DashboardStats(),
    val upcomingAppointments: List<UpcomingAppointment> = emptyList(),
    val isLoading: Boolean = false,
)

class DashboardViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    private fun loadDashboard() {
        val authState = AuthStore.state.value
        val orgState = OrganizationStore.state.value

        _uiState.value = DashboardUiState(
            userName = authState.user?.name ?: "Usuário",
            organizationName = orgState.organization?.tradeName ?: "Sua Organização",
            stats = DashboardStats(),
            upcomingAppointments = listOf(
                UpcomingAppointment("09:00", "Maria Silva", "Consulta - Dr. João Carlos", "Confirmado"),
                UpcomingAppointment("10:30", "Pedro Santos", "Exame - Dra. Ana Beatriz", "Confirmado"),
                UpcomingAppointment("14:15", "Carlos Oliveira", "Procedimento - Dr. Roberto Alves", "Pendente"),
            ),
        )
    }
}
