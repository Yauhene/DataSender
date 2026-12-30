package com.aev.datasender

import android.widget.Button
import android.widget.TextView
import com.aev.datasender.PrM.prM

class PrMonitor(
    var textView: TextView,
    var button: Button) {

    init {
        // Обработчик нажатия кнопки 'Очистить' (butClear)
        button.setOnClickListener {
            clearView()
        }

    }
    // завершение. Обработчик нажатия кнопки 'Очистить' (butClear)

    fun show(message: String) {
        prLog("*** fun show() *****")
        textView.append("$message\n")
    }
    fun clearView() {
       prLog("fun clearView()")
        textView.setText("")
    }
}