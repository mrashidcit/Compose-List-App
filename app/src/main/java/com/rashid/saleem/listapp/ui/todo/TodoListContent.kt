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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rashid.saleem.listapp.R
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.models.dummyTodoList
import com.rashid.saleem.listapp.ui.theme.ListAppTheme

@Composable
fun TodoListContent(
    uiState: TodoListUiState,
    todoList: Map<String, List<TodoModel>>,
    onAction: (TodoListAction) -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        TodoLazyColumn(todoList, onAction)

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
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {

        todoList.forEach { key, value ->

            stickyHeader(
                key = key
            ) {
                Text(
                    text = key,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.Gray,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(16.dp)
                )
            }

            items(value) { todo ->
                ListItem(
                    todo = todo,
                    itemOnLongClick = {
                        onAction(TodoListAction.ItemOnLongClick(todo))
                    },
                    itemOnClick = {
                        onAction(TodoListAction.ItemOnClick(todo))
                    },
                    onCheckedChange = { value ->
                        val updatedTodo = todo.copy(
                            isCompleted = value
                        )

                        onAction(
                            TodoListAction.UpdateTodo(updatedTodo)
                        )
                    },
                    deleteOnClick = {
                        onAction(TodoListAction.DeleteTodo(todo))
                    }
                )
            }


        }



    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun ListItem(
    todo: TodoModel,
    itemOnLongClick: () -> Unit,
    itemOnClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    deleteOnClick: () -> Unit
) {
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
                text = todo.title,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = todo.description,
            )

            Icon(
                painter = painterResource(R.drawable.baseline_delete_24),
                contentDescription = null,
                modifier = Modifier.clickable(
                    onClick = deleteOnClick
                )
            )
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


















