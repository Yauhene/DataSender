package com.aev.datasender

import android.R.attr.button
import android.content.Context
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
//    val etDisplay: TextView = findViewById<TextView>(R.id.etDisplay)
//    val butClear: Button = findViewById<Button>(R.id.butClear)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etDisplay = findViewById(R.id.etDisplay)
        butClear = findViewById(R.id.butClear)

        val pMonitor: PrMonitor = PrMonitor(etDisplay, butClear)
        PrM.init(pMonitor)
        pMonitor.textView.setText("")
//        var test_str = "Дас ист тест!"
//        prM(test_str)
        makeArrayFilling()
        val exp: TextFragment = TextFragment.frag_array[0]
//        prM(f_array[0].string.substringBefore("\n"))
//        prM(TextFragment.frag_array[0].string.substringBefore("\n"))
        val strStr = f_array[0].string
        prM(strStr)

    }

}

fun prLog(str: String? = null, value: Any? = null) {
    if (str == null && value == null) {
        Log.d("TEST", "==================================================================")
    } else if (value == null) {
        Log.d("TEST", "-----/ $str")
    } else {
        Log.d("TEST", " $str = $value")
    }
}




