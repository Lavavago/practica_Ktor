package com.example.tallerappktor.Data.model

import kotlinx.serialization.Serializable

@Serializable
data class PostResponse(
    val posts: List<Post>
)
