package com.example.lab4.ui.categories

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lab4.R
import com.example.lab4.data.CityRepository
import com.example.lab4.databinding.FragmentCategoriesBinding
import com.example.lab4.ui.CategoryListAdapter

class CategoriesFragment : Fragment() {
    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = CategoryListAdapter { category ->
            findNavController().navigate(
                R.id.recommendationsFragment,
                Bundle().apply { putInt("categoryId", category.id) }
            )
        }
        binding.categoriesRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.categoriesRecycler.adapter = adapter
        adapter.submitList(CityRepository.getCategories())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
