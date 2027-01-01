package com.aev.datasender

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.net.Uri
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts

class OcrActivity : ComponentActivity() {
    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->

            if (uri != null) {
                findViewById<TextView>(R.id.tvOcrResult).text =
                    "Выбрано изображение:\n$uri"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ocr)

        //обработчик кнопки выбора изображения btnSelectImage
        val btnSelectImage = findViewById<Button>(R.id.btnSelectImage)

        btnSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }
        //завершение обработчик кнопки выбора изображения btnSelectImage

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }
}