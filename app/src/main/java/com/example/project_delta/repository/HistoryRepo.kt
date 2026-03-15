package com.example.project_delta.repository

import com.example.project_delta.model.Food
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class HistoryRepo {
    private val db = FirebaseDatabase.getInstance().getReference("Foods")
    private val receivedDB = FirebaseDatabase.getInstance().getReference("ReceivedFoods")

    /**
     * @param uid current user's UID
     * @param selected 0 -> donor history, 1 -> receiver history
     */
    suspend fun getFoodById(uid: String, selected: Int): List<Food> = withContext(Dispatchers.IO) {
        try {
            if (selected == 1) {
                // Receiver history: foods this user accepted (saved under ReceivedFoods/{uid})
                val snapshot = receivedDB.child(uid).get().await()
                return@withContext snapshot.children.mapNotNull { it.getValue(Food::class.java) }
            }

            // Donor history: foods posted by this user (type = "donor")
            val snapshot = db
                .orderByChild("userId")
                .equalTo(uid)
                .get()
                .await()

            val donors = mutableListOf<Food>()
            for (child in snapshot.children) {
                val food = child.getValue(Food::class.java)
                if (food != null) {
                    food.type = food.type?.lowercase()
                    if (food.type == "donor") {
                        donors.add(food)
                    }
                }
            }
            donors
        } catch (e: Exception) {
            emptyList()
        }
    }
}