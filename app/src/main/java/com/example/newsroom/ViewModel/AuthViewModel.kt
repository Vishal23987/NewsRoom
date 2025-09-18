package com.example.newsroom.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthRegistrar
import kotlinx.coroutines.flow.MutableStateFlow

class AuthViewModel(): ViewModel() {
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val _authstate = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authstate

    init {
        checkAuthstate()
    }

    fun checkAuthstate() {
        if (auth.currentUser == null) {

            _authstate.value = AuthState.Unauthenticated
        } else {
            _authstate.value = AuthState.Authenticated
        }

    }

    fun login(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            _authstate.value = AuthState.Error("please fill the email and password")
            return
        }
        _authstate.value = AuthState.Loading
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authstate.value = AuthState.Authenticated
                } else {
                    _authstate.value =
                        AuthState.Error(task.exception?.message ?: "Something Went Wrong")
                }
            }
    }


    fun Signup(email: String, password: String, confirmpassword: String) {
        if (email.isEmpty() || password.isEmpty() || confirmpassword.isEmpty()) {
            _authstate.value = AuthState.Error("please fill the email and password")
            return
        }
        _authstate.value = AuthState.Loading
        auth.createUserWithEmailAndPassword(email, password,)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authstate.value = AuthState.Authenticated
                } else {
                    _authstate.value =
                        AuthState.Error(task.exception?.message ?: "Something Went Wrong")
                }
            }
    }
}

sealed class AuthState{
    object Authenticated : AuthState()
    object Unauthenticated : AuthState()
    object  Loading:AuthState()
    data class Error(val message: String):AuthState()



}