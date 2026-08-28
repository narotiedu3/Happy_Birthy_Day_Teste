package com.pam.happybirthydayteste

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtBirthday = findViewById<TextView>(R.id.textHappyBirthday)
        val txtFrom = findViewById<TextView>(R.id.textFrom)

        txtBirthday.text = "Happy Birth Day DANIEL!"
        txtFrom.text = "By: Pedro Pascal e Thanos"
    }
}