package com.example.myapplication.todo.domain.usecase

import com.example.myapplication.todo.domain.model.TodoItem
import com.example.myapplication.todo.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}
