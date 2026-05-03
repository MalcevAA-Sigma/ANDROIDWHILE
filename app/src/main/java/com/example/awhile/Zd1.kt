package com.example.awhile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zd1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zd1)
        val button: Button=findViewById(R.id.button)
        val number: EditText=findViewById(R.id.editTextNumber)
        val tabl: TextView=findViewById(R.id.textView2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        button.setOnClickListener {
            val num:Int=number.text.toString().toInt()
            var s: String=""
            var index=1
            while (index<=10){
                var r=index*num
                s+="$index * $num =$r\n"
                index++
            }
            tabl.setText(s)
        }
    }
}