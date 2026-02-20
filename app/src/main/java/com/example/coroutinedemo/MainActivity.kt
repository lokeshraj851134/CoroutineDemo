package com.example.coroutinedemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    // Activity ke liye CoroutineScope
    private val activityScope = CoroutineScope(Dispatchers.Main)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStart = findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {

            // Coroutine launch
            activityScope.launch {
                delay(2000L) // 2 second ka delay
                println("Coroutine execution completed!")
            }

            println("Main thread is running...")
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        activityScope.cancel() // Memory leak se bachata hai
    }
}
