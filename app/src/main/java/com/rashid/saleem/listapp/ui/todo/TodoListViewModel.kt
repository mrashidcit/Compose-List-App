package com.rashid.saleem.listapp.ui.todo

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.respository.TodoRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class TodoListViewModel: ViewModel() {

    private val repository: TodoRepository = TodoRepository()

    private val _todoList: SnapshotStateList<TodoModel> = mutableStateListOf()
    private val _events = MutableSharedFlow<TodoListEvent>()
    val events = _events.asSharedFlow()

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
            is TodoListAction.DeleteTodo -> deleteTodo(action.value)
        }
    }

    private fun deleteTodo(value: TodoModel) {
        repository.delete(value.id)

        _todoList.remove(value)
        showToast("Successfully Deleted")
    }

    private fun showToast(message: String) = viewModelScope.launch {
        _events.emit(TodoListEvent.ShowToast(message))
    }

    private fun updateTodo(value: TodoModel) {
        repository.update(value)

        val itemIndex = todoList.indexOfFirst { it.id == value.id }
        if (itemIndex == -1) return
        _todoList.set(itemIndex, value)

    }


}












