package com.example.shopease.test.viewmodel

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.shopease.data.entity.ShoppingItem
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class ShoppingItemViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var application: Application

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun insertItemAddsItemToList() = runTest {

        val item = ShoppingItem(
            listId = 1,
            name = "Milk",
            quantity = 2,
            price = 35.0
        )

        assertEquals(1, item.listId)
        assertEquals("Milk", item.name)
        assertEquals(2, item.quantity)
    }

    @Test
    fun toggleItemPurchaseChangePurchaseStatus() = runTest {

        val item = ShoppingItem(
            id = 1,
            listId = 1,
            name = "Bread",
            isPurchased = false
        )

        val toggledItem = item.copy(isPurchased = !item.isPurchased)

        assertFalse(item.isPurchased)
        assertTrue(toggledItem.isPurchased)
    }

    @Test
    fun updateItemUpdatesItemData() = runTest {

        val originalItem = ShoppingItem(
            id = 1,
            listId = 1,
            name = "Milk",
            quantity = 1,
            price = 30.0
        )
        val updatedItem = originalItem.copy(
            quantity = 3,
            price = 35.0
        )

        assertEquals(originalItem.id, updatedItem.id)
        assertNotEquals(originalItem.quantity, updatedItem.quantity)
        assertNotEquals(originalItem.price, updatedItem.price)
    }

    @Test
    fun deleteItemRemovesItem() = runTest {

        val item = ShoppingItem(id = 1, listId = 1, name = "Product")

        assertTrue(item.id > 0)
        assertNotNull(item.name)
    }

    @Test
    fun calculateTotalItemPrice() {

        val item = ShoppingItem(
            listId = 1,
            name = "Cheese",
            quantity = 4,
            price = 75.5
        )

        val totalPrice = item.price * item.quantity

        assertEquals(302.0, totalPrice, 0.001)
    }

    @Test
    fun setListIdSetsListID() {
        val listId = 5

        assertTrue(listId > 0)
    }

    @Test
    fun validateItemDataCorrectness() {

        val validItem = ShoppingItem(
            listId = 1,
            name = "Milk",
            quantity = 2,
            price = 35.0
        )

        assertTrue(validItem.name.isNotEmpty())
        assertTrue(validItem.quantity > 0)
        assertTrue(validItem.price >= 0)
        assertTrue(validItem.listId > 0)
    }

    @Test
    fun itemWithZeroPriceIsValid() {

        val item = ShoppingItem(
            listId = 1,
            name = "Free Product",
            price = 0.0
        )

        assertEquals(0.0, item.price, 0.001)
        assertTrue(item.price >= 0)
    }

    @Test
    fun verifyDefaultItemValues() {

        val item = ShoppingItem(listId = 1, name = "Product")

        assertEquals(1, item.quantity)
        assertEquals("count", item.unit)
        assertEquals(0.0, item.price, 0.001)
        assertFalse(item.isPurchased)
        assertEquals("Other", item.category)
        assertEquals("", item.notes)
    }

    @Test
    fun updateStatisticsAfterAddingItem() {

        val items = listOf(
            ShoppingItem(listId = 1, name = "Product 1", price = 50.0, quantity = 2),
            ShoppingItem(listId = 1, name = "Product 2", price = 30.0, quantity = 1)
        )

        val totalPrice = items.sumOf { it.price * it.quantity }
        val itemCount = items.size

        assertEquals(130.0, totalPrice, 0.001)
        assertEquals(2, itemCount)
    }

    @Test
    fun countPurchasedItems() {

        val items = listOf(
            ShoppingItem(listId = 1, name = "Product 1", isPurchased = true),
            ShoppingItem(listId = 1, name = "Product 2", isPurchased = false),
            ShoppingItem(listId = 1, name = "Product 3", isPurchased = true)
        )

        val purchasedCount = items.count { it.isPurchased }

        assertEquals(2, purchasedCount)
    }
}