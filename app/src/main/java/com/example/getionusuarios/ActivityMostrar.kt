package com.example.getionusuarios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityMostrar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mostrar)

        val tvUsers = findViewById<TextView>(R.id.tvUsers)
        val builder = StringBuilder()

        if (UserData.usuarios.isEmpty()) {
            builder.append("No hay usuarios")
        } else {
            UserData.usuarios.forEach {
                builder.append("Nombre: ${it.nombre}\nCorreo: ${it.correo}\n\n")
            }
        }

        tvUsers.text = builder.toString()

        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
