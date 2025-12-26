package com.example.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.navigation.AppNavGraph
import com.example.myapplication.todo.data.repository.TodoRepositoryImpl
import com.example.myapplication.todo.domain.usecase.AddTodoUseCase
import com.example.myapplication.todo.domain.usecase.DeleteTodoUseCase
import com.example.myapplication.todo.domain.usecase.GetTodosUseCase
import com.example.myapplication.todo.domain.usecase.ToggleTodoUseCase
import com.example.myapplication.todo.presentation.viewmodel.TodoViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

private const val TAG = "MainActivityLifecycle"

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()

        val repository = TodoRepositoryImpl(this)
        val getTodosUseCase = GetTodosUseCase(repository)
        val toggleTodoUseCase = ToggleTodoUseCase(repository)
        val addTodoUseCase = AddTodoUseCase(repository)
        val deleteTodoUseCase = DeleteTodoUseCase(repository)

        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                val todoViewModel: TodoViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return TodoViewModel(
                                getTodosUseCase,
                                toggleTodoUseCase,
                                addTodoUseCase,
                                deleteTodoUseCase
                            ) as T
                        }
                    }
                )
                val windowSizeClass = calculateWindowSizeClass(this)
                AppNavGraph(
                    navController = navController,
                    todoViewModel = todoViewModel,
                    windowWidthSizeClass = windowSizeClass.widthSizeClass
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}
