package com.example.lab4.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lab4.data.CityRepository
import com.example.lab4.databinding.FragmentRecommendationDetailBinding

class RecommendationDetailFragment : Fragment() {
    private var _binding: FragmentRecommendationDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecommendationDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val categoryId = requireArguments().getInt("categoryId")
        val recommendationId = requireArguments().getInt("recommendationId")
        val category = CityRepository.getCategory(categoryId)
        val recommendation = CityRepository.getRecommendation(categoryId, recommendationId)

        requireActivity().title = getString(recommendation.titleRes)
        binding.detailIcon.setImageResource(recommendation.iconRes)
        binding.detailCategory.setText(category.titleRes)
        binding.detailTitle.setText(recommendation.titleRes)
        binding.detailDescription.setText(recommendation.detailsRes)
        binding.detailAddress.setText(recommendation.addressRes)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
