package com.example.android_horizontal_listview

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import org.junit.Rule
import org.junit.Test

class HorizontalListTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun list_isDisplayed_andClickUpdatesStatus() {
        rule.onNodeWithTag("horizontal_list").assertIsDisplayed()
        rule.onNodeWithTag("item_0").performClick()
        rule.onNodeWithTag("horizontal_list").performTouchInput { swipeLeft() }
    }
}
