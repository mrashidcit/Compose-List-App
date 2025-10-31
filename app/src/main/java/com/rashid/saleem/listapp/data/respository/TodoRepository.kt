package com.rashid.saleem.listapp.data.respository

import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.models.dummyTodoList

class TodoRepository {
    private val todoArrayList: ArrayList<TodoModel> = arrayListOf<TodoModel>().apply {
        addAll(dummyTodoList())

        sortByDescending { it.createdAt }
    }

    fun getItems(
        lastItemId: Int = -1,
        pageSize: Int = 10,
        searchQuery: String = "",
    ): List<TodoModel> {

        val tempTodoArrayList = if (searchQuery.isNotEmpty()) {
            todoArrayList.filter { todo ->
                todo.title.contains(searchQuery, true) ||
                        todo.description.contains(searchQuery, true)
            }
        } else {
            todoArrayList
        }



        if (lastItemId == -1) {
            return if (tempTodoArrayList.size < pageSize)
                tempTodoArrayList
            else
                tempTodoArrayList.subList(0, pageSize)
        }

        val fromIndex = tempTodoArrayList.indexOfFirst {
            it.id == lastItemId
        } + 1
        if (fromIndex > tempTodoArrayList.lastIndex)
            return emptyList()

        var toIndex = fromIndex + pageSize
        if (toIndex > tempTodoArrayList.lastIndex)
            toIndex = tempTodoArrayList.lastIndex

        return tempTodoArrayList.subList(fromIndex, toIndex)
    }

    fun insert(value: TodoModel) {
        val id = todoArrayList.size + 1
        val updateValue = value.copy(
            id = id
        )
        todoArrayList.add(updateValue)
    }

    fun update(value: TodoModel) {
        val itemIndex = todoArrayList.indexOfFirst { it.id == value.id }
        if (itemIndex == -1) return
        todoArrayList[itemIndex] = value
    }



    fun delete(id: Int) {
        val itemIndex = todoArrayList.indexOfFirst { it.id == id }
        if (itemIndex == -1) return
        todoArrayList.removeAt(itemIndex)
    }

    fun delete(items: List<TodoModel>) {
        items.forEachIndexed { index, todo ->
            todoArrayList.removeIf { it.id == todo.id }
        }

    }



}