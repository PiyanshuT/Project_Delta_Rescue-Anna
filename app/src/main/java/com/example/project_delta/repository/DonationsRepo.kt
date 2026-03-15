package com.example.project_delta.repository

import com.example.project_delta.model.Food
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class DonationsRepo {

    private val foodDB = FirebaseDatabase.getInstance().getReference("Foods")
    private val receivedDB = FirebaseDatabase.getInstance().getReference("ReceivedFoods")

    fun addFood(food: Food) {
        foodDB.push().setValue(food)
    }

    suspend fun getFoods(): List<Food> {
        val snapshot = foodDB.get().await()
        return snapshot.children.mapNotNull { it.getValue(Food::class.java) }
    }

    suspend fun deleteFood(food: Food): Boolean {
        return try {
            val snapshot = foodDB.get().await()
            for (child in snapshot.children) {
                val existing = child.getValue(Food::class.java)
                if (existing == food) { // data class equality
                    child.ref.removeValue().await()
                    return true
                }
            }
            false // not found
        } catch (e: Exception) {
            false
        }
    }

    // Save a copy of the accepted food under ReceivedFoods/{receiverUid}/
    fun saveReceivedFood(receiverUid: String, food: Food) {
        receivedDB.child(receiverUid).push().setValue(food)
    }

    suspend fun getReceivedFoods(receiverUid: String): List<Food> {
        return try {
            val snapshot = receivedDB.child(receiverUid).get().await()
            snapshot.children.mapNotNull { it.getValue(Food::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }
}


