package com.rashid.saleem.listapp.ui.todo

import com.rashid.saleem.listapp.data.models.TodoModel

sealed interface TodoListAction {

    data class UpdateTodo(val value: TodoModel): TodoListAction

}