package com.example.myapplication7

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var btn: Button = findViewById(R.id.button4)
        btn.setOnClickListener {
            // Launch SecondActivity
            val intent = Intent(this,Create_Account::class.java)
            startActivity(intent)
        }
        var btn1: Button = findViewById(R.id.button2)
        btn1.setOnClickListener {
            // Launch SecondActivity
            val intent = Intent(this,Home::class.java)
            startActivity(intent)
        }
    }
}