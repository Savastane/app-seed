package com.boxcity.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Announcement(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val link: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val isActive: Boolean = true,
    val isDeleted: Boolean = false,
)
