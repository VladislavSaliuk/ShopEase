package com.example.shopease.data.repository

import com.example.shopease.data.dao.ShoppingDao
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.entity.ShoppingList
import kotlinx.coroutines.flow.Flow

class ShoppingRepository(private val dao: ShoppingDao) {

    val allLists: Flow<List<ShoppingList>> = dao.getAllLists()

    suspend fun getListById(listId: Int): ShoppingList? {
        return dao.getListById(listId)
    }

    suspend fun insertList(list: ShoppingList): Long {
        return dao.insertList(list)
    }

    suspend fun updateList(list: ShoppingList) {
        dao.updateList(list)
    }

    suspend fun deleteList(list: ShoppingList) {
        dao.deleteItemsByListId(list.id)
        dao.deleteList(list)
    }


    fun getItemsForList(listId: Int): Flow<List<ShoppingItem>> {
        return dao.getItemsForList(listId)
    }

    fun getUnpurchasedItems(listId: Int): Flow<List<ShoppingItem>> {
        return dao.getUnpurchasedItems(listId)
    }

    suspend fun getItemCount(listId: Int): Int {
        return dao.getItemCount(listId)
    }

    suspend fun getPurchasedItemCount(listId: Int): Int {
        return dao.getPurchasedItemCount(listId)
    }

    suspend fun getTotalPrice(listId: Int): Double {
        return dao.getTotalPrice(listId) ?: 0.0
    }

    suspend fun insertItem(item: ShoppingItem) {
        dao.insertItem(item)
    }

    suspend fun updateItem(item: ShoppingItem) {
        dao.updateItem(item)
    }

    suspend fun deleteItem(item: ShoppingItem) {
        dao.deleteItem(item)
    }

    suspend fun updateItemPurchaseStatus(itemId: Int, isPurchased: Boolean) {
        dao.updateItemPurchaseStatus(itemId, isPurchased)
    }
}