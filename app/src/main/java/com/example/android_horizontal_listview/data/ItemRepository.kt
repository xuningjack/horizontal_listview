package com.example.android_horizontal_listview.data

data class Item(val id: Int, val name: String)

/** 数据源：与旧版 MainActivity.getData() 一致，生成 10 条 "hello i" 假数据。 */
class ItemRepository(private val count: Int = 10) {
    fun items(): List<Item> = List(count) { Item(id = it, name = "hello   $it") }
}
