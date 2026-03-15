package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.project_delta.repository.AuthRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Callback

class LoginViewModel: ViewModel() {
    private val repo = AuthRepo()

    // Email
    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email


    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password


    fun updateEmail(newEmail: String) {
        _email.value = newEmail
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword
    }


    fun login(callback:(Boolean)-> Unit){
        viewModelScope.launch {
            repo.loginUser(
                _email.value,
                _password.value){
                success->
                callback(success)
            }
        }
    }
}