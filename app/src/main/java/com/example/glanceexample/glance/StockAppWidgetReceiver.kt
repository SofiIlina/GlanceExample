package com.example.glanceexample.glance

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


// класс-приемник виджета
class StockAppWidgetReceiver: GlanceAppWidgetReceiver()  {
    override val glanceAppWidget = StockAppWidget()  //присваиваем свойству glanceAppWidget получателя виджета StockAppWidget

    override fun onEnabled(context: Context) { // Вызывается при ПЕРВОМ добавлении виджета на экран
        super.onEnabled(context)
        CoroutineScope(Dispatchers.IO).launch { // Запускаем корутину в фоновом потоке для операций ввода-вывода
            PriceDataRepo.update()
        }
    }

}