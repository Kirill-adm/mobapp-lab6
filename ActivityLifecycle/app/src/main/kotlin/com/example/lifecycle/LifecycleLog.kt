package com.example.lifecycle

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object LifecycleLog {

    val events = mutableStateListOf<String>()

    var recreations by mutableIntStateOf(0)
        private set

    fun record(name: String) {
        if (name == "onCreate") {
            recreations++
        }
        val time = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).format(Date())
        events.add("$time   $name")
    }
}
