package com.example.gui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.txtMessage)
        val button = findViewById<Button>(R.id.btnChange)

        button.setOnClickListener {


            textView.setTextColor(Color.BLUE)


            textView.setTypeface(null, Typeface.BOLD_ITALIC)


            Toast.makeText(this, "Font and Color Changed!", Toast.LENGTH_SHORT).show()
        }
    }
}