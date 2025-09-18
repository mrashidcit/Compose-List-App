package com.rashid.saleem.listapp.ui.todo

import com.rashid.saleem.listapp.data.models.TodoModel

sealed interface TodoListAction {

    data class UpdateTodo(val value: TodoModel): TodoListAction
    data class DeleteTodo(val value: TodoModel): TodoListAction
    data class ItemOnLongClick(val value: TodoModel): TodoListAction
    data class ItemOnClick(val value: TodoModel): TodoListAction
    data object CancelOnClick: TodoListAction
    data object DeleteOnClick: TodoListAction

}