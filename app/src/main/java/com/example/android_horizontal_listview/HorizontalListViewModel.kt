package com.example.android_horizontal_listview

import androidx.lifecycle.ViewModel
import com.example.android_horizontal_listview.data.Item
import com.example.android_horizontal_listview.data.ItemRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HorizontalListUiState(
    val items: List<Item> = emptyList(),
    val selectedId: Int? = null,
    val lastEvent: String = "",
)

class HorizontalListViewModel(
    repository: ItemRepository = ItemRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow(HorizontalListUiState(items = repository.items()))
    val uiState: StateFlow<HorizontalListUiState> = _uiState.asStateFlow()

    fun onItemSelected(item: Item) = _uiState.update {
        it.copy(selectedId = item.id, lastEvent = "selected: ${item.name.trim()}")
    }

    fun onItemClick(item: Item) = _uiState.update {
        it.copy(selectedId = item.id, lastEvent = "click: ${item.name.trim()}")
    }

    fun onItemLongClick(item: Item) = _uiState.update {
        it.copy(lastEvent = "long click: ${item.name.trim()}")
    }

    fun onScrolledToStart() = _uiState.update { it.copy(lastEvent = "scrolled to start") }
}
