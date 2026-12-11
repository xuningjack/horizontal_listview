package com.example.android_horizontal_listview.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.android_horizontal_listview.R
import com.example.android_horizontal_listview.data.Item

/**
 * 水平滑动列表（替代旧版自定义 HorizontalListView）。
 * 回调与旧版一一对应：onItemSelected / onItemClick / onItemLongClick / onScrolledToStart。
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HorizontalList(
    items: List<Item>,
    selectedId: Int?,
    onItemSelected: (Item) -> Unit,
    onItemClick: (Item) -> Unit,
    onItemLongClick: (Item) -> Unit,
    onScrolledToStart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    val currentOnStart by rememberUpdatedState(onScrolledToStart)

    // 从“非起点”滑回最左侧时触发一次回调
    LaunchedEffect(listState) {
        var wasAway = false
        snapshotFlow { listState.canScrollBackward }.collect { away ->
            if (wasAway && !away) currentOnStart()
            wasAway = away
        }
    }

    LazyRow(
        state = listState,
        modifier = modifier.testTag("horizontal_list"),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items, key = { it.id }) { item ->
            val selected = item.id == selectedId
            Column(
                modifier = Modifier
                    .combinedClickable(
                        onClick = {
                            onItemClick(item)
                            if (!selected) onItemSelected(item)
                        },
                        onLongClick = { onItemLongClick(item) },
                    )
                    .padding(horizontal = 8.dp, vertical = 12.dp)
                    .testTag("item_${item.id}"),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (selected) 3.dp else 1.dp,
                        color = if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline,
                    ),
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher),
                        contentDescription = item.name,
                        modifier = Modifier.size(70.dp).padding(1.dp),
                    )
                }
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }
    }
}
