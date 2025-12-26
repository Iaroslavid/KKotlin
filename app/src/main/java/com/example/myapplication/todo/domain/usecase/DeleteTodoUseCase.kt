package com.example.myapplication.todo.domain.usecase

import com.example.myapplication.todo.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) {
        repository.deleteTodo(id)
    }
}
