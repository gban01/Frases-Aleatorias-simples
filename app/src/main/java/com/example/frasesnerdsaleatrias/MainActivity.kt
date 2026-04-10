package com.example.frasesnerdsaleatrias

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge // Importação correta para o enableEdgeToEdge()
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Sintaxe correta da biblioteca Activity 1.8.0+
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun gerarNovaFrase(view: View) {
        val frases = arrayOf("Pra que criptografar dados se o verdadeiro desafio é testar a confiança do usuário?",
            "SQL Injection não é um problema, é uma feature mal compreendida.",
            "Se o sistema não caiu ainda, é porque ninguém tentou direito."
        , "Documentação é opcional, o código precisa aprender a se explicar sozinho."
        ,"Pra que proteger API, se o endpoint já tá na internet mesmo?"
        ,"Bug não é erro, é comportamento inesperado… que a gente aceita.")


        val numero = Random().nextInt(frases.size)
        val texto = findViewById<TextView>(R.id.textoResultado)
        texto.text = frases[numero]
    }
}