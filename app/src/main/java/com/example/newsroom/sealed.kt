package com.example.newsroom

sealed class Screen(val route: String) {
    object LogIn : Screen("login")
    object SignUp : Screen("signup")

    object PostScreen : Screen("postscreen")

    object SavedScreen : Screen("savedscreen")


}