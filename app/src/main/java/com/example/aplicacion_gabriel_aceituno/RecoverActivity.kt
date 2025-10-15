package com.example.aplicacion_gabriel_aceituno

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText

class RecoverActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover)

        val etEmail = findViewById<EditText>(R.id.etRecoverEmail)
        val btnSendLink = findViewById<Button>(R.id.btnSendLink)
        val btnBackToLogin = findViewById<Button>(R.id.btnBackToLogin)

        btnSendLink.setOnClickListener {
            val email = etEmail.text.toString().trim()

            val titulo: String
            val mensaje: String

            if (email.isNotBlank()) {
                titulo = "Correo Enviado"
                mensaje = "Instrucciones enviadas. Por favor, revise su correo electrónico."
            } else {
                titulo = "Error"
                mensaje = "Debe ingresar un correo para continuar."
            }

            AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show()
        }

        btnBackToLogin.setOnClickListener {
            finish()
        }
    }
}