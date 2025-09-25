package com.example.getionusuarios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAñadir = findViewById<Button>(R.id.buttonAñadir)
        val btnMostrar = findViewById<Button>(R.id.buttonMostrar)
        val btnEliminar = findViewById<Button>(R.id.buttonEliminar)

        btnAñadir.setOnClickListener {
            startActivity(Intent(this, ActivityAnadir::class.java))
        }

        btnEliminar.setOnClickListener {
            startActivity(Intent(this, ActivityEliminar::class.java))
        }

        btnMostrar.setOnClickListener {
            startActivity(Intent(this, ActivityMostrar::class.java))
        }
    }
}