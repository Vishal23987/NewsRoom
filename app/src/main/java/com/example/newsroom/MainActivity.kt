package com.example.newsroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.newsroom.Database.PostDataBase
import com.example.newsroom.SavedPostsScreen
import com.example.newsroom.Screen.PostScreen
import com.example.newsroom.ViewModel.PostViewModel
import com.example.newsroom.ui.theme.NewsRoomTheme


//enum class Screen{
//    POST_LIST,
//    SAVED_POSTS
//}


class MainActivity : ComponentActivity() {
    private lateinit var postViewModel: PostViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Get the database instance
        val database = PostDataBase.getDataBase(this)

        setContent {
            NewsRoomTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Use a ViewModel factory to pass the DAO to the ViewModel
                    val postViewModel: PostViewModel = viewModel(
                        factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                if (modelClass.isAssignableFrom(PostViewModel::class.java)) {
                                    @Suppress("UNCHECKED_CAST")
                                    return PostViewModel(database.postdao()) as T
                                }
                                throw IllegalArgumentException("Unknown ViewModel class")
                            }
                        }
                    )
                    AppNavigation(postViewModel)
                }
            }
        }
    }
}


// Handles navigation between screens
@Composable
fun AppNavigation(postViewModel: PostViewModel) {
    var currentScreen by remember { mutableStateOf(Screen.POST_LIST) }

    when (currentScreen) {
        Screen.POST_LIST -> PostScreen(
            postViewModel = postViewModel,
            onNavigateToSaved = { currentScreen = Screen.SAVED_POSTS }
        )
        Screen.SAVED_POSTS -> SavedPostsScreen(
            postViewModel = postViewModel,
            onNavigateBack = { currentScreen = Screen.POST_LIST }
        )
    }
}