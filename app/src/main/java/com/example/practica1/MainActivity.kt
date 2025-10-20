package com.example.practica1

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnMostrar = findViewById<Button>(R.id.btnMostrar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        val prefs = getSharedPreferences("datos", Context.MODE_PRIVATE)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val edad = etEdad.text.toString().toIntOrNull() ?: 0

            val editor = prefs.edit()
            editor.putString("nombre", nombre)
            editor.putInt("edad", edad)
            editor.apply()

            Toast.makeText(this, "Datos guardados", Toast.LENGTH_SHORT).show()
        }


        btnMostrar.setOnClickListener {
            val nombre = prefs.getString("nombre", "No disponible")
            val edad = prefs.getInt("edad", 0)

            val resultado = "Nombre: $nombre\nEdad: $edad"
            tvResultado.text = resultado

            Toast.makeText(this, resultado, Toast.LENGTH_LONG).show()
        }

    }
}