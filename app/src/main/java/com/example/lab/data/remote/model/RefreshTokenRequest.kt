package com.example.lab.data.remote.model

// RefreshTokenRequest.kt
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenRequest(
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("device_id")     val deviceId: String
)