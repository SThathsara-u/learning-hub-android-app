package com.example.myapplication7

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Details : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var imageView = findViewById<ImageView>(R.id.imageView23)
        imageView.setOnClickListener {
            val intent = Intent(this,Home::class.java)
            startActivity(intent)
        }
        var imageView1 = findViewById<ImageView>(R.id.imageView24)
        imageView1.setOnClickListener {
            val intent = Intent(this,Notification::class.java)
            startActivity(intent)
        }
        var imageView2 = findViewById<ImageView>(R.id.imageView26)
        imageView2.setOnClickListener {
            val intent = Intent(this,Profile::class.java)
            startActivity(intent)
        }
        var imageView3 = findViewById<ImageView>(R.id.imageView12)
        imageView3.setOnClickListener {
            val intent = Intent(this,Home::class.java)
            startActivity(intent)
        }
    }
}