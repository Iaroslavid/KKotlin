package com.example.myapplication.todo

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myapplication.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private fun openTodoList() {
        composeRule.onNodeWithText("Список задач").performClick()
        composeRule.onNodeWithTag("home_screen").assertIsDisplayed()
    }

    @Test
    fun todosFromJsonAreDisplayed() {
        openTodoList()
        composeRule.onNodeWithText("Сверстать экран").assertIsDisplayed()
        composeRule.onNodeWithText("Проверить навигацию").assertIsDisplayed()
        composeRule.onNodeWithText("Собрать отчет").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesStatus() {
        openTodoList()
        composeRule.onNodeWithTag("checkbox_1").assertIsOff()
        composeRule.onNodeWithTag("checkbox_1").performClick()
        composeRule.onNodeWithTag("checkbox_1").assertIsOn()
    }

    @Test
    fun navigationListToDetailAndBack() {
        openTodoList()
        composeRule.onNodeWithTag("todo_item_1").performClick()
        composeRule.onNodeWithTag("detail_screen").assertIsDisplayed()
        composeRule.onNodeWithTag("back_button").performClick()
        composeRule.onNodeWithTag("home_screen").assertIsDisplayed()
    }
}
