package com.example.project_delta.repository

import com.example.project_delta.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class UserRepo {

    private val db = FirebaseDatabase.getInstance().getReference("Users")

    fun addUser(uid:String,user: User){
       db.child(uid).setValue(user)
    }


    fun getUser(uid: String, callback: (User?) -> Unit) {
        db.child(uid).get()
            .addOnSuccessListener { snapshot ->
                val user = snapshot.getValue(User::class.java)
                callback(user)
            }
            .addOnFailureListener {
                callback(null)
            }
    }


    suspend fun getUserById(uid: String): User? {
        val snapshot = db.child(uid).get().await()
        return snapshot.getValue(User::class.java)
    }

}