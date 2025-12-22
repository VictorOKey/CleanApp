package com.example.cleanapp.main

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cleanapp.main.vm.MainState
import com.example.cleanapp.ui.theme.CleanAppTheme
import com.example.domain.entity.ListElementEntity

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.width

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight

// MainScreen теперь "глупый" - не знает о ViewModel
@Composable
fun MainScreen(
    state: MainState,
    playerState: com.example.cleanapp.main.vm.PlayerState, // Данные из Плеера
    onPlayPauseClick: (String) -> Unit, // Клик по кнопке Play
    onElementClick: (String) -> Unit,
    onToggleLike: (String) -> Unit // Клик по кнопке Лайк
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (state) {
            is MainState.Content -> ContentState(
                list = state.list,
                selectedCatId = playerState.selectedCatId,
                isPlaying = playerState.isPlaying,
                onPlayPauseClick = onPlayPauseClick,
                onElementClick = onElementClick,
                onToggleLike = onToggleLike
            )
            is MainState.Error -> ErrorState(message = state.message)
            MainState.Loading -> LoadingState()
        }
    }
}

@Composable
fun LoadingState() {
    CircularProgressIndicator()
}

@Composable
fun ErrorState(message: String) {
    Text(text = message, color = Color.Red)
}

// ContentState получает лямбду onElementClick
@Composable
fun ContentState(
    list: List<ListElementEntity>,
    selectedCatId: String?,
    isPlaying: Boolean,
    onPlayPauseClick: (String) -> Unit,
    onElementClick: (String) -> Unit,
    onToggleLike: (String) -> Unit
) {
    val isNewYear = true // Просто включаем новогоднюю тему

    Column(modifier = Modifier.fillMaxSize()) {
        // НОВОГОДНЯЯ ШАПКА
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = if (isNewYear) {
                            listOf(
                                Color(0xFF2E8B57), // Зеленый
                                Color(0xFFD32F2F), // Красный
                                Color(0xFFFFD700)  // Золотой
                            )
                        } else {
                            listOf(
                                Color(0xFFFFA500),
                                Color(0xFF800080)
                            )
                        }
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Текст с новогодними эмодзи
                Text(
                    text = if (isNewYear) "🎄 Cat Gallery" else "Cat Gallery",
                    style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                // Ваше лого
                Image(
                    painter = painterResource(id = com.example.cleanapp.R.drawable.my_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(70.dp)
                )
            }
        }

        // Счетчик до Нового Года (опционально)
        if (isNewYear) {
            NewYearCountdown()
        }

        // СЕТКА С КОТИКАМИ
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                top = 16.dp,
                bottom = 16.dp,
                start = 16.dp,
                end = 16.dp
            )
        ) {
            itemsIndexed(list) { index, element ->
                val isSelected = (element.id == selectedCatId)
                val showPauseIcon = isSelected && isPlaying

                ElementRow(
                    element = element,
                    showPauseIcon = showPauseIcon,
                    isSelected = isSelected,
                    onPlayClick = { onPlayPauseClick(element.id) },
                    onItemClick = { onElementClick(element.id) },
                    onToggleLike = { onToggleLike(element.id) },
                    modifier = Modifier.fillMaxWidth(),
                    isNewYear = isNewYear // Передаем новогодний флаг
                )
            }
        }
    }
}

