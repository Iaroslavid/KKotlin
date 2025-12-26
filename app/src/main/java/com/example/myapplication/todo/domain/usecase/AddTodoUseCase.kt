package com.example.myapplication.todo.domain.usecase

import com.example.myapplication.todo.domain.model.TodoItem
import com.example.myapplication.todo.domain.repository.TodoRepository

class AddTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(title: String, description: String): TodoItem {
        return repository.addTodo(title, description)
    }
}
