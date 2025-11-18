package com.skytexcoder.penugasanaplikasiandroidsederhanacrud

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InventoryItemsViewModel : ViewModel() {
    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username.asStateFlow()

    private val _items = MutableStateFlow<List<InventoryItem>>(emptyList())
    val items: StateFlow<List<InventoryItem>> = _items.asStateFlow()

    fun setUsername(name: String) {
        _username.value = name
    }

    fun addItem(name: String, quantity: Int) {
        val newItem = InventoryItem(name = name, quantity = quantity)
        _items.update { currentList -> currentList + newItem }
    }
}