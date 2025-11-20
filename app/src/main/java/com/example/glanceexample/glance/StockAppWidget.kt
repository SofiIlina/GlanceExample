package com.example.glanceexample.glance

import android.content.Context
import androidx.glance.text.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.updateAll
import androidx.glance.background
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.Duration

class StockAppWidget : GlanceAppWidget() { // Наследуемся от базового класса виджета Glance

    private var job: Job? = null // Переменная для хранения ссылки на фоновую задачу

    override suspend fun provideGlance(context: Context, id: GlanceId) { // асинхронная функция, которая может приостанавливать выполнение без блокировки потока

        if (job == null) {  // Проверяем, не запущена ли уже задача обновления
            job = startUpdateJob(  // Запускаем фоновую задачу и сохраняем ссылку
                Duration.ofSeconds(20).toMillis(),
                context
            )
        }

        provideContent { // метод для установки контента
            GlanceTheme { // Обертка в тему Glance (аналог MaterialTheme)
                GlanceContent() // кастомный композабл для виджета
            }
        }
    }

    private fun startUpdateJob(timeInterval: Long, context: Context): Job { // Функция запуска периодического обновления

        return CoroutineScope(Dispatchers.Default).launch { // Создаем корутину в фоновом потоке
            while (true) { // Бесконечный цикл для периодического обновления
                PriceDataRepo.update() // Обновляем данные цен в репозитории
                StockAppWidget().updateAll(context) // Обновляем все экземпляры виджета
                delay(timeInterval) // Приостанавливаем выполнение на заданный интервал
            }
        }
    }

    @Composable
    fun GlanceContent() {
        Column(modifier = GlanceModifier
            .fillMaxSize()
            .background(GlanceTheme.colors.background)
            .padding(8.dp)
        ) {
            Text("Demo") // Текстовый элемент виджета
        }
    }
}