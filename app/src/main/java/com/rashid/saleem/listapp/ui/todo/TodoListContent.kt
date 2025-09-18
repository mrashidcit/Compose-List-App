package com.rashid.saleem.listapp.ui.todo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
    todoList: List<TodoModel>,
    onAction: (TodoListAction) -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {

        items(todoList) { todo ->
            ListItem(
                todo = todo,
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

@Composable
private fun ListItem(
    todo: TodoModel,
    onCheckedChange: (Boolean) -> Unit,
    deleteOnClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(
                vertical = 16.dp
            ) ,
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

    val todoList = remember {
        dummyTodoList().subList(0, 10)
    }

    ListAppTheme {
        Surface {
            TodoListContent(
                todoList = todoList,
                onAction = { }
            )
        }
    }
}


















