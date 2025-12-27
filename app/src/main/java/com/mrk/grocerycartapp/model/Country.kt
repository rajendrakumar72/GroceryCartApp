package com.mrk.grocerycartapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Country(
    val code: String,       // e.g., "880"
    val nameCode: String,   // e.g., "BD"
    val fullName: String    // e.g., "Bangladesh"
)