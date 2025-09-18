package com.rashid.saleem.listapp.ui.todo

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun TodoListScreen(
    viewModel: TodoListViewModel = viewModel()
) {

    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val todoList = viewModel.todoList

    LaunchedEffect(true) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is TodoListEvent.ShowToast -> Toast
                    .makeText(context, event.message, Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    TodoListContent(
        uiState = uiState,
        todoList = todoList,
        onAction = viewModel::onAction
    )

}