package com.rashid.saleem.listapp.ui.todo

import androidx.lifecycle.ViewModel
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.respository.TodoRepository

class TodoListViewModel: ViewModel() {

    private val repository: TodoRepository = TodoRepository()

    var todoList: List<TodoModel> = listOf()
        private set

    init {

        todoList = repository.getItems()
    }



}