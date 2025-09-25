package com.example.getionusuarios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityEliminar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eliminar)

        val etName = findViewById<EditText>(R.id.etNameDelete)
        val btnDelete = findViewById<Button>(R.id.btnDeleteUser)

        btnDelete.setOnClickListener {
            val nombre = etName.text.toString()
            val usuario = UserData.usuarios.find { it.nombre == nombre }

            if (usuario != null) {
                UserData.usuarios.remove(usuario)
                Toast.makeText(this, "Usuario eliminado", Toast.LENGTH_SHORT).show()
                etName.text.clear()
            } else {
                Toast.makeText(this, "No existe el usuario", Toast.LENGTH_SHORT).show()
            }
        }

        val btnVolver = findViewById<Button>(R.id.btnVolver)

        btnVolver.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
