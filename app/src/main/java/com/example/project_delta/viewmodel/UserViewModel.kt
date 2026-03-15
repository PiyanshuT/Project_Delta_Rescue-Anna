package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_delta.model.User
import com.example.project_delta.repository.AuthRepo
import com.example.project_delta.repository.UserRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Callback


class UserViewModel : ViewModel() {
    private val repository = UserRepo()

    private val authRepo = AuthRepo()

    // Name
    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    // Email
    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    // Password
    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    // Phone
    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone

    // City
    private val _city = MutableStateFlow("")
    val city: StateFlow<String> = _city

    // Update Functions
    fun updateName(newName: String) {
        _name.value = newName
    }

    fun updateEmail(newEmail: String) {
        _email.value = newEmail
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword
    }

    fun updatePhone(newPhone: String) {
        _phone.value = newPhone
    }

    fun updateCity(newCity: String) {
        _city.value = newCity
    }

    // Clear all data
    fun clearUserData() {
        _name.value = ""
        _email.value = ""
        _password.value = ""
        _phone.value = ""
        _city.value = ""
    }

    //save user
    fun register(callback: (Boolean) -> Unit) {
        viewModelScope.launch {
//            val user = User(
//                _name.value,
//                _email.value,
//                _phone.value,
//                _password.value,
//                _city.value,
//            )
            authRepo.registerUser(_email.value, _password.value) { success, uid ->
                if (success && uid != null) {
                    val user = User(
                        _name.value,
                        _email.value,
                        _phone.value,
                        _city.value
                    )
                    repository.addUser(uid, user)
                    callback(true)
                } else {
                    callback(false)
                }
            }
        }
    }
}