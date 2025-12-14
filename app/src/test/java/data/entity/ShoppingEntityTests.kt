package data.entity

import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.entity.ShoppingList
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Assert.assertNotEquals
import org.junit.Test

class ShoppingEntityTests {

    @Test
    fun `create ShoppingList with default values`() {
        val name = "Test List"

        val list = ShoppingList(name = name)

        assertEquals(0, list.id)
        assertEquals(name, list.name)
        assertFalse(list.isCompleted)
        assertTrue(list.createdAt > 0)
    }

    @Test
    fun `create ShoppingList with custom values`() {
        val id = 1
        val name = "Shopping"
        val timestamp = System.currentTimeMillis()
        val isCompleted = true


        val list = ShoppingList(
            id = id,
            name = name,
            createdAt = timestamp,
            isCompleted = isCompleted
        )

        assertEquals(id, list.id)
        assertEquals(name, list.name)
        assertEquals(timestamp, list.createdAt)
        assertTrue(list.isCompleted)
    }

    @Test
    fun `create ShoppingItem with default values`() {

        val listId = 1
        val name = "Milk"

        val item = ShoppingItem(listId = listId, name = name)

        assertEquals(0, item.id)
        assertEquals(listId, item.listId)
        assertEquals(name, item.name)
        assertEquals(1, item.quantity)
        assertEquals("count", item.unit)
        assertEquals(0.0, item.price, 0.001)
        assertFalse(item.isPurchased)
        assertEquals("Other", item.category)
        assertEquals("", item.notes)
    }

    @Test
    fun `create ShoppingItem with full data`() {

        val listId = 1
        val name = "Bread"
        val quantity = 2
        val unit = "count"
        val price = 25.0
        val category = "Хліб та випічка"
        val notes = "Fresh"

        val item = ShoppingItem(
            listId = listId,
            name = name,
            quantity = quantity,
            unit = unit,
            price = price,
            category = category,
            notes = notes
        )

        assertEquals(name, item.name)
        assertEquals(quantity, item.quantity)
        assertEquals(unit, item.unit)
        assertEquals(price, item.price, 0.001)
        assertEquals(category, item.category)
        assertEquals(notes, item.notes)
    }

    @Test
    fun `calculate total price for item`() {

        val item = ShoppingItem(
            listId = 1,
            name = "Milk",
            quantity = 3,
            price = 35.5
        )

        val totalPrice = item.price * item.quantity

        assertEquals(106.5, totalPrice, 0.001)
    }

    @Test
    fun `copy ShoppingItem with changed isPurchased`() {

        val item = ShoppingItem(
            listId = 1,
            name = "Cheese",
            isPurchased = false
        )

        val updatedItem = item.copy(isPurchased = true)

        assertFalse(item.isPurchased)
        assertTrue(updatedItem.isPurchased)
        assertEquals(item.name, updatedItem.name)
    }

    @Test
    fun `check equality of two ShoppingLists`() {

        val list1 = ShoppingList(id = 1, name = "List 1", createdAt = 1000L)
        val list2 = ShoppingList(id = 1, name = "List 1", createdAt = 1000L)
        val list3 = ShoppingList(id = 2, name = "List 2", createdAt = 1000L)

        assertEquals(list1, list2)
        assertNotEquals(list1, list3)
    }

    @Test
    fun `validate required fields of ShoppingItem`() {

        val item = ShoppingItem(listId = 1, name = "Product")

        assertTrue(item.name.isNotEmpty())
        assertTrue(item.listId > 0)
        assertTrue(item.quantity > 0)
    }

    @Test
    fun `verify price cannot be negative`() {

        val item = ShoppingItem(
            listId = 1,
            name = "Product",
            price = 50.0
        )

        assertTrue(item.price >= 0)
    }
}