package com.example.newsroom

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newsroom.ViewModel.AuthViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LogIn.route, modifier = Modifier.padding())
    {
        composable(Screen.LogIn.route) {
            LogInScreen(
                navController = navController,
                authViewModel = navController
            )
        }
        composable(Screen.SignUp.route) {
            SignupScreen(
                navController = navController,
                authViewModel = AuthViewModel,
                modifier = Modifier
            )
        }
        composable(Screen.PostScreen.route) {
            SignupScreen(
                navController = navController,
                authViewModel = AuthViewModel,
                modifier = Modifier
            )
        }
    }





}
data class NavItem(
    val route : String,
    val icon : Int
)
