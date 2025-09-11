package com.rashid.saleem.listapp.ui.todo

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TodoListScreen(
    viewModel: TodoListViewModel = viewModel()
) {

    val todoList = viewModel.todoList

    TodoListContent(
        todoList = todoList,
        onAction = viewModel::onAction
    )

}