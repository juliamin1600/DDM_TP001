package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OhmActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ohm)

        val spinnerCalculo = findViewById<Spinner>(R.id.spinnerCalculo)
        val etValor1 = findViewById<EditText>(R.id.etValor1)
        val etValor2 = findViewById<EditText>(R.id.etValor2)
        val btnCalcular = findViewById<Button>(R.id.btnCalcularOhm)
        val tvResultado = findViewById<TextView>(R.id.tvResultadoOhm)

        val opcoes = arrayOf(
            "Calcular Corrente (I)",
            "Calcular Resistência (R)",
            "Calcular Tensão (V)"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcoes
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinnerCalculo.adapter = adapter

        fun atualizarCampos(posicao: Int) {

            when (posicao) {

                0 -> {
                    etValor1.hint = "Tensão (V)"
                    etValor2.hint = "Resistência (Ω)"
                }

                1 -> {
                    etValor1.hint = "Tensão (V)"
                    etValor2.hint = "Corrente (A)"
                }

                2 -> {
                    etValor1.hint = "Resistência (Ω)"
                    etValor2.hint = "Corrente (A)"
                }
            }
        }

        spinnerCalculo.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    atualizarCampos(position)
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }
            }

        btnCalcular.setOnClickListener {

            val valor1Texto = etValor1.text.toString().trim()
            val valor2Texto = etValor2.text.toString().trim()

            if (valor1Texto.isEmpty() || valor2Texto.isEmpty()) {

                Toast.makeText(
                    this,
                    "Preencha os dois valores.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val valor1 = valor1Texto.toDoubleOrNull()
            val valor2 = valor2Texto.toDoubleOrNull()

            if (valor1 == null || valor2 == null) {

                Toast.makeText(
                    this,
                    "Digite valores válidos.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            when (spinnerCalculo.selectedItemPosition) {

                // I = V / R
                0 -> {

                    if (valor2 == 0.0) {
                        Toast.makeText(
                            this,
                            "A resistência não pode ser zero.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    val corrente = valor1 / valor2

                    tvResultado.text =
                        "Corrente: %.2f A".format(corrente)
                }

                // R = V / I
                1 -> {

                    if (valor2 == 0.0) {
                        Toast.makeText(
                            this,
                            "A corrente não pode ser zero.",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@setOnClickListener
                    }

                    val resistencia = valor1 / valor2

                    tvResultado.text =
                        "Resistência: %.2f Ω".format(resistencia)
                }

                // V = R × I
                2 -> {

                    val tensao = valor1 * valor2

                    tvResultado.text =
                        "Tensão: %.2f V".format(tensao)
                }
            }
        }
    }
}