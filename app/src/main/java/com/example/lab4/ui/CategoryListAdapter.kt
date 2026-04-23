package com.example.lab4.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.data.RecommendationCategory
import com.example.lab4.databinding.ItemCategoryBinding

class CategoryListAdapter(
    private val onCategoryClick: (RecommendationCategory) -> Unit
) : ListAdapter<RecommendationCategory, CategoryListAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding, onCategoryClick)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CategoryViewHolder(
        private val binding: ItemCategoryBinding,
        private val onCategoryClick: (RecommendationCategory) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: RecommendationCategory) {
            binding.categoryIcon.setImageResource(category.iconRes)
            binding.categoryTitle.setText(category.titleRes)
            binding.categorySummary.setText(category.summaryRes)
            binding.root.setOnClickListener { onCategoryClick(category) }
        }
    }

    class CategoryDiffCallback : DiffUtil.ItemCallback<RecommendationCategory>() {
        override fun areItemsTheSame(oldItem: RecommendationCategory, newItem: RecommendationCategory): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: RecommendationCategory, newItem: RecommendationCategory): Boolean {
            return oldItem == newItem
        }
    }
}
