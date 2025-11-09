package com.example.tallerappktor.UI.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tallerappktor.Data.model.Post
import com.example.tallerappktor.Data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val repository = PostRepository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadPosts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                println("🔵 Cargando posts desde el repositorio...")
                val result = repository.getPosts()
                println("🟢 Resultado obtenido (${result.size} posts)")
                _posts.value = result
            } catch (e: Exception) {
                println("🔴 Error al cargar posts: ${e.message}")
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

}
