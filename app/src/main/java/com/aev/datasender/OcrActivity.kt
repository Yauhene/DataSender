
package com.aev.datasender

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import java.io.IOException

class OcrActivity : ComponentActivity() {

    private lateinit var tvOcrResult: TextView

    // Создаём распознаватель текста
    private val recognizer =
        TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    // Выбор фотографии
    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->

            if (uri != null) {
                recognizeImage(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ocr)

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

        tvOcrResult = findViewById(R.id.tvOcrResult)

        val btnSelectImage = findViewById<Button>(R.id.btnSelectImage)

        btnSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }
    }

    // Распознавание текста на фотографии
    private fun recognizeImage(uri: Uri) {

        tvOcrResult.text = "Распознавание..."

        try {
            val image = InputImage.fromFilePath(this, uri)

            recognizer.process(image)
                .addOnSuccessListener { visionText ->

                    val result = StringBuilder()

                    result.append("Результат распознавания\n\n")

                    for ((blockIndex, block) in visionText.textBlocks.withIndex()) {

                        result.append("БЛОК ${blockIndex + 1}\n")

                        for ((lineIndex, line) in block.lines.withIndex()) {

                            val rect = line.boundingBox

                            result.append("Строка ${lineIndex + 1}: ")
                            result.append(line.text)
                            result.append("\n")

                            if (rect != null) {
                                result.append(
                                    "Координаты: " +
                                            "${rect.left}, ${rect.top}, " +
                                            "${rect.right}, ${rect.bottom}\n"
                                )
                            }
                        }

                        result.append("\n")
                    }

                    tvOcrResult.text = result.toString()
                }
                .addOnFailureListener { exception ->

                    tvOcrResult.text =
                        "Ошибка распознавания:\n${exception.message}"
                }

        } catch (e: IOException) {

            tvOcrResult.text =
                "Не удалось открыть изображение:\n${e.message}"
        }
    }

    override fun onDestroy() {
        recognizer.close()
        super.onDestroy()
    }
}
