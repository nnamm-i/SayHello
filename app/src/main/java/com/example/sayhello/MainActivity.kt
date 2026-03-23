package com.example.sayhello

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sayhello.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    //lateinit var button1: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //button1 = findViewById<Button>(R.id.button1)
        binding.button1.setOnClickListener {
            Toast.makeText(this, "메세지 띄울 거임",Toast.LENGTH_LONG).show()
            binding.textview1.text="Hello kotlin"
        }

    }
}