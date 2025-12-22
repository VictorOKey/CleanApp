package com.example.cleanapp.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import com.example.cleanapp.details.vm.DetailsState
import com.example.cleanapp.details.vm.DetailsViewModel

// ВАЖНО: Добавьте эти импорты
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel = koinViewModel()
) {
    val isNewYear = true // Включить новогоднюю тему

    // Подписываемся на изменения state из ViewModel
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        NewYearHeader(isNewYear = isNewYear)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when (val currentState = state) {
                is DetailsState.Loading -> CircularProgressIndicator()
                is DetailsState.Error -> Text(
                    text = currentState.message,
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
                is DetailsState.Content -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        AsyncImage(
                            model = currentState.element.image,
                            contentDescription = "Image of ${currentState.element.title}",
                            modifier = Modifier.size(250.dp),
                            placeholder = androidx.compose.ui.res.painterResource(id = com.example.cleanapp.R.drawable.ic_launcher_foreground),
                            error = androidx.compose.ui.res.painterResource(id = com.example.cleanapp.R.drawable.ic_launcher_foreground)
                        )
                        // Новогодний декор на изображении
                        if (isNewYear) {

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp),
                                contentAlignment = Alignment.TopEnd
                            ){}
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Информация о котике с новогодним стилем
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp)
                                .background(
                                    color = if (isNewYear) Color(0x20FFD700) else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(16.dp)
                        ) {
                            // ID
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (isNewYear) "🎅 ID: " else "ID: ",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (isNewYear) Color.Green else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = currentState.element.id,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isNewYear) Color.Red else MaterialTheme.colorScheme.onSurface
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // Название
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (isNewYear) "🐱 Название: " else "Название: ",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (isNewYear) Color.Green else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = currentState.element.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isNewYear) Color(0xFFD32F2F) else MaterialTheme.colorScheme.onSurface
                                )
                            }


                        Spacer(modifier = Modifier.height(32.dp))

                        // Новогодняя кнопка
                        Button(
                            onClick = { viewModel.applyFilter() },
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxWidth(0.8f),
                            shape = RoundedCornerShape(12.dp),
                            colors = if (isNewYear) {
                                androidx.compose.material3.ButtonDefaults.buttonColors(
                                    containerColor = Color.Red,
                                    contentColor = Color.White
                                )
                            } else {
                                androidx.compose.material3.ButtonDefaults.buttonColors()
                            }
                        ) {
                            Text(
                                text = if (isNewYear) "🎄Применить Ч/Б фильтр🎄" else "Применить Ч/Б фильтр",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

// Новогодняя шапка для экрана деталей
@Composable
fun NewYearHeader(isNewYear: Boolean = true) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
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
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primaryContainer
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
                text = if (isNewYear) "🎄 Детали котика 🐱" else "Детали котика",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            // Ваше лого
            Image(
                painter = painterResource(id = com.example.cleanapp.R.drawable.my_logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(50.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview() {
    MaterialTheme {
        Column(modifier = Modifier.fillMaxSize()) {
            NewYearHeader(isNewYear = true)
            // Добавьте контент для превью
        }
    }
}