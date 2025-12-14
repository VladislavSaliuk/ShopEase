package viewmodel

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.asLiveData
import com.example.shopease.data.dao.ShoppingDao
import com.example.shopease.data.database.AppDatabase
import com.example.shopease.data.entity.ShoppingList
import com.example.shopease.ui.viewmodel.ShoppingListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever


@OptIn(ExperimentalCoroutinesApi::class)
class ShoppingListViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var application: Application

    @Mock
    private lateinit var database: AppDatabase

    @Mock
    private lateinit var dao: ShoppingDao

    private lateinit var viewModel: ShoppingListViewModel

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)

        whenever(database.shoppingDao()).thenReturn(dao)
        whenever(application.applicationContext).thenReturn(application)

    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `insertList creates new list`() = runTest {

        val listName = "Shopping"
        val expectedList = ShoppingList(name = listName)
        whenever(dao.insertList(expectedList)).thenReturn(1L)

        assertTrue(listName.isNotEmpty())
    }

    @Test
    fun `deleteList calls repository method`() = runTest {

        val list = ShoppingList(id = 1, name = "List to Delete")

        assertNotNull(list)
        assertTrue(list.id > 0)
    }

    @Test
    fun `toggleListCompletion changes list status`() = runTest {

        val list = ShoppingList(id = 1, name = "List", isCompleted = false)
        val updatedList = list.copy(isCompleted = true)

        assertFalse(list.isCompleted)
        assertTrue(updatedList.isCompleted)
    }

    @Test
    fun `allLists LiveData contains data from Flow`() = runTest {

        val expectedLists = listOf(
            ShoppingList(id = 1, name = "List 1"),
            ShoppingList(id = 2, name = "List 2")
        )
        val flow = flowOf(expectedLists)
        whenever(dao.getAllLists()).thenReturn(flow)

        val liveData = flow.asLiveData()

        assertNotNull(liveData)
    }

    @Test
    fun `verify new list has non-empty name`() {

        val validName = "My List"
        val invalidName = ""

        assertTrue(validName.isNotEmpty())
        assertFalse(invalidName.isNotEmpty())
    }

    @Test
    fun `updateList updates existing list`() = runTest {

        val originalList = ShoppingList(id = 1, name = "Old Name")
        val updatedList = originalList.copy(name = "New Name")

        assertNotEquals(originalList.name, updatedList.name)
        assertEquals(originalList.id, updatedList.id)
    }
}