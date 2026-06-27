package com.example.lab.data.remote.model

// RegisterRequest.kt
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String
)