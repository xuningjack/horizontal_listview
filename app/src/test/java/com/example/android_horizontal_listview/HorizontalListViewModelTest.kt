package com.example.android_horizontal_listview

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HorizontalListViewModelTest {

    private val vm = HorizontalListViewModel()

    @Test
    fun initialState_has10Items_andNoSelection() {
        val s = vm.uiState.value
        assertEquals(10, s.items.size)
        assertNull(s.selectedId)
    }

    @Test
    fun click_selectsItem() {
        vm.onItemClick(vm.uiState.value.items[3])
        assertEquals(3, vm.uiState.value.selectedId)
        assertEquals("click: hello   3", vm.uiState.value.lastEvent)
    }

    @Test
    fun longClick_doesNotChangeSelection() {
        vm.onItemClick(vm.uiState.value.items[1])
        vm.onItemLongClick(vm.uiState.value.items[5])
        assertEquals(1, vm.uiState.value.selectedId)
    }
}
