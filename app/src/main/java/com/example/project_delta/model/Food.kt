package com.example.project_delta.model


import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Food(
    val foodItemName: String? = null,
    val capacity: String? = null,
    val description: String? = null,
    val address: String? = null,
    var type: String? = null,
    val city: String? = null,
    var userId: String? = null,
    val imageBase64: String? = null   // Base64-encoded image stored directly in Firebase
): Parcelable
   // All fields must have default values so Firebase can deserialize an empty object first







