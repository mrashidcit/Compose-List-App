package com.rashid.saleem.listapp.ui.todo

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.pulltorefresh.PullToRefreshContainer
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rashid.saleem.listapp.R
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.ui.theme.ListAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListContent(
    uiState: TodoListUiState,
    todoList: Map<String, List<TodoModel>>,
    onAction: (TodoListAction) -> Unit
) {

    val pullToRefreshState = rememberPullToRefreshState()

    LaunchedEffect(pullToRefreshState.isRefreshing) {

        if (pullToRefreshState.isRefreshing) {
            onAction(TodoListAction.RefreshData)
        }
    }

    LaunchedEffect(uiState.showPullToRefreshLoader) {

        if (!uiState.showPullToRefreshLoader) {
            pullToRefreshState.endRefresh()
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(pullToRefreshState.nestedScrollConnection)
    ) {

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            TextField(
                value = uiState.searchQuery,
                onValueChange = {
                    onAction(TodoListAction.SearchOnValueChange(it))
                },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onAction(TodoListAction.SearchIconOnClick)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    }
                }
            )

            TodoLazyColumn(todoList, onAction)
        }



        PullToRefreshContainer(
            state = pullToRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        if (uiState.isSelectionModeEnabled) {
            ButtonsContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
                    .align(Alignment.BottomCenter),
                cancelOnClick = {
                    onAction(TodoListAction.CancelOnClick)
                },
                deleteOnClick = {
                    onAction(TodoListAction.DeleteOnClick)
                }
            )
        }

        if (uiState.showLoader) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color.White.copy(0.2f)
                    )
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }



    }


}

@Composable
private fun ButtonsContainer(
    modifier: Modifier = Modifier,
    cancelOnClick: () -> Unit,
    deleteOnClick: () -> Unit,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Button(
            onClick = cancelOnClick,
            modifier = Modifier.weight(1f)
        ) {
            Text("Cancel")
        }
        Button(
            onClick = deleteOnClick,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors().copy(
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError
            )
        ) {
            Text("Delete")
        }

    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TodoLazyColumn(
    todoList: Map<String, List<TodoModel>>,
    onAction: (TodoListAction) -> Unit
) {

    val listState = rememberLazyListState()

    LaunchedEffect(listState.canScrollForward) {

        if (!listState.canScrollForward) {
            onAction(TodoListAction.FetchNextPage)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {

        todoList.forEach { key, values ->

            stickyHeader(
                key = key
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.Gray,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(16.dp)
                ) {
                    Text(
                        text = key,
                        modifier = Modifier
                            .weight(1f)
                    )

                    Icon(
                        imageVector = if (values.isEmpty())
                            Icons.Default.KeyboardArrowDown
                        else
                            Icons.Default.KeyboardArrowUp,
                        contentDescription = null,
                        modifier = Modifier
                            .clickable {
                                val newAction = if (values.isEmpty())
                                    TodoListAction.ExpandListGroup(key)
                                else
                                    TodoListAction.CollapseListGroup(key)

                                onAction(newAction)
                            }
                    )



                }
            }

            items(values) { todo ->
                ListItem(
                    todo = todo,
                    itemOnLongClick = {
                        onAction(TodoListAction.ItemOnLongClick(key, todo))
                    },
                    itemOnClick = {
                        onAction(TodoListAction.ItemOnClick(key, todo))
                    },
                    onCheckedChange = { value ->
                        val updatedTodo = todo.copy(
                            isCompleted = value
                        )

                        onAction(
                            TodoListAction.UpdateTodo(key, updatedTodo)
                        )
                    },
                    deleteOnClick = {
                        onAction(TodoListAction.DeleteIconOnClick(key, todo))
                    }
                )
            }


        }


    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun ListItem(
    todo: TodoModel,
    itemOnLongClick: () -> Unit,
    itemOnClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    deleteOnClick: () -> Unit
) {

    /**
    val swipeState = rememberSwipeToDismissBoxState(
        confirmValueChange = {

            it == SwipeToDismissBoxValue.EndToStart
        }
    )
    */

    val density = LocalDensity.current
    val positionalThreshold = SwipeToDismissBoxDefaults.positionalThreshold
    val swipeState = remember(todo.id) {
        SwipeToDismissBoxState(
            initialValue = SwipeToDismissBoxValue.Settled,
            density = density,
            confirmValueChange = {

                it == SwipeToDismissBoxValue.EndToStart
            },
            positionalThreshold = positionalThreshold
        )
    }


    LaunchedEffect(swipeState.currentValue) {
        when (swipeState.currentValue) {
            SwipeToDismissBoxValue.StartToEnd -> Unit
            SwipeToDismissBoxValue.EndToStart -> deleteOnClick()
            SwipeToDismissBoxValue.Settled -> Unit
        }
    }

    SwipeToDismissBox(
        state = swipeState,
        backgroundContent = {
            when (swipeState.dismissDirection) {
                SwipeToDismissBoxValue.StartToEnd -> Unit
                SwipeToDismissBoxValue.EndToStart -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                color = Color.Red,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = null,
                            modifier = Modifier.align(Alignment.CenterEnd),
                            tint = Color.White
                        )
                    }
                }
                SwipeToDismissBoxValue.Settled -> Unit
            }
        }
    ) {
        ListItemContent(
            todo = todo,
            itemOnLongClick = itemOnLongClick,
            itemOnClick = itemOnClick,
            deleteOnClick = deleteOnClick,
            onCheckedChange = onCheckedChange
        )
    }



}

@Composable
@OptIn(ExperimentalFoundationApi::class)
private fun ListItemContent(
    todo: TodoModel,
    itemOnLongClick: () -> Unit,
    itemOnClick: () -> Unit,
    deleteOnClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit
) {
    var expandIconVisibility by remember {
        mutableStateOf(false)
    }
    var isExpanded by remember {
        mutableStateOf(false)
    }


    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (todo.isSelected)
                    Color.Gray.copy(0.5f)
                else
                    MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp)
            )
            .combinedClickable(
                onLongClick = itemOnLongClick,
                onClick = itemOnClick
            )
            .padding(
                vertical = 16.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {
            Text(
                text = AnnotatedString.fromHtml(todo.title),
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = AnnotatedString.fromHtml(todo.description),
                maxLines = if (isExpanded) Int.MAX_VALUE else 2,
                overflow = TextOverflow.Ellipsis,
                onTextLayout = { textLayoutResult ->
                    expandIconVisibility = textLayoutResult.hasVisualOverflow
                }
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_delete_24),
                    contentDescription = null,
                    modifier = Modifier.clickable(
                        onClick = deleteOnClick
                    )
                )

                if (expandIconVisibility || isExpanded) {
                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = if (isExpanded)
                                Icons.Default.KeyboardArrowUp
                            else
                                Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .clickable(
                                    onClick = {
                                        isExpanded = !isExpanded
                                    }
                                )
                        )
                    }
                }


            }
        }

        Checkbox(
            checked = todo.isCompleted,
            onCheckedChange = onCheckedChange
        )
    }
}

@Preview
@Composable
private fun TodoListContentPreview() {

    val uiState = remember {
        TodoListUiState()
    }
    val todoList = remember {
        hashMapOf<String, List<TodoModel>>()
    }

    ListAppTheme {
        Surface {
            TodoListContent(
                uiState = uiState,
                todoList = todoList,
                onAction = { }
            )
        }
    }
}


















