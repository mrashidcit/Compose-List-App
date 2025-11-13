package com.rashid.saleem.listapp.ui.todo

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.respository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter
import java.util.Comparator

class TodoListViewModel: ViewModel() {

    private val tag = "TodoListViewModel"

    private val repository: TodoRepository = TodoRepository()

    private val _uiState = MutableStateFlow(TodoListUiState())
    val uiState = _uiState.asStateFlow()
    private val _collapsedTodoHashMap: HashMap<String, MutableList<TodoModel>> = hashMapOf()
    private val _todoHashMap: SnapshotStateMap<String, SnapshotStateList<TodoModel>> = mutableStateMapOf()
    private val _events = MutableSharedFlow<TodoListEvent>()
    val events = _events.asSharedFlow()

    val todoMap: Map<String, List<TodoModel>>
        get() = _todoHashMap.toSortedMap(Comparator.reverseOrder())


    init {

        fetchTodos()
    }

    @SuppressLint("NewApi")
    private fun fetchTodos(
        lastItemId: Int = -1,
        searchQuery: String = uiState.value.searchQuery,
        shouldShowFullScreenLoader: Boolean = true,
    ) = viewModelScope.launch(Dispatchers.IO) {
        Log.d(tag, "fetchTodos: searchQuery = $searchQuery")

        if (shouldShowFullScreenLoader) showLoader()


        if (lastItemId == -1) {
            _todoHashMap.clear()
            _collapsedTodoHashMap.clear()
        }

        delay(1000L)

        val items = repository
            .getItems(
                lastItemId = lastItemId,
                searchQuery = searchQuery
            )
            .map {

                val isoDateFormatter = DateTimeFormatter.ISO_LOCAL_DATE

                it.copy(
                    presentableCreatedAt = it.createdAt.format(isoDateFormatter),
                    title = if (searchQuery.isEmpty()) {
                        it.title
                    } else {
                        val regex = Regex(searchQuery, RegexOption.IGNORE_CASE)
                        regex.replace(it.title) { matchResult ->
                            "<b>${matchResult.value}</b>"
                        }
                    },
                    description = if (searchQuery.isEmpty()) {
                        it.description
                    }else {
                        val regex = Regex(searchQuery, RegexOption.IGNORE_CASE)
                        regex.replace(it.description) { matchResult ->
                            "<b>${matchResult.value}</b>"
                        }
                    }
                )
            }
            .sortedByDescending { it.createdAt }
            .groupBy { it.presentableCreatedAt }
            .mapValues { (_, value) ->
                mutableStateListOf<TodoModel>().apply {
                    addAll(value)
                }
            }

        items.forEach { (key, stateList) ->

            val existingStateList = _todoHashMap.get(key)
            if (existingStateList != null) {
                existingStateList.addAll(stateList)
            } else {
                _todoHashMap.put(key, stateList)
            }

        }

        if (shouldShowFullScreenLoader) hideLoader()
        hidePullToRefreshLoader()

        Log.d(tag, "fetchTodos: END")
    }

    private fun showLoader() {
        _uiState.update {
            it.copy(
                showLoader = true
            )
        }
    }

    private fun hideLoader() {
        _uiState.update {
            it.copy(
                showLoader = false
            )
        }
    }



    fun onAction(action: TodoListAction) {
        when(action) {
            is TodoListAction.UpdateTodo -> updateTodo(action.key, action.value)
            is TodoListAction.DeleteIconOnClick -> deleteIconOnClick(action.key, action.value)
            is TodoListAction.ItemOnClick -> itemOnClick(action.key, action.value)
            is TodoListAction.ItemOnLongClick -> itemOnLongClick(action.key, action.value)
            TodoListAction.CancelOnClick -> cancelOnClick()
            TodoListAction.DeleteOnClick -> deleteOnClick()
            is TodoListAction.CollapseListGroup -> collapseListGroup(action.key)
            is TodoListAction.ExpandListGroup -> expandListGroup(action.key)
            TodoListAction.FetchNextPage -> fetchNextPage()
            TodoListAction.RefreshData -> refreshData()
            TodoListAction.SearchIconOnClick -> fetchTodos(
                searchQuery = uiState.value.searchQuery
            )
            is TodoListAction.SearchOnValueChange -> searchOnValueChange(action.value)
        }
    }

