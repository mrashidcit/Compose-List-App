package com.rashid.saleem.listapp.ui.todo

import com.rashid.saleem.listapp.data.models.TodoModel

sealed interface TodoListAction {

    data class UpdateTodo(val key: String, val value: TodoModel): TodoListAction
    data class DeleteIconOnClick(val key: String, val value: TodoModel): TodoListAction
    data class ItemOnLongClick(val key: String, val value: TodoModel): TodoListAction
    data class ItemOnClick(val key: String, val value: TodoModel): TodoListAction
    data class CollapseListGroup(val key: String): TodoListAction
    data class ExpandListGroup(val key: String): TodoListAction
    data class SearchOnValueChange(val value: String): TodoListAction
    data object CancelOnClick: TodoListAction
    data object DeleteOnClick: TodoListAction
    data object FetchNextPage: TodoListAction
    data object RefreshData: TodoListAction
    data object SearchIconOnClick: TodoListAction

}