// Новогодний счетчик
@Composable
fun NewYearCountdown() {
    val daysUntilNewYear = calculateDaysUntilNewYear()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(
                color = Color(0x40FFD700), // Золотой с прозрачностью
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🎅 До Нового Года: ",
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
                color = Color.White
            )

            Text(
                text = "$daysUntilNewYear дней",
                style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

fun calculateDaysUntilNewYear(): Int {
    // Простая заглушка - всегда показываем 10 дней
    // Если хотите реальный счетчик, раскомментируйте код ниже
    return 10

    /*
    val today = LocalDate.now()
    val newYear = LocalDate.of(today.year + 1, 1, 1)
    return ChronoUnit.DAYS.between(today, newYear).toInt()
    */
}

@Composable
fun ElementRow(
    element: ListElementEntity,
    showPauseIcon: Boolean,
    isSelected: Boolean,
    onPlayClick: () -> Unit,
    onItemClick: () -> Unit,
    onToggleLike: () -> Unit,
    modifier: Modifier = Modifier,
    isNewYear: Boolean = false // Новый параметр
) {
    val cornerRadius = 12.dp
    val cardElevation = if (isSelected) 8.dp else 4.dp
    val borderWidth = if (isSelected) 2.dp else 0.dp
    val borderColor = if (isNewYear && isSelected) Color.Yellow else Color.White.copy(alpha = 0.8f)

    Card(
        modifier = modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .then(
                if (isSelected) {
                    Modifier.border(
                        width = borderWidth,
                        color = borderColor,
                        shape = RoundedCornerShape(cornerRadius)
                    )
                } else Modifier
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = cardElevation),
        shape = RoundedCornerShape(cornerRadius),
        onClick = onItemClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(cornerRadius))
        ) {
            // Изображение котика на весь фон
            AsyncImage(
                model = element.image,
                contentDescription = "Album Art",
                modifier = Modifier.fillMaxSize(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                placeholder = androidx.compose.ui.res.painterResource(
                    id = com.example.cleanapp.R.drawable.ic_launcher_foreground
                ),
                error = androidx.compose.ui.res.painterResource(
                    id = com.example.cleanapp.R.drawable.ic_launcher_foreground
                )
            )

            // Градиент (новогодний или обычный)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = if (isNewYear) {
                                listOf(
                                    Color.Transparent,
                                    Color(0x80000000),
                                    Color(0xCC1B5E20) // Новогодний зеленый
                                )
                            } else {
                                listOf(
                                    Color.Black.copy(alpha = 0.3f),
                                    Color.Black.copy(alpha = 0.6f),
                                    Color.Black.copy(alpha = 0.8f)
                                )
                            },
                            startY = 0f
                        )
                    )
            )
            // Кнопка Play/Pause
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.IconButton(
                    onClick = onPlayClick,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = if (isNewYear && isSelected) {
                                if (showPauseIcon) Color.Red else Color.Green
                            } else {
                                if (isSelected && showPauseIcon)
                                    Color.White.copy(alpha = 0.95f)
                                else
                                    Color.White.copy(alpha = 0.9f)
                            },
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                        .shadow(
                            elevation = 4.dp,
                            shape = androidx.compose.foundation.shape.CircleShape,
                            spotColor = Color.Black.copy(alpha = 0.3f)
                        )
                ) {
                    androidx.compose.material3.Icon(
                        painter = androidx.compose.ui.res.painterResource(
                            id = if (showPauseIcon) com.example.cleanapp.R.drawable.ic_pause
                            else com.example.cleanapp.R.drawable.ic_play_arrow
                        ),
                        contentDescription = "Play/Pause",
                        tint = if (isNewYear && isSelected) Color.White else Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // Заголовок
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 8.dp, end = 48.dp, bottom = 8.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Text(
                    text = element.title,
                    style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Кнопка лайка
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                androidx.compose.material3.IconButton(
                    onClick = onToggleLike,
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            color = if (isNewYear) Color(0x80FFFFFF) else Color.Black.copy(alpha = 0.4f),
                            shape = androidx.compose.foundation.shape.CircleShape
                        )
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = if (element.like)
                            androidx.compose.material.icons.Icons.Default.Favorite
                        else
                            androidx.compose.material.icons.Icons.Default.FavoriteBorder,
                        contentDescription = "Toggle Favorite",
                        tint = if (element.like) {
                            if (isNewYear) Color.Red else Color(0xFFFF6B9D)
                        } else {
                            if (isNewYear) Color.Yellow else Color.White.copy(alpha = 0.9f)
                        },
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

private val sampleDataForPreview = listOf(
    ListElementEntity("1", "Cool Cat", "https://cataas.com/cat/says/hello", true),
    ListElementEntity("2", "Serious Cat", "https://cataas.com/cat", false),
    ListElementEntity("3", "Cute Cat", "https://cataas.com/cat/cute", true)
)

@Preview(showBackground = true)
@Composable
fun ContentStatePreview() {
    CleanAppTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = androidx.compose.material3.MaterialTheme.colorScheme.background
        ) {
            ContentState(
                list = sampleDataForPreview,
                selectedCatId = "1",
                isPlaying = true,
                onPlayPauseClick = {},
                onElementClick = {},
                onToggleLike = {}
            )
        }
    }
}

@Preview(name = "Loading State", showBackground = true)
@Composable
fun LoadingStatePreview() {
    CleanAppTheme {
        Surface(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                LoadingState()
            }
        }
    }
}

@Preview(name = "Error State", showBackground = true)
@Composable
fun ErrorStatePreview() {
    CleanAppTheme {
        Surface(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ErrorState(message = "Something went wrong!")
            }
        }
    }
}