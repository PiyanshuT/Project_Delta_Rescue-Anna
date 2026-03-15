package com.example.project_delta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_delta.model.Food
import com.example.project_delta.repository.AuthRepo
import com.example.project_delta.repository.DonationsRepo
import com.example.project_delta.repository.UserRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DonorViewModel: ViewModel() {

    private val donationsRepo = DonationsRepo()
    private val authorizationRepo = AuthRepo()
    private val userRepo = UserRepo()

    private val _foodName = MutableStateFlow("")
    val foodName: StateFlow<String> = _foodName
    fun updateFoodName(newFoodName: String){ _foodName.value = newFoodName }

    private val _servingsize = MutableStateFlow("") // maps to capacity
    val servingsize: StateFlow<String> = _servingsize
    fun updateServingSize(newServingSize:String){ _servingsize.value= newServingSize }

    private val _description = MutableStateFlow("")
    val descrption: StateFlow<String> = _description
    fun updateDescrption(newDescription:String){ _description.value=newDescription }

    private val _adddress = MutableStateFlow("")
    val address: StateFlow<String> = _adddress
    fun updateAddress(newAddress:String){ _adddress.value=newAddress }

    private val _date = MutableStateFlow("")
    val date: StateFlow<String> = _date
    fun updateDate(newDate: String) { _date.value=newDate }

    private val _city = MutableStateFlow("")
    val city: StateFlow<String> = _city
    fun updateCity(city: String) { _city.value=city }

    private val _type = MutableStateFlow("")
    val type: StateFlow<String> = _type
    fun updateType(newType: String) {
        _type.value=newType
    }

    private val _foods = MutableStateFlow<List<Food>>(emptyList())
    val foods: StateFlow<List<Food>> get() = _foods

    fun loadFoods() {
        viewModelScope.launch {
            _foods.value = donationsRepo.getFoods()
        }
    }

    private val _userId = MutableStateFlow("")
    val userId: StateFlow<String> = _userId
    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone

    fun getUserById(){
        viewModelScope.launch {
            val uid = authorizationRepo.currentUserId() ?: return@launch
            _userId.value = uid
        }
    }

    fun getCurrentUserPhone(){
        viewModelScope.launch {
            val uid = authorizationRepo.currentUserId() ?: return@launch
            val user = userRepo.getUserById(uid)
            _phone.value = user?.phone ?: ""
        }
    }

    // Clear all data
    fun clearUserData() {
        _foodName.value = ""
        _servingsize.value = ""
        _description.value = ""
        _adddress.value = ""
        _type.value = ""
        _city.value = ""
        _date.value = ""
        _userId.value = ""
    }

    /**
     * Save food to Firebase.
     * @param imageBase64 Optional Base64-encoded image string (compressed JPEG).
     *                    Pass null if user didn't pick a photo.
     */
    fun saveFood(imageBase64: String? = null){
        viewModelScope.launch {
            val uid = authorizationRepo.currentUserId() ?: return@launch
            val food = Food(
                foodItemName = _foodName.value,
                capacity = _servingsize.value,
                description = _description.value,
                address = _adddress.value,
                type = _type.value.lowercase(),
                city = _city.value,
                userId = uid,
                imageBase64 = imageBase64   // stored directly in Realtime DB
            )
            donationsRepo.addFood(food)
        }
    }
}