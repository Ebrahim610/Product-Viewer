package com.example.product_viewer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class ProductViewModel : ViewModel(){
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    init{
        fetchProducts()
    }

    private fun fetchProducts(){
        viewModelScope.launch {
            try {
                _products.value = RetrofitClient.api.getProducts()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}