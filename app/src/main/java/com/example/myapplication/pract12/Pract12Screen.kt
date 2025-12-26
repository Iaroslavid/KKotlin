package com.example.myapplication.pract12

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.R

@Composable
fun Pract12Screen(modifier: Modifier = Modifier) {
    val items = remember {
        listOf(
            ListItem(
                id = 1,
                title = "Маяк маршрута",
                description = "Ориентир для навигации и подсказок.",
                imageResId = R.drawable.ic_lighthouse
            ),
            ListItem(
                id = 2,
                title = "Песчаные тропы",
                description = "Маршруты и метки для исследования.",
                imageResId = R.drawable.ic_dunes
            ),
            ListItem(
                id = 3,
                title = "Лесной журнал",
                description = "Записи наблюдений и заметки по лесу.",
                imageResId = R.drawable.ic_forest
            ),
            ListItem(
                id = 4,
                title = "Горный отчет",
                description = "Сводки и результаты по маршруту.",
                imageResId = R.drawable.ic_mountain_lake
            ),
            ListItem(
                id = 5,
                title = "Волна связи",
                description = "Синхронизация и передача данных.",
                imageResId = R.drawable.ic_surf
            ),
            ListItem(
                id = 6,
                title = "Городская лента",
                description = "События и активность на карте.",
                imageResId = R.drawable.ic_city_lights
            ),
            ListItem(
                id = 7,
                title = "Карточный архив",
                description = "Каталог карточек и метаданных.",
                imageResId = R.drawable.ic_cards
            ),
            ListItem(
                id = 8,
                title = "Путь проекта",
                description = "Этапы и контрольные точки.",
                imageResId = R.drawable.ic_path
            ),
            ListItem(
                id = 9,
                title = "Список задач",
                description = "Очередь дел и отметки статуса.",
                imageResId = R.drawable.ic_tasks
            ),
            ListItem(
                id = 10,
                title = "Орбитальные заметки",
                description = "Идеи и быстрые напоминания.",
                imageResId = R.drawable.ic_orbit
            )
        )
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(20.dp)
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Лента карточек",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Список демонстрирует работу LazyColumn и карточек.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(items) { item ->
                ListItemCard(item = item)
            }
        }
    }
}

@Composable
private fun ListItemCard(item: ListItem, modifier: Modifier = Modifier) {
    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "№ ${item.id}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Image(
                painter = painterResource(id = item.imageResId),
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
        }
    }
}
