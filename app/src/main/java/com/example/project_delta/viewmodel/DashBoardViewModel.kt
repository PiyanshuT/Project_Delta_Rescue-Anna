package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_delta.model.Food
import com.example.project_delta.repository.DashBoardRepo
import com.example.project_delta.repository.HistoryRepo
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DashBoardViewModel: ViewModel(){
    private val _btn= MutableStateFlow("")
    val btn: StateFlow<String> =_btn

    fun updateFoodType(newVal:String){
        _btn.value = newVal
        fetchUsers(newVal)
    }
    private val repo = DashBoardRepo()
    init {
        fetchUsers(btn.value)
    }
    fun fetchUsers(selected: String) {
        viewModelScope.launch(){
            val uid = FirebaseAuth.getInstance().currentUser?.uid
            uid?.let {
                repo.getFoodById(it, selected)
            }
        }
    }
}