package com.boxcity.app.domain.auth

import com.boxcity.app.data.model.User

data class LoginResult(
    val user: User,
    val token: String,
)
