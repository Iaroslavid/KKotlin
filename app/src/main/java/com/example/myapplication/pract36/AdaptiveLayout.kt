package com.example.myapplication.pract36

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Pract36AdaptiveLayout(windowWidthSizeClass: WindowWidthSizeClass) {
    CounterScreen(modifier = Modifier.fillMaxSize())
}
