package com.example.aplikasito_dolist.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.aplikasito_dolist.model.TodoItem

class TodoViewModel : ViewModel() {

    private var nextId = 1
    val todoList = mutableStateListOf<TodoItem>()

    fun addTodo(title: String, description: String = "") {
        if (title.isBlank()) return
        todoList.add(
            TodoItem(id = nextId++, title = title.trim(), description = description.trim())
        )
    }

    fun deleteTodo(id: Int) {
        todoList.removeAll { it.id == id }
    }

    fun markAsCompleted(id: Int) {
        val index = todoList.indexOfFirst { it.id == id }
        if (index != -1) {
            todoList[index] = todoList[index].copy(isCompleted = true)
        }
    }

    fun getTodoById(id: Int): TodoItem? = todoList.find { it.id == id }
}