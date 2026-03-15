package com.example.project_delta.repository

import com.example.project_delta.model.Food
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class DashBoardRepo {
    private val db = FirebaseDatabase.getInstance().getReference("Foods")

    suspend fun getFoodById(uid: String, selected: String){
        val snapshot = db.child(uid).get().await()

        for (child in snapshot.children){
            var user = child.getValue(Food::class.java)
            user?.type =  selected
        }
    }
}