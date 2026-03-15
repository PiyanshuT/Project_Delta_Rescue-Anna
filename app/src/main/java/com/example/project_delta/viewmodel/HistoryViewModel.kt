package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_delta.model.Food
import com.example.project_delta.repository.HistoryRepo
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HistoryViewModel: ViewModel() {

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab

    private val repo = HistoryRepo()
    private val _donorid = MutableStateFlow<List<Food>>(emptyList())
    val donorid: StateFlow<List<Food>> = _donorid

    init {
        fetchUsers(0)
    }

    fun updatedSelectedTab(newVal:Int){
        _selectedTab.value = newVal
        fetchUsers(newVal)
    }

    fun fetchUsers(selected: Int){
        viewModelScope.launch {
            val uid= FirebaseAuth.getInstance().currentUser?.uid
            uid?.let {
                _donorid.value = repo.getFoodById(it, selected)
            }
        }
    }
}