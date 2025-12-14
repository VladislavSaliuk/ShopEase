package com.example.shopease.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.entity.ShoppingList
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingDao {

    @Query("SELECT * FROM shopping_lists ORDER BY createdAt DESC")
    fun getAllLists(): Flow<List<ShoppingList>>

    @Query("SELECT * FROM shopping_lists WHERE id = :listId")
    suspend fun getListById(listId: Int): ShoppingList?

    @Insert
    suspend fun insertList(list: ShoppingList): Long

    @Update
    suspend fun updateList(list: ShoppingList)

    @Delete
    suspend fun deleteList(list: ShoppingList)

    @Query("DELETE FROM shopping_items WHERE listId = :listId")
    suspend fun deleteItemsByListId(listId: Int)

    @Query("SELECT * FROM shopping_items WHERE listId = :listId ORDER BY isPurchased ASC, id DESC")
    fun getItemsForList(listId: Int): Flow<List<ShoppingItem>>

    @Query("SELECT * FROM shopping_items WHERE listId = :listId AND isPurchased = 0")
    fun getUnpurchasedItems(listId: Int): Flow<List<ShoppingItem>>

    @Query("SELECT COUNT(*) FROM shopping_items WHERE listId = :listId")
    suspend fun getItemCount(listId: Int): Int

    @Query("SELECT COUNT(*) FROM shopping_items WHERE listId = :listId AND isPurchased = 1")
    suspend fun getPurchasedItemCount(listId: Int): Int

    @Query("SELECT SUM(price * quantity) FROM shopping_items WHERE listId = :listId")
    suspend fun getTotalPrice(listId: Int): Double?

    @Insert
    suspend fun insertItem(item: ShoppingItem)

    @Update
    suspend fun updateItem(item: ShoppingItem)

    @Delete
    suspend fun deleteItem(item: ShoppingItem)

    @Query("UPDATE shopping_items SET isPurchased = :isPurchased WHERE id = :itemId")
    suspend fun updateItemPurchaseStatus(itemId: Int, isPurchased: Boolean)
}