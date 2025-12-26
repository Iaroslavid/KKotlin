package com.example.myapplication.todo.data.repository

import android.content.Context
import com.example.myapplication.todo.data.local.TodoJsonDataSource
import com.example.myapplication.todo.data.model.TodoItemDto
import com.example.myapplication.todo.domain.model.TodoItem
import com.example.myapplication.todo.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(context: Context) : TodoRepository {
    private val dataSource = TodoJsonDataSource(context)
    private val mutex = Mutex()

    private var todos: MutableList<TodoItem> = dataSource.getTodos().map { it.toDomain() }.toMutableList()

    override suspend fun getTodos(): List<TodoItem> = todos.toList()

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            val index = todos.indexOfFirst { it.id == id }
            if (index != -1) {
                todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
            }
        }
    }

    override suspend fun addTodo(title: String, description: String): TodoItem {
        return mutex.withLock {
            val nextId = (todos.maxOfOrNull { it.id } ?: 0) + 1
            val newItem = TodoItem(
                id = nextId,
                title = title,
                description = description,
                isCompleted = false
            )
            todos.add(0, newItem)
            newItem
        }
    }

    override suspend fun deleteTodo(id: Int) {
        mutex.withLock {
            todos.removeAll { it.id == id }
        }
    }

    private fun TodoItemDto.toDomain() = TodoItem(id, title, description, isCompleted)
}
