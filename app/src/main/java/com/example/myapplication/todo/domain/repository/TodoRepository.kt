package com.example.myapplication.todo.domain.repository

import com.example.myapplication.todo.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
    suspend fun addTodo(title: String, description: String): TodoItem
    suspend fun deleteTodo(id: Int)
}
