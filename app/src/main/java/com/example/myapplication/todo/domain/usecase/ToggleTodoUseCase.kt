package com.example.myapplication.todo.domain.usecase

import com.example.myapplication.todo.domain.repository.TodoRepository

class ToggleTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}
