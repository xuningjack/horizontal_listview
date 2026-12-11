package com.example.android_horizontal_listview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.android_horizontal_listview.ui.HorizontalList
import com.example.android_horizontal_listview.ui.theme.HorizontalListViewTheme

class MainActivity : ComponentActivity() {

    private val viewModel: HorizontalListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HorizontalListViewTheme {
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                Scaffold(modifier = Modifier.fillMaxSize()) { inner ->
                    Box(
                        modifier = Modifier.fillMaxSize().padding(inner),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            HorizontalList(
                                items = state.items,
                                selectedId = state.selectedId,
                                onItemSelected = viewModel::onItemSelected,
                                onItemClick = viewModel::onItemClick,
                                onItemLongClick = viewModel::onItemLongClick,
                                onScrolledToStart = viewModel::onScrolledToStart,
                                modifier = Modifier.fillMaxWidth().height(140.dp),
                            )
                            Text(
                                text = state.lastEvent.ifEmpty { "Swipe, tap or long-press an item" },
                                style = MaterialTheme.typography.bodyLarge,
                            )
                        }
                    }
                }
            }
        }
    }
}
