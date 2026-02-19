package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class MessagePayload<T>(
    val exchange: String,
    val queue: String,
    val routingKey: String,
    val exchangeType: String,
    val data: T,
    val timestamp: String,
    val id: String
)
