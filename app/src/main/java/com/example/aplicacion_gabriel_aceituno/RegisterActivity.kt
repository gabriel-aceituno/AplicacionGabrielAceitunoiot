package com.example.aplicacion_gabriel_aceituno

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etEmail = findViewById<EditText>(R.id.etRegisterEmail)
        val etPass = findViewById<EditText>(R.id.etRegisterPassword)
        val etConfirmPass = findViewById<EditText>(R.id.etConfirmPassword)
        val btnCreate = findViewById<Button>(R.id.btnCreateAccount)
        val btnGoToLogin = findViewById<Button>(R.id.btnGoToLogin)

        btnCreate.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val confirmPass = etConfirmPass.text.toString().trim()

            val titulo: String
            val mensaje: String

            if (email.isBlank() || pass.isBlank() || confirmPass.isBlank()) {
                titulo = "Error"
                mensaje = "Todos los campos deben ser completados."
            } else if (pass != confirmPass) {
                titulo = "Error"
                mensaje = "Las contraseñas no coinciden."
            } else {
                titulo = "Éxito"
                mensaje = "Usuario creado. ¡Ya puedes iniciar sesión!"
            }

            AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show()
        }

        btnGoToLogin.setOnClickListener {
            finish()
        }
    }
}