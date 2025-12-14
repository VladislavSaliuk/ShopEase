package com.example.shopease.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_items")
data class ShoppingItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val listId: Int,
    val name: String,
    val quantity: Int = 1,
    val unit: String = "count",
    val price: Double = 0.0,
    val isPurchased: Boolean = false,
    val category: String = "Other",
    val notes: String = ""
)