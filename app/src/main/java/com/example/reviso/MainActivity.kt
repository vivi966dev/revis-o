package com.example.reviso

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val loginInput = findViewById<EditText>(R.id.login_input)
        val senhaInput = findViewById<EditText>(R.id.senha_input)
        val loginBtn = findViewById<Button>(R.id.login_btn)

        loginBtn.setOnClickListener {
            val usuario = loginInput.text.toString()
            val senha = senhaInput.text.toString()

            if (usuario == "admin" && senha == "123") {
                val intent = Intent(this, dashboard::class.java)
                intent.putExtra("nome_usuario", usuario)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Usuário ou senha inválidos", prevent=True)
            }
        }
    }
}
