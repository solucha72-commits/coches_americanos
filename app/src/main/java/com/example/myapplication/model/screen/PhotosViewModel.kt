package com.example.myapplication.model.screen

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Product
import com.example.myapplication.network.ApiClient
import kotlinx.coroutines.launch

sealed interface UiState {
    object Loading : UiState
    data class Success(val products: List<Product>) : UiState
    object Error : UiState
}

class PhotosViewModel : ViewModel() {

    var uiState by mutableStateOf<UiState>(UiState.Loading)
        private set

    init {
        loadCars()
    }

    private fun loadCars() {
        viewModelScope.launch {
            uiState = try {
                UiState.Success(
                    ApiClient.api.getPhotos().products
                )
            } catch (e: Exception) {
                UiState.Error
            }
        }
    }
}
