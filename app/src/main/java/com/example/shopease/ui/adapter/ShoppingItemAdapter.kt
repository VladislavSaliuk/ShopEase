package com.example.shopease.ui.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.shopease.data.entity.ShoppingItem
import com.example.shopease.databinding.ItemShoppingItemBinding

class ShoppingItemAdapter(
    private val onCheckClick: (ShoppingItem) -> Unit,
    private val onDeleteClick: (ShoppingItem) -> Unit,
    private val onEditClick: (ShoppingItem) -> Unit
) : ListAdapter<ShoppingItem, ShoppingItemAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemShoppingItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(
        private val binding: ItemShoppingItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ShoppingItem) {
            binding.cbPurchased.isChecked = item.isPurchased
            binding.tvItemName.text = item.name
            binding.tvQuantity.text = "${item.quantity} ${item.unit}"

            if (item.price > 0) {
                binding.tvPrice.text = String.format("%.2f ₴", item.price * item.quantity)
                binding.tvPrice.visibility = android.view.View.VISIBLE
            } else {
                binding.tvPrice.visibility = android.view.View.GONE
            }

            if (item.notes.isNotEmpty()) {
                binding.tvNotes.text = item.notes
                binding.tvNotes.visibility = android.view.View.VISIBLE
            } else {
                binding.tvNotes.visibility = android.view.View.GONE
            }

            binding.tvCategory.text = item.category

            if (item.isPurchased) {
                binding.tvItemName.paintFlags = binding.tvItemName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                binding.tvItemName.alpha = 0.5f
                binding.tvQuantity.alpha = 0.5f
                binding.tvPrice.alpha = 0.5f
            } else {
                binding.tvItemName.paintFlags = binding.tvItemName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                binding.tvItemName.alpha = 1.0f
                binding.tvQuantity.alpha = 1.0f
                binding.tvPrice.alpha = 1.0f
            }

            binding.cbPurchased.setOnClickListener {
                onCheckClick(item)
            }

            binding.btnDelete.setOnClickListener {
                onDeleteClick(item)
            }

            binding.root.setOnClickListener {
                onEditClick(item)
            }
        }
    }

    private class DiffCallback : DiffUtil.ItemCallback<ShoppingItem>() {
        override fun areItemsTheSame(oldItem: ShoppingItem, newItem: ShoppingItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ShoppingItem, newItem: ShoppingItem): Boolean {
            return oldItem == newItem
        }
    }
}