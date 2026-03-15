package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_delta.model.Food
import com.example.project_delta.repository.DonationsRepo
import com.example.project_delta.repository.UserRepo
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ViewDetailViewModel: ViewModel() {

    private val userRepo = UserRepo()
    private val donationsRepo = DonationsRepo()

    private val _searchtext = MutableStateFlow("")
    val searchtext: StateFlow<String> = _searchtext

    fun getListBySearchText(newtext:String){
        _searchtext.value=newtext
    }

    private val _donorPhone = MutableStateFlow("")
    val donorPhone: StateFlow<String> = _donorPhone
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun getUserPhoneNumber(food: Food) {
        val uid = food.userId ?: return
        viewModelScope.launch {
            val user = userRepo.getUserById(uid)
            _donorPhone.value = user?.phone ?: ""
        }
    }

    private val _deleteFoodItem = MutableStateFlow(false)
    val deleteFoodItem: StateFlow<Boolean> = _deleteFoodItem

    fun deleteFood(food: Food) {
        viewModelScope.launch {
            val success = donationsRepo.deleteFood(food)
            if (success) {
                // Save a record so the receiver can see it in their history
                val receiverUid = FirebaseAuth.getInstance().currentUser?.uid
                if (receiverUid != null) {
                    donationsRepo.saveReceivedFood(receiverUid, food)
                }
            }
            _deleteFoodItem.value = success
        }
    }
}