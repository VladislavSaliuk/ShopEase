package com.example.shopease.ui.dialog

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Window
import android.widget.ArrayAdapter
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.databinding.DialogAddItemBinding


class AddItemDialog(
    context: Context,
    private val listId: Int,
    private val existingItem: ShoppingItem? = null,
    private val onSave: (ShoppingItem) -> Unit
) : Dialog(context) {

    private lateinit var binding: DialogAddItemBinding

    private val categories = listOf(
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

    private val units = listOf("шт", "кг", "л", "г", "мл", "уп")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        binding = DialogAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()
        setupButtons()

        existingItem?.let { item ->
            binding.etItemName.setText(item.name)
            binding.etQuantity.setText(item.quantity.toString())
            binding.spinnerUnit.setSelection(units.indexOf(item.unit))
            binding.etPrice.setText(if (item.price > 0) item.price.toString() else "")
            binding.spinnerCategory.setSelection(categories.indexOf(item.category))
            binding.etNotes.setText(item.notes)
            binding.btnSave.text = "Зберегти"
        }
    }

    private fun setupSpinners() {
        val categoryAdapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, categories)
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = categoryAdapter

        val unitAdapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, units)
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerUnit.adapter = unitAdapter
    }

    private fun setupButtons() {
        binding.btnSave.setOnClickListener {
            val name = binding.etItemName.text.toString().trim()
            if (name.isEmpty()) {
                binding.etItemName.error = "Введіть назву товару"
                return@setOnClickListener
            }

            val quantity = binding.etQuantity.text.toString().toIntOrNull() ?: 1
            val unit = binding.spinnerUnit.selectedItem.toString()
            val priceText = binding.etPrice.text.toString()
            val price = if (priceText.isEmpty()) 0.0 else priceText.toDoubleOrNull() ?: 0.0
            val category = binding.spinnerCategory.selectedItem.toString()
            val notes = binding.etNotes.text.toString().trim()

            val item = if (existingItem != null) {
                existingItem.copy(
                    name = name,
                    quantity = quantity,
                    unit = unit,
                    price = price,
                    category = category,
                    notes = notes
                )
            } else {
                ShoppingItem(
                    listId = listId,
                    name = name,
                    quantity = quantity,
                    unit = unit,
                    price = price,
                    category = category,
                    notes = notes
                )
            }

            onSave(item)
            dismiss()
        }

        binding.btnCancel.setOnClickListener {
            dismiss()
        }
    }
}