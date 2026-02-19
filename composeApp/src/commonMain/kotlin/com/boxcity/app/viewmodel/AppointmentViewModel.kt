package com.boxcity.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.boxcity.app.data.repository.AppointmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.*

data class AppointmentItem(
    val id: String,
    val time: String,
    val patient: String,
    val service: String,
    val specialist: String,
    val status: String,
)

data class AppointmentUiState(
    val selectedDate: LocalDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date,
    val selectedDateDisplay: String = "",
    val monthDisplay: String = "",
    val weekDates: List<WeekDay> = emptyList(),
    val appointments: List<AppointmentItem> = emptyList(),
    val isLoading: Boolean = false,
    val showNewForm: Boolean = false,
)

data class WeekDay(
    val dayLetter: String,
    val dayNumber: Int,
    val isSelected: Boolean = false,
    val isToday: Boolean = false,
    val date: LocalDate,
)

class AppointmentViewModel : ViewModel() {

    private val repository = AppointmentRepository()
    private val _uiState = MutableStateFlow(AppointmentUiState())
    val uiState: StateFlow<AppointmentUiState> = _uiState.asStateFlow()

    private val today: LocalDate = Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault()).date

    init {
        selectDate(today)
    }

    fun selectDate(date: LocalDate) {
        val weekDays = buildWeekDays(date)
        _uiState.update {
            it.copy(
                selectedDate = date,
                selectedDateDisplay = formatFullDate(date),
                monthDisplay = formatMonthYear(date),
                weekDates = weekDays,
                appointments = getMockAppointments(date),
            )
        }
    }

    fun previousWeek() {
        val current = _uiState.value.selectedDate
        val newDate = current.minus(DatePeriod(days = 7))
        selectDate(newDate)
    }

    fun nextWeek() {
        val current = _uiState.value.selectedDate
        val newDate = current.plus(DatePeriod(days = 7))
        selectDate(newDate)
    }

    fun showNewForm() {
        _uiState.update { it.copy(showNewForm = true) }
    }

    fun hideNewForm() {
        _uiState.update { it.copy(showNewForm = false) }
    }

    fun addAppointment(
        patient: String,
        service: String,
        specialist: String,
        time: String,
        notes: String,
    ) {
        val newItem = AppointmentItem(
            id = (1000..9999).random().toString(),
            time = time,
            patient = patient,
            service = service,
            specialist = specialist,
            status = "scheduled",
        )
        _uiState.update {
            it.copy(
                appointments = it.appointments + newItem,
                showNewForm = false,
            )
        }
    }

    fun onDateSelected(dateString: String) {
        // Keep legacy compatibility
        try {
            val date = LocalDate.parse(dateString)
            selectDate(date)
        } catch (_: Exception) {
            // Ignore invalid date strings
        }
    }

    fun getStatusText(status: String): String = when (status) {
        "confirmed" -> "Confirmado"
        "pending", "scheduled" -> "Pendente"
        "cancelled" -> "Cancelado"
        "completed" -> "Concluído"
        else -> status
    }

    // --- Private helpers ---

    private fun buildWeekDays(selectedDate: LocalDate): List<WeekDay> {
        // Find Sunday of the current week
        val dayOfWeek = selectedDate.dayOfWeek.isoDayNumber // 1=Mon..7=Sun
        val daysToSunday = if (dayOfWeek == 7) 0 else dayOfWeek
        val sunday = selectedDate.minus(DatePeriod(days = daysToSunday))

        val letters = listOf("D", "S", "T", "Q", "Q", "S", "S")
        return (0..6).map { i ->
            val date = sunday.plus(DatePeriod(days = i))
            WeekDay(
                dayLetter = letters[i],
                dayNumber = date.dayOfMonth,
                isSelected = date == selectedDate,
                isToday = date == today,
                date = date,
            )
        }
    }

    private fun formatMonthYear(date: LocalDate): String {
        val month = when (date.monthNumber) {
            1 -> "Janeiro"
            2 -> "Fevereiro"
            3 -> "Março"
            4 -> "Abril"
            5 -> "Maio"
            6 -> "Junho"
            7 -> "Julho"
            8 -> "Agosto"
            9 -> "Setembro"
            10 -> "Outubro"
            11 -> "Novembro"
            12 -> "Dezembro"
            else -> ""
        }
        return "$month De ${date.year}"
    }

    private fun formatFullDate(date: LocalDate): String {
        val dayName = when (date.dayOfWeek) {
            DayOfWeek.MONDAY -> "Segunda-Feira"
            DayOfWeek.TUESDAY -> "Terça-Feira"
            DayOfWeek.WEDNESDAY -> "Quarta-Feira"
            DayOfWeek.THURSDAY -> "Quinta-Feira"
            DayOfWeek.FRIDAY -> "Sexta-Feira"
            DayOfWeek.SATURDAY -> "Sábado"
            DayOfWeek.SUNDAY -> "Domingo"
            else -> ""
        }
        val month = when (date.monthNumber) {
            1 -> "Janeiro"
            2 -> "Fevereiro"
            3 -> "Março"
            4 -> "Abril"
            5 -> "Maio"
            6 -> "Junho"
            7 -> "Julho"
            8 -> "Agosto"
            9 -> "Setembro"
            10 -> "Outubro"
            11 -> "Novembro"
            12 -> "Dezembro"
            else -> ""
        }
        return "$dayName, ${date.dayOfMonth} De $month"
    }

    private fun getMockAppointments(date: LocalDate): List<AppointmentItem> {
        // Return mock data for today, empty for other days
        return if (date == today) {
            listOf(
                AppointmentItem("1", "09:00", "Maria Silva", "Consulta", "Dr. João", "confirmed"),
                AppointmentItem("2", "14:00", "Pedro Santos", "Exame", "Dra. Ana", "pending"),
            )
        } else {
            emptyList()
        }
    }
}
