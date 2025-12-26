package com.example.myapplication.navigation

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.home.HomeScreen
import com.example.myapplication.pract12.Pract12Screen
import com.example.myapplication.pract36.Pract36AdaptiveLayout
import com.example.myapplication.todo.navigation.TodoNavGraph
import com.example.myapplication.todo.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    todoViewModel: TodoViewModel,
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable(Routes.PRACT12) {
            Pract12Screen()
        }
        composable(Routes.PRACT36) {
            Pract36AdaptiveLayout(windowWidthSizeClass)
        }
        composable(Routes.TODO) {
            val todos by todoViewModel.todos.collectAsStateWithLifecycle()
            val todoNavController = rememberNavController()
            TodoNavGraph(
                navController = todoNavController,
                viewModel = todoViewModel,
                todos = todos
            )
        }
    }
}
