package com.example.shopease.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shopease.data.entity.ShoppingList
import com.example.shopease.databinding.ActivityMainBinding
import com.example.shopease.ui.adapter.ShoppingListAdapter
import com.example.shopease.ui.viewmodel.ShoppingListViewModel


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ShoppingListViewModel by viewModels()
    private lateinit var adapter: ShoppingListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupFab()
        observeData()
    }

    private fun setupRecyclerView() {
        adapter = ShoppingListAdapter(
            onItemClick = { list ->
                val intent = Intent(this, ItemsActivity::class.java)
                intent.putExtra("LIST_ID", list.id)
                intent.putExtra("LIST_NAME", list.name)
                startActivity(intent)
            },
            onDeleteClick = { list ->
                showDeleteConfirmation(list)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddList.setOnClickListener {
            showAddListDialog()
        }
    }

    private fun observeData() {
        viewModel.allLists.observe(this) { lists ->
            adapter.submitList(lists)

            if (lists.isEmpty()) {
                binding.emptyView.visibility = android.view.View.VISIBLE
                binding.recyclerView.visibility = android.view.View.GONE
            } else {
                binding.emptyView.visibility = android.view.View.GONE
                binding.recyclerView.visibility = android.view.View.VISIBLE
            }
        }
    }

    private fun showAddListDialog() {
        val input = EditText(this)
        input.hint = "Назва списку"
        input.setPadding(50, 20, 50, 20)

        AlertDialog.Builder(this)
            .setTitle("Новий список покупок")
            .setView(input)
            .setPositiveButton("Створити") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewModel.insertList(name)
                }
            }
            .setNegativeButton("Скасувати", null)
            .show()
    }

    private fun showDeleteConfirmation(list: ShoppingList) {
        AlertDialog.Builder(this)
            .setTitle("Видалити список?")
            .setMessage("Це також видалить всі товари в списку")
            .setPositiveButton("Видалити") { _, _ ->
                viewModel.deleteList(list)
            }
            .setNegativeButton("Скасувати", null)
            .show()
    }
}