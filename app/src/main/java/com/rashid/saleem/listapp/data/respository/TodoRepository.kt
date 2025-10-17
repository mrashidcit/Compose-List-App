package com.rashid.saleem.listapp.data.respository

import com.rashid.saleem.listapp.data.models.TodoModel
import com.rashid.saleem.listapp.data.models.dummyTodoList

class TodoRepository {
    private val todoArrayList: ArrayList<TodoModel> = arrayListOf<TodoModel>().apply {
        addAll(dummyTodoList())

        sortByDescending { it.createdAt }
    }

    fun getItems(lastItemId: Int = -1, pageSize: Int = 10): List<TodoModel> {

        if (lastItemId == -1)
            return todoArrayList.subList(0, 10)

        val fromIndex = todoArrayList.indexOfFirst {
            it.id == lastItemId
        } + 1
        if (fromIndex > todoArrayList.lastIndex)
            return emptyList()

        var toIndex = fromIndex + pageSize
        if (toIndex > todoArrayList.lastIndex)
            toIndex = todoArrayList.lastIndex

        return todoArrayList.subList(fromIndex, toIndex)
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