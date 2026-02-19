package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Appointment
import com.boxcity.app.data.service.AppointmentService

class AppointmentRepository {
    suspend fun getByDate(date: String) = AppointmentService.getByDate(date)
    suspend fun getById(id: String) = AppointmentService.getById(id)
    suspend fun create(data: Appointment) = AppointmentService.create(data)
    suspend fun update(id: String, data: Appointment) = AppointmentService.update(id, data)
    suspend fun cancel(id: String) = AppointmentService.cancel(id)
}
