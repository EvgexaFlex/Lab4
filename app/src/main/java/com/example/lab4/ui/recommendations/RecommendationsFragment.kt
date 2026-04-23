package com.example.lab4.ui.recommendations

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lab4.R
import com.example.lab4.data.CityRepository
import com.example.lab4.databinding.FragmentRecommendationsBinding
import com.example.lab4.ui.RecommendationAdapter

class RecommendationsFragment : Fragment() {
    private var _binding: FragmentRecommendationsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecommendationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val categoryId = requireArguments().getInt("categoryId")
        val category = CityRepository.getCategory(categoryId)
        requireActivity().title = getString(category.titleRes)
        binding.categoryTitle.setText(category.titleRes)
        binding.categoryDescription.setText(category.summaryRes)

        val adapter = RecommendationAdapter { recommendation ->
            findNavController().navigate(
                R.id.recommendationDetailFragment,
                Bundle().apply {
                    putInt("categoryId", recommendation.categoryId)
                    putInt("recommendationId", recommendation.id)
                }
            )
        }

        binding.recommendationsRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recommendationsRecycler.adapter = adapter
        adapter.submitList(CityRepository.getRecommendationsForCategory(categoryId))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
