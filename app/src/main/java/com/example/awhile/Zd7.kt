package com.example.awhile

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zd7 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zd7)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btn(view: View) {
        val input = findViewById<EditText>(R.id.editNumbers).text.toString()
        val numbers = input.split(" ").map { it.toInt() }
        var sum = 1
        for (num in numbers) {
            if (num <= 0) {
                break
            }
            if (num > 0) {
                sum *= num
            }
        }
        findViewById<TextView>(R.id.txtResult).text = "Произведение: $sum"
    }
}