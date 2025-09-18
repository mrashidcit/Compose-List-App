package com.rashid.saleem.listapp.ui.todo

sealed interface TodoListEvent {

    data class ShowToast(val message: String): TodoListEvent
}