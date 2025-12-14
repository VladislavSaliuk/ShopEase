package com.example.shopease.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.shopease.data.database.AppDatabase
import com.example.shopease.data.entity.ShoppingList
import com.example.shopease.data.repository.ShoppingRepository
import kotlinx.coroutines.launch

class ShoppingListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ShoppingRepository
    val allLists: LiveData<List<ShoppingList>>

    init {
        val dao = AppDatabase.getDatabase(application).shoppingDao()
        repository = ShoppingRepository(dao)
        allLists = repository.allLists.asLiveData()
    }

    fun insertList(name: String) = viewModelScope.launch {
        val list = ShoppingList(name = name)
        repository.insertList(list)
    }

    fun updateList(list: ShoppingList) = viewModelScope.launch {
        repository.updateList(list)
    }

    fun deleteList(list: ShoppingList) = viewModelScope.launch {
        repository.deleteList(list)
    }

    fun toggleListCompletion(list: ShoppingList) = viewModelScope.launch {
        repository.updateList(list.copy(isCompleted = !list.isCompleted))
    }
}