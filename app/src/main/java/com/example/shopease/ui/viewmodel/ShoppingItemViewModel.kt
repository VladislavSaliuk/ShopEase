package com.example.shopease.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.shopease.data.database.AppDatabase
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.repository.ShoppingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ShoppingItemViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ShoppingRepository

    private val _listId = MutableLiveData<Int>()
    val items: LiveData<List<ShoppingItem>> = _listId.switchMap { listId ->
        repository.getItemsForList(listId).asLiveData()
    }

    private val _totalPrice = MutableStateFlow(0.0)
    val totalPrice: StateFlow<Double> = _totalPrice

    private val _itemCount = MutableStateFlow(0)
    val itemCount: StateFlow<Int> = _itemCount

    private val _purchasedCount = MutableStateFlow(0)
    val purchasedCount: StateFlow<Int> = _purchasedCount

    init {
        val dao = AppDatabase.getDatabase(application).shoppingDao()
        repository = ShoppingRepository(dao)
    }

    fun setListId(listId: Int) {
        _listId.value = listId
        updateStatistics(listId)
    }

    private fun updateStatistics(listId: Int) = viewModelScope.launch {
        _totalPrice.value = repository.getTotalPrice(listId)
        _itemCount.value = repository.getItemCount(listId)
        _purchasedCount.value = repository.getPurchasedItemCount(listId)
    }

    fun insertItem(item: ShoppingItem) = viewModelScope.launch {
        repository.insertItem(item)
        updateStatistics(item.listId)
    }

    fun updateItem(item: ShoppingItem) = viewModelScope.launch {
        repository.updateItem(item)
        updateStatistics(item.listId)
    }

    fun deleteItem(item: ShoppingItem) = viewModelScope.launch {
        repository.deleteItem(item)
        updateStatistics(item.listId)
    }

    fun toggleItemPurchase(item: ShoppingItem) = viewModelScope.launch {
        repository.updateItemPurchaseStatus(item.id, !item.isPurchased)
        updateStatistics(item.listId)
    }
}