package com.example.carcompare.ui.wishlist

import androidx.lifecycle.ViewModel
import com.example.carcompare.data.model.CarVariantItem
import com.example.carcompare.data.repository.CarRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class WishlistUiState(
    val wishlistCarIds: Set<Int> = setOf(1, 2, 3, 4), // Default 4 saved cars matching Screen 07
    val selectedForCompareIds: Set<Int> = setOf(1, 2), // Default 2 selected matching Screen 07
    val activeTab: String = "Wishlist",
    val sortOption: String = "Recent"
)

class WishlistViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(WishlistUiState())
    val uiState: StateFlow<WishlistUiState> = _uiState.asStateFlow()

    fun toggleWishlist(carId: Int) {
        _uiState.update { state ->
            val updated = state.wishlistCarIds.toMutableSet()
            if (updated.contains(carId)) {
                updated.remove(carId)
            } else {
                updated.add(carId)
            }
            state.copy(wishlistCarIds = updated)
        }
    }

    fun toggleSelectForCompare(carId: Int) {
        _uiState.update { state ->
            val updated = state.selectedForCompareIds.toMutableSet()
            if (updated.contains(carId)) {
                updated.remove(carId)
            } else {
                if (updated.size < 3) {
                    updated.add(carId)
                }
            }
            state.copy(selectedForCompareIds = updated)
        }
    }

    fun toggleSelectAll() {
        _uiState.update { state ->
            val allWishlistIds = state.wishlistCarIds
            val isAllSelected = state.selectedForCompareIds.size == allWishlistIds.size
            if (isAllSelected) {
                state.copy(selectedForCompareIds = emptySet())
            } else {
                state.copy(selectedForCompareIds = allWishlistIds.take(3).toSet())
            }
        }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedForCompareIds = emptySet()) }
    }

    fun removeFromWishlist(carId: Int) {
        _uiState.update { state ->
            state.copy(
                wishlistCarIds = state.wishlistCarIds - carId,
                selectedForCompareIds = state.selectedForCompareIds - carId
            )
        }
    }

    fun getWishlistCars(): List<CarVariantItem> {
        val ids = _uiState.value.wishlistCarIds
        return CarRepository.sampleCars.filter { ids.contains(it.id) }
    }
}
