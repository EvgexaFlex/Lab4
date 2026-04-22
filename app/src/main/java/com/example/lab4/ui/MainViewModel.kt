package com.example.lab4.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.lab4.R

class MainViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    fun setSelectedBottomItem(destinationId: Int) {
        savedStateHandle[KEY_BOTTOM_DESTINATION] = destinationId
    }

    fun selectedBottomItem(): Int {
        return savedStateHandle[KEY_BOTTOM_DESTINATION] ?: R.id.homeFragment
    }

    fun setDrawerOpen(isOpen: Boolean) {
        savedStateHandle[KEY_DRAWER_OPEN] = isOpen
    }

    fun isDrawerOpen(): Boolean {
        return savedStateHandle[KEY_DRAWER_OPEN] ?: false
    }

    private companion object {
        const val KEY_BOTTOM_DESTINATION = "bottom_destination"
        const val KEY_DRAWER_OPEN = "drawer_open"
    }
}
