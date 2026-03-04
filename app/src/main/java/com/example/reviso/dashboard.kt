package com.example.reviso

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class dashboard : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val tvNome = findViewById<TextView>(R.id.tvNome)
        val nome = intent.getStringExtra("nome_usuario") ?: "Usuário"
        tvNome.text = "Bem-vindo, $nome"
    }
}
