package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import com.example.project_delta.model.User
import com.example.project_delta.repository.UserRepo
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProfileViewModel(
    private val userRepo: UserRepo = UserRepo()
) : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    /** Call this when Profile screen opens */
    fun fetchCurrentUser() {
        val firebaseUser = auth.currentUser ?: return
        val uid = firebaseUser.uid

        userRepo.getUser(uid) { fetchedUser ->
            if (fetchedUser != null) {
                // If name is blank in Realtime DB, fall back to FirebaseAuth displayName
                val resolvedName = if (!fetchedUser.name.isNullOrBlank()) {
                    fetchedUser.name
                } else {
                    firebaseUser.displayName ?: firebaseUser.email?.substringBefore("@") ?: "User"
                }
                _user.value = fetchedUser.copy(name = resolvedName)
            } else {
                // Fallback: build a User from FirebaseAuth data
                _user.value = User(
                    name = firebaseUser.displayName
                        ?: firebaseUser.email?.substringBefore("@")
                        ?: "User",
                    email = firebaseUser.email ?: ""
                )
            }
        }
    }
}
