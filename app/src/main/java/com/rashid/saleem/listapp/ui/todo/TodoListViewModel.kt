package com.rashid.saleem.listapp.ui.todo

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.respository.TodoRepository

class TodoListViewModel: ViewModel() {

    private val repository: TodoRepository = TodoRepository()

    private val _todoList: SnapshotStateList<TodoModel> = mutableStateListOf()

    val todoList: List<TodoModel>
        get() = _todoList


    init {

        _todoList.addAll(
            repository.getItems()
        )
    }

    fun onAction(action: TodoListAction) {
        when(action) {
            is TodoListAction.UpdateTodo -> updateTodo(action.value)
        }
    }

    private fun updateTodo(value: TodoModel) {
        repository.update(value)

        val itemIndex = todoList.indexOfFirst { it.id == value.id }
        if (itemIndex == -1) return
        _todoList.set(itemIndex, value)

    }


}












