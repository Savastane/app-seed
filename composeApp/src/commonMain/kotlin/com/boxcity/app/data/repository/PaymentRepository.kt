package com.boxcity.app.data.repository

import com.boxcity.app.data.model.Payment
import com.boxcity.app.data.service.PaymentService

class PaymentRepository {
    suspend fun getById(id: String) = PaymentService.getById(id)
    suspend fun getByAppointment(appointmentId: String) = PaymentService.getByAppointment(appointmentId)
    suspend fun getByStatus(status: String) = PaymentService.getByStatus(status)
    suspend fun create(data: Payment) = PaymentService.create(data)
    suspend fun updateStatus(id: String, status: String) = PaymentService.updateStatus(id, status)
}
