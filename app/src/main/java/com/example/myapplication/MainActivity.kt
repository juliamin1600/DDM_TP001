package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val edtNomeUsuario = findViewById<EditText>(R.id.edit_Nome)
        val edtIdade = findViewById<EditText>(R.id.edit_Idade)
        val btnSalvar = findViewById<Button>(R.id.btn_Salvar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)

        var nome = ""
        var idade = ""

        btnSalvar.setOnClickListener {

            nome = edtNomeUsuario.text.toString().trim()
            idade = edtIdade.text.toString().trim()

            if (nome.isEmpty()) {
                Toast.makeText(
                    this,
                    "Digite seu nome.",
                    Toast.LENGTH_SHORT
                ).show()
            } else if (idade.isEmpty()) {
                Toast.makeText(
                    this,
                    "Digite sua idade.",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Nome salvo!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        fabAvanca.setOnClickListener {

            if (nome.isEmpty()) {
                Toast.makeText(
                    this,
                    "Primeiro salve seu nome.",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(this, UsuarioActivity::class.java)

            intent.putExtra("nome_usuario", nome)
            intent.putExtra("idade_usuario", idade)

            startActivity(intent)
        }
    }
}