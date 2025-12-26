package com.example.myapplication.pract36

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

private const val COUNT_KEY = "counter_value"

class CounterViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    private val _counter = mutableStateOf(savedStateHandle.get<Int>(COUNT_KEY) ?: 0)
    val counter: State<Int> = _counter

    fun incrementCounter() {
        val newValue = _counter.value + 1
        _counter.value = newValue
        savedStateHandle[COUNT_KEY] = newValue
    }
}
