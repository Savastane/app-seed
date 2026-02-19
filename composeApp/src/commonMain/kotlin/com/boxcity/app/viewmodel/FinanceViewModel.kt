package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FinancialSummary(
    val revenue: String = "R$ 15.600,00",
    val expenses: String = "R$ 5.200,00",
    val profit: String = "R$ 10.400,00",
    val pendingPayments: String = "R$ 3.800,00",
)

data class PaymentMethodStat(
    val method: String,
    val amount: String,
    val percentage: Float,
)

data class Transaction(
    val id: String,
    val date: String,
    val description: String,
    val amount: String,
    val type: String,
    val method: String,
)

data class FinanceUiState(
    val selectedPeriod: String = "month",
    val summary: FinancialSummary = FinancialSummary(),
    val paymentMethods: List<PaymentMethodStat> = emptyList(),
    val recentTransactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
)

class FinanceViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FinanceUiState())
    val uiState: StateFlow<FinanceUiState> = _uiState.asStateFlow()

    init {
        loadFinanceData()
    }

    private fun loadFinanceData() {
        _uiState.value = FinanceUiState(
            paymentMethods = listOf(
                PaymentMethodStat("Plano de Saúde", "R$ 8.200,00", 52.6f),
                PaymentMethodStat("Cartão", "R$ 3.500,00", 22.4f),
                PaymentMethodStat("PIX", "R$ 2.100,00", 13.5f),
                PaymentMethodStat("Dinheiro", "R$ 1.000,00", 6.4f),
                PaymentMethodStat("RedeCity", "R$ 800,00", 5.1f),
            ),
            recentTransactions = listOf(
                Transaction("1", "30/05/2025", "Consulta - Maria Silva", "R$ 150,00", "income", "Plano de Saúde"),
                Transaction("2", "29/05/2025", "Procedimento - Pedro Santos", "R$ 280,00", "income", "Cartão"),
                Transaction("3", "28/05/2025", "Pagamento Fornecedor", "R$ 520,00", "expense", "PIX"),
                Transaction("4", "27/05/2025", "Exame - Carlos Oliveira", "R$ 120,00", "income", "RedeCity"),
            ),
        )
    }

    fun onPeriodSelected(period: String) {
        _uiState.update { it.copy(selectedPeriod = period) }
    }
}
