package com.example.tallerappktor.Data.repository

import com.example.tallerappktor.Data.model.Post
import com.example.tallerappktor.Data.model.PostResponse
import com.example.tallerappktor.Data.network.NetworkClient
import io.ktor.client.call.*
import io.ktor.client.request.*

class PostRepository {

    private val client = NetworkClient.httpClient

    suspend fun getPosts(): List<Post> {
        val response: PostResponse = client.get("https://dummyjson.com/posts").body()
        return response.posts
    }
}
