package com.example.lab4.ui.settings

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lab4.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val preferences = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        binding.transportSwitch.isChecked = preferences.getBoolean(KEY_TRANSPORT_TIPS, true)
        binding.compactCardsSwitch.isChecked = preferences.getBoolean(KEY_COMPACT_CARDS, false)

        binding.transportSwitch.setOnCheckedChangeListener { _, isChecked ->
            preferences.edit().putBoolean(KEY_TRANSPORT_TIPS, isChecked).apply()
        }
        binding.compactCardsSwitch.setOnCheckedChangeListener { _, isChecked ->
            preferences.edit().putBoolean(KEY_COMPACT_CARDS, isChecked).apply()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private companion object {
        const val PREFS_NAME = "samara_city_preferences"
        const val KEY_TRANSPORT_TIPS = "transport_tips"
        const val KEY_COMPACT_CARDS = "compact_cards"
    }
}