    private var _searchQueryJob: Job? = null

    private fun searchOnValueChange(value: String) {
        _uiState.update {
            it.copy(
                searchQuery = value
            )
        }

        _searchQueryJob?.cancel()
        _searchQueryJob = null
        _searchQueryJob = viewModelScope.launch {

            delay(2000L)

            fetchTodos()
        }


    }

    private fun refreshData() {

        showPullToRefreshLoader()

        fetchTodos(
            shouldShowFullScreenLoader = false
        )
    }

    private fun showPullToRefreshLoader() {
        _uiState.update {
            it.copy(
                showPullToRefreshLoader = true
            )
        }
    }

    private fun hidePullToRefreshLoader() {
        _uiState.update {
            it.copy(
                showPullToRefreshLoader = false
            )
        }
    }

    private fun fetchNextPage() {
        val key = todoMap.keys.lastOrNull() ?: return
        val stateList = todoMap.get(key) ?: return
        val lastItem = stateList.last()
        Log.d(tag, "fetchNextPage: lastItem = $lastItem")
        
        fetchTodos(lastItem.id)
    }

    private fun expandListGroup(key: String) {
        val items = _collapsedTodoHashMap.get(key) ?: mutableListOf()
        _todoHashMap.get(key)?.let { stateList ->
            stateList.addAll(items)
        }

        _collapsedTodoHashMap.remove(key)
    }

    private fun collapseListGroup(key: String) {
        val items = mutableListOf<TodoModel>()
        _todoHashMap.get(key)?.let { stateList ->

            items.addAll(stateList)
            stateList.clear()
        }

        _collapsedTodoHashMap.put(key, items)
    }

    private fun cancelOnClick() {

        _todoHashMap.forEach { (key, items) ->
            val selectedItems = items.filter { it.isSelected }

            selectedItems.forEachIndexed { index, todo ->
                val itemIndex = items.indexOf(todo)
                val updatedTodo = todo.copy(
                    isSelected = false
                )
                items.set(itemIndex, updatedTodo)
            }
        }
        _uiState.update {
            it.copy(
                isSelectionModeEnabled = false
            )
        }
    }

    private fun deleteOnClick() {

        _todoHashMap.forEach { (key, items) ->

            val selectedItems = items.filter { it.isSelected }

            repository.delete(selectedItems)

            items.removeIf { it.isSelected }
        }


        _uiState.update {
            it.copy(
                isSelectionModeEnabled = false
            )
        }
        showToast("Items Successfully Deleted")
    }

    private fun itemOnClick(key: String, value: TodoModel) {

        if (!uiState.value.isSelectionModeEnabled) return

        val items = _todoHashMap.get(key) ?: return

        val itemIndex = items.indexOf(value)
        if (itemIndex == -1) return
        val updatedValue = value.copy(
            isSelected = !value.isSelected
        )
        items.set(itemIndex, updatedValue)
    }

    private fun itemOnLongClick(key: String, value: TodoModel) {

        val items = _todoHashMap.get(key) ?: return

        val itemIndex = items.indexOf(value)
        if (itemIndex == -1) return
        val updatedValue = value.copy(
            isSelected = true
        )
        items.set(itemIndex, updatedValue)
        _uiState.update {
            it.copy(
                isSelectionModeEnabled = true
            )
        }
    }

    private fun deleteIconOnClick(key: String, value: TodoModel) {

        repository.delete(value.id)

        val items = _todoHashMap.get(key) ?: return

        items.remove(value)
        showToast("Successfully Deleted")
    }

    private fun showToast(message: String) = viewModelScope.launch {
        _events.emit(TodoListEvent.ShowToast(message))
    }

    private fun updateTodo(key: String, value: TodoModel) {

        repository.update(value)

        val items = _todoHashMap.get(key) ?: return

        val itemIndex = items.indexOfFirst { it.id == value.id }
        if (itemIndex == -1) return
        items.set(itemIndex, value)

    }


}












