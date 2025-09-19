package com.example.proyectoappupb

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCorreoRegistro: EditText
    private lateinit var etContrasenaRegistro: EditText
    private lateinit var etConfirmarContrasena: EditText
    private lateinit var btnRegistrarUsuario: Button
    private lateinit var btnVolverLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)  // Asegúrate que el nombre coincida

        // Vincular vistas
        etNombre = findViewById(R.id.etNombre)
        etCorreoRegistro = findViewById(R.id.etCorreoRegistro)
        etContrasenaRegistro = findViewById(R.id.etContrasenaRegistro)
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena)
        btnRegistrarUsuario = findViewById(R.id.btnRegistrarUsuario)
        btnVolverLogin = findViewById(R.id.btnVolverLogin)

        btnRegistrarUsuario.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etCorreoRegistro.text.toString().trim()
            val contrasena = etContrasenaRegistro.text.toString()
            val confirmarContrasena = etConfirmarContrasena.text.toString()

            // Validaciones básicas
            if (nombre.isEmpty() || correo.isEmpty() || contrasena.isEmpty() || confirmarContrasena.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (contrasena != confirmarContrasena) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Aquí iría la lógica para registrar el usuario (base de datos, API, etc.)
            Toast.makeText(this, "Usuario registrado con éxito", Toast.LENGTH_SHORT).show()

            // Opcional: volver a la pantalla de login
            val intent = Intent(this, FirstActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnVolverLogin.setOnClickListener {
            val intent = Intent(this, FirstActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}