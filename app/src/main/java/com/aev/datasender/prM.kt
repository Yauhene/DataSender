package com.aev.datasender

import android.util.Log

object PrM {
    private lateinit var pMonitor: PrMonitor

    fun init(monitor: PrMonitor) {
        pMonitor = monitor
    }

    fun prM(str: String? = null, value: Any? = null) {
        val message = when {
            str == null && value == null ->
                "=================================================================="
            value == null ->
                "-----/ $str"
            else ->
                " $str = $value"
        }

        pMonitor.show(message)
        Log.d("TEST", message)
    }
}