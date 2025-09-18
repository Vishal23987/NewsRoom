package com.example.newsroom.ViewModel

//import androidx.compose.ui.platform.DisableContentCapture
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.newsroom.model.Post
//import com.example.newsroom.model.RetrofitClint
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.withContext

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsroom.Database.PostDao
import com.example.newsroom.Database.postEntity
import com.example.newsroom.model.RetrofitClient
import com.example.newsroom.model.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext



class PostViewModel(private val postDao: PostDao) : ViewModel() {
    // MutableStateFlow for network-fetched posts
    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    // StateFlow for Room-saved posts
    val savedPosts: StateFlow<List<postEntity>> = postDao.getAllSavePosts().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000), // Keep the flow hot for 5 seconds after the last subscriber
        initialValue = emptyList()
    )

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetchposts()
    }

    private fun fetchposts() {
        viewModelScope.launch {

            _isLoading.value = true
            _error.value = null
            try {
                val fetchedpost = withContext(Dispatchers.IO) {
                    RetrofitClient.postapiserviecs.getpost()
                }

                _posts.value = fetchedpost
            } catch (e: Exception) {
                //
                _error.value = "Failed to fetch posts: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }


    // Function to save a post to the Room database
    fun savePost(post: Post) {
        viewModelScope.launch {
            postDao.insertPostDao(
                postEntity(
                    userId = post.userId,
                    id = post.id,
                    title = post.title,
                    body = post.body
                )
            )
        }
    }

}

//class PostViewModel(): ViewModel() {
//
//    private val _posts = MutableStateFlow<List<Post>>(emptyList())
//    val posts: StateFlow<List<Post>> = _posts
//
//    private val _isLoading = MutableStateFlow(true)
//    val isLoading: StateFlow<Boolean> = _isLoading
//
//    private val _error = MutableStateFlow<String?>(null)
//    val error: StateFlow<String?> = _error
//
//    init{
//        fetchposts()
//    }
//
//    private fun fetchposts() {
//        _isLoading.value = true
//        _error.value = null
//
//        try {
//            viewModelScope.launch{
//                val Fechedpost = withContext(Dispatchers.IO){
//                    RetrofitClint.postapiservices.getpost()
//
//                }
//                _posts.value = Fechedpost
//
//            }
//        }catch (e: Exception){
//               _error.value = "sdbfefdcbffdc: ${e.message}"
//        }finally {
//            _isLoading.value = false
//        }
//    }
//
//
//}