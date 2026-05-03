package com.example.awhile

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Zd5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_zd5)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun btn(view: View) {
        val numberA: EditText=findViewById(R.id.txtEditA)
        val numberB: EditText=findViewById(R.id.txtEditB)
        val txtA: TextView=findViewById(R.id.txtA)
        val txtB: TextView=findViewById(R.id.txtB)
        val txtC: TextView=findViewById(R.id.txtC)
        val txtD: TextView=findViewById(R.id.txtD)
        //A
        var indexA=20;
        var strA="a)\n"
        while (indexA<=35){
            strA+="$indexA \n"
            indexA++
        }
        txtA.setText(strA)
        //B
        var indexB=10;
        var strB="b)\n"
        while (indexB<=numberB.text.toString().toInt()){
            strB+="${indexB*indexB}\n"
            indexB++
        }
        txtB.setText(strB)
        //C
        var indexC=numberA.text.toString().toInt()
        var strC="c)\n"
        while(indexC<=50){
            val cube = indexC * indexC * indexC
            strC += "$cube\n"
            indexC++
        }
        txtC.setText(strC)
        //D
        var indexDa=numberA.text.toString().toInt()
        var indexDb=numberB.text.toString().toInt()
        var strD="d)\n"
        while(indexDa<=indexDb){
            strD+="${indexDa}\n"
            indexDa++
        }
        txtD.setText(strD)
    }
}