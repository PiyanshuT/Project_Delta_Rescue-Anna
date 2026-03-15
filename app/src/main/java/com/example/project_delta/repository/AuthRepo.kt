package com.example.project_delta.repository

import com.google.firebase.auth.FirebaseAuth
// import com.google.firebase.firestore.FirebaseFirestore

class AuthRepo {
    private val authRepo = FirebaseAuth.getInstance()

    // val db = FirebaseFirestore.getInstance()

    fun registerUser(
        email: String,
        password: String,
        callback: (Boolean, String?) -> Unit
    ) {
        authRepo.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = authRepo.currentUser?.uid
                    callback(true, uid)
                } else {
                    callback(false, null)
                }
            }
    }

    fun currentUserId(): String? = authRepo.currentUser?.uid

    fun loginUser(
        email: String,
        password: String,
        callback: (Boolean) -> Unit
    ) {
        authRepo.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                callback(task.isSuccessful)
            }
    }
}