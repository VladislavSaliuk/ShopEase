package data.repository

import com.example.shopease.data.dao.ShoppingDao
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.entity.ShoppingList
import com.example.shopease.data.repository.ShoppingRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNotNull
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class ShoppingRepositoryTest {

    @Mock
    private lateinit var dao: ShoppingDao

    private lateinit var repository: ShoppingRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = ShoppingRepository(dao)
    }

    @Test
    fun `insertList calls DAO method`() = runTest {

        val list = ShoppingList(name = "New List")
        val expectedId = 5L
        whenever(dao.insertList(list)).thenReturn(expectedId)

        val resultId = repository.insertList(list)

        verify(dao).insertList(list)
        assertEquals(expectedId, resultId)
    }

    @Test
    fun `deleteList removes list and its items`() = runTest {

        val list = ShoppingList(id = 1, name = "List to Delete")

        repository.deleteList(list)

        verify(dao).deleteItemsByListId(list.id)
        verify(dao).deleteList(list)
    }

    @Test
    fun `getItemsForList returns items for specific list`() = runTest {

        val listId = 1
        val expectedItems = listOf(
            ShoppingItem(id = 1, listId = listId, name = "Milk"),
            ShoppingItem(id = 2, listId = listId, name = "Bread")
        )
        whenever(dao.getItemsForList(listId)).thenReturn(flowOf(expectedItems))

        val result = repository.getItemsForList(listId).first()

        assertEquals(expectedItems, result)
        assertEquals(2, result.size)
        assertTrue(result.all { it.listId == listId })
    }

    @Test
    fun `insertItem adds item through DAO`() = runTest {
        val item = ShoppingItem(listId = 1, name = "Cheese", price = 45.0)

        repository.insertItem(item)

        verify(dao).insertItem(item)
    }

    @Test
    fun `updateItem updates item through DAO`() = runTest {
        val item = ShoppingItem(id = 1, listId = 1, name = "Milk", isPurchased = true)

        repository.updateItem(item)

        verify(dao).updateItem(item)
    }

    @Test
    fun `deleteItem removes item through DAO`() = runTest {
        val item = ShoppingItem(id = 1, listId = 1, name = "Item to Delete")

        repository.deleteItem(item)
        verify(dao).deleteItem(item)
    }

    @Test
    fun `getTotalPrice returns total sum`() = runTest {

        val listId = 1
        val expectedTotal = 150.5
        whenever(dao.getTotalPrice(listId)).thenReturn(expectedTotal)

        val result = repository.getTotalPrice(listId)

        assertEquals(expectedTotal, result, 0.001)
    }

    @Test
    fun `getTotalPrice returns 0 when result is null`() = runTest {

        val listId = 1
        whenever(dao.getTotalPrice(listId)).thenReturn(null)

        val result = repository.getTotalPrice(listId)

        assertEquals(0.0, result, 0.001)
    }

    @Test
    fun `getItemCount returns number of items`() = runTest {

        val listId = 1
        val expectedCount = 5
        whenever(dao.getItemCount(listId)).thenReturn(expectedCount)

        val result = repository.getItemCount(listId)

        assertEquals(expectedCount, result)
    }

    @Test
    fun `getPurchasedItemCount returns number of purchased items`() = runTest {

        val listId = 1
        val expectedCount = 3
        whenever(dao.getPurchasedItemCount(listId)).thenReturn(expectedCount)

        val result = repository.getPurchasedItemCount(listId)

        assertEquals(expectedCount, result)
    }

    @Test
    fun `updateItemPurchaseStatus changes purchase status`() = runTest {

        val itemId = 1
        val isPurchased = true

        repository.updateItemPurchaseStatus(itemId, isPurchased)

        verify(dao).updateItemPurchaseStatus(itemId, isPurchased)
    }

    @Test
    fun `getListById returns list by ID`() = runTest {

        val listId = 1
        val expectedList = ShoppingList(id = listId, name = "My List")
        whenever(dao.getListById(listId)).thenReturn(expectedList)

        val result = repository.getListById(listId)

        assertEquals(expectedList, result)
        assertNotNull(result)
    }

    @Test
    fun `getListById returns null when list not found`() = runTest {

        val listId = 999
        whenever(dao.getListById(listId)).thenReturn(null)

        val result = repository.getListById(listId)

        assertNull(result)
    }
}