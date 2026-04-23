package com.example.lab4.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.lab4.data.Recommendation
import com.example.lab4.databinding.ItemRecommendationBinding

class RecommendationAdapter(
    private val onRecommendationClick: (Recommendation) -> Unit
) : ListAdapter<Recommendation, RecommendationAdapter.RecommendationViewHolder>(RecommendationDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecommendationViewHolder {
        val binding = ItemRecommendationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RecommendationViewHolder(binding, onRecommendationClick)
    }

    override fun onBindViewHolder(holder: RecommendationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class RecommendationViewHolder(
        private val binding: ItemRecommendationBinding,
        private val onRecommendationClick: (Recommendation) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(recommendation: Recommendation) {
            binding.recommendationIcon.setImageResource(recommendation.iconRes)
            binding.recommendationTitle.setText(recommendation.titleRes)
            binding.recommendationDescription.setText(recommendation.shortDescriptionRes)
            binding.root.setOnClickListener { onRecommendationClick(recommendation) }
        }
    }

    class RecommendationDiffCallback : DiffUtil.ItemCallback<Recommendation>() {
        override fun areItemsTheSame(oldItem: Recommendation, newItem: Recommendation): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Recommendation, newItem: Recommendation): Boolean {
            return oldItem == newItem
        }
    }
}
