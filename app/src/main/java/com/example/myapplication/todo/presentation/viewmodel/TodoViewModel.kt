package com.example.myapplication.todo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.todo.domain.model.TodoItem
import com.example.myapplication.todo.domain.usecase.AddTodoUseCase
import com.example.myapplication.todo.domain.usecase.DeleteTodoUseCase
import com.example.myapplication.todo.domain.usecase.GetTodosUseCase
import com.example.myapplication.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
) : ViewModel() {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    val todos: StateFlow<List<TodoItem>> = _todos
    private var newTodoIndex = 1

    init {
        viewModelScope.launch {
            val loaded = getTodosUseCase()
            _todos.value = loaded
            newTodoIndex = (loaded.maxOfOrNull { it.id } ?: 0) + 1
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
            _todos.value = _todos.value.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }

    fun addTodo() {
        viewModelScope.launch {
            val title = "Новая задача $newTodoIndex"
            val description = "Описание для задачи $newTodoIndex"
            val newItem = addTodoUseCase(title, description)
            _todos.value = listOf(newItem) + _todos.value
            newTodoIndex++
        }
    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch {
            deleteTodoUseCase(id)
            _todos.value = _todos.value.filterNot { it.id == id }
        }
    }
}
