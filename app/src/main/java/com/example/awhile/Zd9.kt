package com.example.awhile

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zd9 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zd9)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btn(view: View) {
        val result = findViewById<TextView>(R.id.rsult)

        val sb = StringBuilder()

        var i = 1000
        while (i <= 9999) {
            val firstNum = i / 1000
            val secondNum = (i / 100) % 10
            val thirdNum = (i / 10) % 10
            val fourthNum = i % 10
            if (firstNum != secondNum &&
                firstNum != thirdNum &&
                firstNum != fourthNum &&
                secondNum != thirdNum &&
                secondNum != fourthNum &&
                thirdNum != fourthNum) {
                sb.append("$i ")
            }
            i++
        }
        result.text = sb.toString()
    }
}