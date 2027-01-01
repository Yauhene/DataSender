package com.aev.datasender

import android.R.attr.button
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aev.datasender.PrM.prM
import com.aev.datasender.ui.theme.DataSenderTheme

class MainActivity : ComponentActivity() {
    lateinit var etDisplay: TextView
    lateinit var butClear: Button
    var delCounter: Int = -1
//    val etDisplay: TextView = findViewById<TextView>(R.id.etDisplay)
//    val butClear: Button = findViewById<Button>(R.id.butClear)


    override fun onCreate(savedInstanceState: Bundle?) {
        var cursorPosition = -1
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etDisplay = findViewById(R.id.etDisplay)
        butClear = findViewById(R.id.butClear)

        var Monitor: PrMonitor = PrMonitor(etDisplay, butClear)
        var stTr: String = ""

        PrM.init(Monitor)
        Monitor.clearView()
        makeArrayFilling()

        for (i in f_array.size-1 downTo 0) {
            prM("=======   ID number ${f_array[i].id}")
            Monitor.show(f_array[i].string)
            prM("===================")
        }
// Обработчик кнопки удаления меток (butDelWAmarks)
        val butDelWAmarks = findViewById<Button>(R.id.button1)
        var newString: String = ""
        butDelWAmarks.setOnClickListener {
            cursorPosition = Monitor.textView.selectionStart - 1
            newString = findWhatsAppMark(this,Monitor.textView.text.toString(), cursorPosition)
            Monitor.clearView()
            Monitor.show(newString)
            prM("Количество удаленных фрагментов: ${delCounter}")
        }
        // завершение, Обработчик кнопки удаления меток (butOcr)
// Обработчик кнопки вызова OCR (C)
        val butOcr = findViewById<Button>(R.id.butOcr)
        butOcr.setOnClickListener {
            startActivity(Intent(this, OcrActivity::class.java))
        }
        // завершение, Обработчик кнопки вызова OCR (butOcr)
    }

}

fun prLog(str: String? = null, value: Any? = null) {
    if (str == null && value == null) {
        Log.d("TEST", "==================================================================")
    } else if (value == null) {
        Log.d("TEST", " $str")
    } else {
        Log.d("TEST", " $str = $value")
    }
}




