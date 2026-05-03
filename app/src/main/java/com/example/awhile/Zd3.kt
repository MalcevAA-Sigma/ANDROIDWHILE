package com.example.awhile

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zd3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zd3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btn(view: View) {
        val num: EditText=findViewById(R.id.txtNum)
        val i: EditText=findViewById(R.id.txtCount)
        val text: TextView=findViewById(R.id.txt)
        var index=1
        var str: String=""
        var number=num.text
        while (index<=i.text.toString().toInt()){
            str+=number
            index++
        }
        text.setText(str)
    }
}