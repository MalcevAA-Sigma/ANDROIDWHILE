package com.example.awhile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun zadanieBTN(view: View) {
        val buttonText = (view as Button).text.toString()
            when(buttonText){
                "Задание 1"->{
                   val intent= Intent(this, Zd1::class.java)
                    startActivity(intent)
                }
                "Задание 2"->{
                    val intent= Intent(this, Zd2::class.java)
                    startActivity(intent)
                }
                "Задание 3"->{
                    val intent= Intent(this, Zd3::class.java)
                    startActivity(intent)
                }
                "Задание 4"->{
                    val intent= Intent(this, Zd4::class.java)
                    startActivity(intent)
                }
                "Задание 5"->{
                    val intent= Intent(this, Zd5::class.java)
                    startActivity(intent)
                }
                "Задание 6"->{
                    val intent= Intent(this, Zd6::class.java)
                    startActivity(intent)
                }
                "Задание 7"->{
                    val intent= Intent(this, Zd7::class.java)
                    startActivity(intent)
                }
                "Задание 8"->{
                    val intent= Intent(this, Zd8::class.java)
                    startActivity(intent)
                }
                "Задание 1"->{
                    val intent= Intent(this, Zd1::class.java)
                    startActivity(intent)
                }
                "Задание 10"->{
                    val intent= Intent(this, Zd9::class.java)
                    startActivity(intent)
                }
            }
    }
}