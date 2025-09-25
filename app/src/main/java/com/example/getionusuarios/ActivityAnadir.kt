package com.example.getionusuarios

import Usuario
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityAnadir : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anadir)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnAdd = findViewById<Button>(R.id.btnAddUser)

        btnAdd.setOnClickListener {
            val nombre = etName.text.toString()
            val correo = etEmail.text.toString()

            if (nombre.isNotEmpty() && correo.isNotEmpty()) {
                UserData.usuarios.add(Usuario(nombre, correo))
                Toast.makeText(this, "Usuario añadido", Toast.LENGTH_SHORT).show()
                etName.text.clear()
                etEmail.text.clear()
            } else {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }

}
