package com.rashid.saleem.listapp.ui.todo

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.respository.TodoRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class TodoListViewModel: ViewModel() {

    private val repository: TodoRepository = TodoRepository()

    private val _uiState = MutableStateFlow(TodoListUiState())
    val uiState = _uiState.asStateFlow()
    private val _todoList: HashMap<String, List<TodoModel>> = hashMapOf()
    private val _events = MutableSharedFlow<TodoListEvent>()
    val events = _events.asSharedFlow()

    val todoList: Map<String, List<TodoModel>>
        get() = _todoList


    init {

        val items = repository
            .getItems()
            .map {

                val isoDateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

                it.copy(
                    presentableCreatedAt = it.createdAt.format(isoDateFormatter)
                )
            }
            .sortedByDescending { it.createdAt }
            .groupBy { it.presentableCreatedAt }

        _todoList.putAll(items)
    }

    fun onAction(action: TodoListAction) {
        when(action) {
            is TodoListAction.UpdateTodo -> updateTodo(action.value)
            is TodoListAction.DeleteTodo -> deleteTodo(action.value)
            is TodoListAction.ItemOnClick -> itemOnClick(action.value)
            is TodoListAction.ItemOnLongClick -> itemOnLongClick(action.value)
            TodoListAction.CancelOnClick -> cancelOnClick()
            TodoListAction.DeleteOnClick -> deleteOnClick()
        }
    }

    private fun cancelOnClick() {
        /**
        val selectedItems = _todoList.filter { it.isSelected }

        selectedItems.forEachIndexed { index, todo ->
            val itemIndex = _todoList.indexOf(todo)
            val updatedTodo = todo.copy(
                isSelected = false
            )
            _todoList.set(itemIndex, updatedTodo)
        }

        _uiState.update {
            it.copy(
                isSelectionModeEnabled = false
            )
        }
        */
    }

    private fun deleteOnClick() {
        /**
        val selectedItems = _todoList.filter { it.isSelected }

        repository.delete(selectedItems)

        _todoList.removeIf { it.isSelected }
        _uiState.update {
            it.copy(
                isSelectionModeEnabled = false
            )
        }
        showToast("Items Successfully Deleted")
        */
    }

    private fun itemOnClick(value: TodoModel) {
        /**
        if (!uiState.value.isSelectionModeEnabled) return

        val itemIndex = _todoList.indexOf(value)
        if (itemIndex == -1) return
        val updatedValue = value.copy(
            isSelected = !value.isSelected
        )
        _todoList.set(itemIndex, updatedValue)
        */
    }

    private fun itemOnLongClick(value: TodoModel) {
        /**
        val itemIndex = _todoList.indexOf(value)
        if (itemIndex == -1) return
        val updatedValue = value.copy(
            isSelected = true
        )
        _todoList.set(itemIndex, updatedValue)
        _uiState.update {
            it.copy(
                isSelectionModeEnabled = true
            )
        }
        */
    }

    private fun deleteTodo(value: TodoModel) {
        /**
        repository.delete(value.id)

        _todoList.remove(value)
        showToast("Successfully Deleted")
        */
    }

    private fun showToast(message: String) = viewModelScope.launch {
        _events.emit(TodoListEvent.ShowToast(message))
    }

    private fun updateTodo(value: TodoModel) {
        /**
        repository.update(value)

        val itemIndex = todoList.indexOfFirst { it.id == value.id }
        if (itemIndex == -1) return
        _todoList.set(itemIndex, value)
        */
    }


}












