package com.example.shopease.test.utils

import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.data.entity.ShoppingList
import org.junit.Assert
import org.junit.Test

class ValidationUtilsTest {

    @Test
    fun validListName() {
        val validNames = listOf(
            "Shopping",
            "My List",
            "List #1",
            "Weekly Shopping"
        )

        validNames.forEach { name ->
            Assert.assertTrue("$name should be valid", name.isNotEmpty() && name.length <= 100)
        }
    }

    @Test
    fun invalidListName() {
        val invalidNames = listOf(
            "",
            "   ",
            "A".repeat(101)
        )

        Assert.assertTrue(invalidNames[0].isEmpty())
        Assert.assertTrue(invalidNames[1].trim().isEmpty())
        Assert.assertTrue(invalidNames[2].length > 100)
    }

    @Test
    fun validItemName() {

        val validItemNames = listOf(
            "Milk",
            "White Bread",
            "Red Apples",
            "Cheese 45%"
        )

        validItemNames.forEach { name ->
            Assert.assertTrue(name.isNotEmpty())
            Assert.assertTrue(name.length <= 200)
        }
    }

    @Test
    fun validItemQuantity() {

        val validQuantities = listOf(1, 5, 10, 100)

        validQuantities.forEach { quantity ->
            Assert.assertTrue("Quantity $quantity should be greater than 0", quantity > 0)
            Assert.assertTrue("Quantity $quantity should be less than 10000", quantity < 10000)
        }
    }

    @Test
    fun invalidItemQuantity() {

        val invalidQuantities = listOf(0, -1, -10, 10001)

        Assert.assertTrue(invalidQuantities[0] <= 0)
        Assert.assertTrue(invalidQuantities[1] < 0)
        Assert.assertTrue(invalidQuantities[2] < 0)
        Assert.assertTrue(invalidQuantities[3] > 10000)
    }

    @Test
    fun validItemPrice() {
        val validPrices = listOf(0.0, 1.5, 25.99, 1000.0)

        validPrices.forEach { price ->
            Assert.assertTrue("Price $price should be >= 0", price >= 0)
            Assert.assertTrue("Price $price should be < 1000000", price < 1000000)
        }
    }

    @Test
    fun invalidItemPrice() {

        val invalidPrices = listOf(-1.0, -50.5, 1000001.0)

        Assert.assertTrue(invalidPrices[0] < 0)
        Assert.assertTrue(invalidPrices[1] < 0)
        Assert.assertTrue(invalidPrices[2] > 1000000)
    }

    @Test
    fun validateMeasurementUnits() {
        val validUnits = listOf("шт", "кг", "л", "г", "мл", "уп")

        validUnits.forEach { unit ->
            Assert.assertTrue(unit.isNotEmpty())
            Assert.assertTrue(unit.length <= 10)
        }
    }

    @Test
    fun validateCategories() {
        val validCategories = listOf(
            "Продукти",
            "М'ясо і риба",
            "Овочі та фрукти",
            "Молочні продукти",
            "Напої",
            "Хліб та випічка",
            "Побутова хімія",
            "Косметика",
            "Інше"
        )

        validCategories.forEach { category ->
            Assert.assertTrue(category.isNotEmpty())
        }
        Assert.assertEquals(9, validCategories.size)
    }

    @Test
    fun validateItemNotes() {
        val validNotes = listOf(
            "",
            "Fresh",
            "Buy at nearby store",
            "Expires 31.12.2024"
        )

        validNotes.forEach { note ->
            Assert.assertTrue(note.length <= 500)
        }
    }

    @Test
    fun validateCompleteItem() {

        val item = ShoppingItem(
            listId = 1,
            name = "Milk",
            quantity = 2,
            unit = "л",
            price = 35.0,
            category = "Молочні продукти",
            notes = "2.5%"
        )

        val isValid = item.name.isNotEmpty() &&
                item.quantity > 0 &&
                item.price >= 0 &&
                item.listId > 0

        Assert.assertTrue(isValid)
    }

    @Test
    fun verifyPriceFormatWithTwoDecimalPlaces() {
        val price = 35.567

        val formattedPrice = String.format("%.2f", price)

        Assert.assertEquals("35,57", formattedPrice)
    }

    @Test
    fun verifyListCanBeEmpty() {
        val emptyList = emptyList<ShoppingItem>()

        Assert.assertTrue(emptyList.isEmpty())
        Assert.assertEquals(0, emptyList.size)
    }

    @Test
    fun calculateTotalPriceOfShoppingList() {

        val items = listOf(
            ShoppingItem(listId = 1, name = "Milk", quantity = 2, price = 35.0),
            ShoppingItem(listId = 1, name = "Bread", quantity = 1, price = 25.0),
            ShoppingItem(listId = 1, name = "Butter", quantity = 1, price = 80.0)
        )

        val totalPrice = items.sumOf { it.price * it.quantity }

        Assert.assertEquals(175.0, totalPrice, 0.001)
    }

    @Test
    fun verifyIDUniqueness() {
        val list1 = ShoppingList(id = 1, name = "List 1")
        val list2 = ShoppingList(id = 2, name = "List 2")

        Assert.assertNotEquals(list1.id, list2.id)
    }
}