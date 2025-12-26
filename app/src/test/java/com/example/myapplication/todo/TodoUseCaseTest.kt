package com.example.myapplication.todo

import com.example.myapplication.todo.domain.model.TodoItem
import com.example.myapplication.todo.domain.repository.TodoRepository
import com.example.myapplication.todo.domain.usecase.GetTodosUseCase
import com.example.myapplication.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TodoUseCaseTest {

    @Test
    fun getTodos_returnsThreeItems() = runBlocking {
        val repo = FakeTodoRepository(
            listOf(
                TodoItem(1, "A", "Desc A", false),
                TodoItem(2, "B", "Desc B", true),
                TodoItem(3, "C", "Desc C", false)
            )
        )
        val useCase = GetTodosUseCase(repo)

        val result = useCase()

        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runBlocking {
        val repo = FakeTodoRepository(
            listOf(
                TodoItem(1, "Task", "Desc", false)
            )
        )
        val useCase = ToggleTodoUseCase(repo)

        useCase(1)

        val updated = repo.getTodos().first()
        assertTrue(updated.isCompleted)
    }
}

private class FakeTodoRepository(
    initial: List<TodoItem>
) : TodoRepository {
    private val items = initial.toMutableList()

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            items[index] = items[index].copy(isCompleted = !items[index].isCompleted)
        }
    }

    override suspend fun addTodo(title: String, description: String): TodoItem {
        val nextId = (items.maxOfOrNull { it.id } ?: 0) + 1
        val newItem = TodoItem(nextId, title, description, false)
        items.add(0, newItem)
        return newItem
    }

    override suspend fun deleteTodo(id: Int) {
        items.removeAll { it.id == id }
    }
}
