package com.senai.testeapps

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextEntrada: EditText = findViewById(R.id.editTextEntrada)
        val textViewMensagem: TextView = findViewById(R.id.textViewMensagem)
        val buttonMudarTexto: Button = findViewById(R.id.buttonMudarTexto)

        buttonMudarTexto.setOnClickListener {
            val textoDigitado = editTextEntrada.text.toString()
            textViewMensagem.text = textoDigitado
        }
    }
}
