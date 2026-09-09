package com.example.myapplication7

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var imageView = findViewById<ImageView>(R.id.imageView35)
        imageView.setOnClickListener {
            val intent = Intent(this,Home::class.java)
            startActivity(intent)
        }
        var imageView1 = findViewById<ImageView>(R.id.imageView36)
        imageView1.setOnClickListener {
            val intent = Intent(this,Notification::class.java)
            startActivity(intent)
        }
        var imageView2 = findViewById<ImageView>(R.id.imageView37)
        imageView2.setOnClickListener {
            val intent = Intent(this,Details::class.java)
            startActivity(intent)
        }
        var imageView3 = findViewById<ImageView>(R.id.imageView21)
        imageView3.setOnClickListener {
            val intent = Intent(this,Home::class.java)
            startActivity(intent)
        }
        var imageView4 = findViewById<ImageView>(R.id.imageView33)
        imageView4.setOnClickListener {
            val intent = Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
    }
}