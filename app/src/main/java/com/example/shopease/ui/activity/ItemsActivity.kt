package com.example.shopease.ui.activity

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.databinding.ActivityItemsBinding
import com.example.shopease.ui.adapter.ShoppingItemAdapter
import com.example.shopease.ui.dialog.AddItemDialog
import com.example.shopease.ui.viewmodel.ShoppingItemViewModel
import kotlinx.coroutines.launch

class ItemsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityItemsBinding
    private val viewModel: ShoppingItemViewModel by viewModels()
    private lateinit var adapter: ShoppingItemAdapter
    private var listId: Int = -1
    private var listName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityItemsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        listId = intent.getIntExtra("LIST_ID", -1)
        listName = intent.getStringExtra("LIST_NAME") ?: "Список покупок"

        if (listId == -1) {
            finish()
            return
        }

        setupToolbar()
        setupRecyclerView()
        setupFab()
        observeData()

        viewModel.setListId(listId)
    }

    private fun setupToolbar() {
        supportActionBar?.title = listName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    private fun setupRecyclerView() {
        adapter = ShoppingItemAdapter(
            onCheckClick = { item ->
                viewModel.toggleItemPurchase(item)
            },
            onDeleteClick = { item ->
                viewModel.deleteItem(item)
            },
            onEditClick = { item ->
                showEditItemDialog(item)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddItem.setOnClickListener {
            showAddItemDialog()
        }
    }

    private fun observeData() {
        viewModel.items.observe(this) { items ->
            adapter.submitList(items)

            if (items.isEmpty()) {
                binding.emptyView.visibility = android.view.View.VISIBLE
                binding.recyclerView.visibility = android.view.View.GONE
                binding.statsCard.visibility = android.view.View.GONE
            } else {
                binding.emptyView.visibility = android.view.View.GONE
                binding.recyclerView.visibility = android.view.View.VISIBLE
                binding.statsCard.visibility = android.view.View.VISIBLE
            }
        }

        lifecycleScope.launch {
            viewModel.totalPrice.collect { total ->
                binding.tvTotalPrice.text = String.format("%.2f ₴", total)
            }
        }

        lifecycleScope.launch {
            viewModel.itemCount.collect { count ->
                binding.tvItemCount.text = "$count товарів"
            }
        }

        lifecycleScope.launch {
            viewModel.purchasedCount.collect { count ->
                binding.tvPurchasedCount.text = "Куплено: $count"
            }
        }
    }

    private fun showAddItemDialog() {
        val dialog = AddItemDialog(this, listId) { item ->
            viewModel.insertItem(item)
        }
        dialog.show()
    }

    private fun showEditItemDialog(item: ShoppingItem) {
        val dialog = AddItemDialog(this, listId, item) { updatedItem ->
            viewModel.updateItem(updatedItem)
        }
        dialog.show()
    }
}