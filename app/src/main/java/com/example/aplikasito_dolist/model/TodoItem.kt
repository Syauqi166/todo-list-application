package com.example.aplikasito_dolist.model

data class TodoItem(
    val id: Int,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false
)