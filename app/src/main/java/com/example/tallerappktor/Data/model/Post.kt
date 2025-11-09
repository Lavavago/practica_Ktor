package com.example.tallerappktor.Data.model

import kotlinx.serialization.Serializable
@Serializable
data class Post(
    val userId: Int? = null, // Algunos endpoints lo incluyen
    val id: Int,
    val title: String,
    val body: String
)
