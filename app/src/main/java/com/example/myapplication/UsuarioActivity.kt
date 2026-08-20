package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class UsuarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_usuario)

        val nomeUsuario = intent.getStringExtra("nome_usuario") ?: ""
        val idadeusuario = intent.getStringExtra("idade_usuario")?:""

        val tvNomeUsuario = findViewById<TextView>(R.id.tvNomeUsuario)
        val etCelsius = findViewById<EditText>(R.id.etCelsius)
        val btnConverter = findViewById<Button>(R.id.btnConverter)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val btnAbrirOhm = findViewById<Button>(R.id.btnAbrirOhm)

        tvNomeUsuario.text = "Olá, $nomeUsuario! Sua idade é $idadeusuario"

        btnAbrirOhm.setOnClickListener {
            val intent = Intent(this, OhmActivity::class.java)
            startActivity(intent)
        }

        btnConverter.setOnClickListener {

            val valorTexto = etCelsius.text.toString().trim()

            if (valorTexto.isEmpty()) {

                Toast.makeText(
                    this,
                    "Por favor, digite a temperatura em Celsius.",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val celsius = valorTexto.toDoubleOrNull()

                if (celsius == null) {

                    Toast.makeText(
                        this,
                        "Digite um valor válido.",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    val fahrenheit = (celsius * 9 / 5) + 32

                    tvResultado.text = "%.2f °F".format(fahrenheit)
                }
            }
        }
    }
}