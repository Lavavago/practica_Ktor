package com.example.tallerappktor.UI.viewmodel

import android.util.Log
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
                Log.d("KtorViewModel", " Cargando posts...")
                val result = repository.getPosts()
                Log.d("KtorViewModel", " Posts recibidos: ${result.size}")
                _posts.value = result
            } catch (e: Exception) {
                Log.e("KtorViewModel", " Error: ${e.message}", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
}
