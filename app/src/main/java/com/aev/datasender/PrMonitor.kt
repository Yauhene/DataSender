package com.aev.datasender

import android.widget.Button
import android.widget.TextView

class PrMonitor(
    val textView: TextView,
    val button: Button) {

    init {
        // Обработчик нажатия кнопки 'Очистить' (butClear)
        button.setOnClickListener {
            clearView()
        }
    }
    // завершение. Обработчик нажатия кнопки 'Очистить' (butClear)

    fun show(message: String) {
        textView.append("$message\n")
    }
    fun clearView() {
        textView.setText("")
    }
}