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
import androidx.glance.background
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding

class StockAppWidget : GlanceAppWidget() { // Наследуемся от базового класса виджета Glance

    override suspend fun provideGlance(context: Context, id: GlanceId) { // асинхронная функция, которая может приостанавливать выполнение без блокировки потока
        provideContent { // метод для установки контента
            GlanceTheme { // Обертка в тему Glance (аналог MaterialTheme)
                GlanceContent() // кастомный композабл для виджета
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