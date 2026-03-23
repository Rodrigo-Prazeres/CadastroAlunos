package com.example.alunos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmacaoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacao)

        // Recuperando os dados da Intent
        val nome = intent.getStringExtra("NOME")
        val email = intent.getStringExtra("EMAIL")
        val idade = intent.getStringExtra("IDADE")
        val curso = intent.getStringExtra("CURSO")
        val endereco = intent.getStringExtra("ENDERECO")

        // Preenchendo a interface
        findViewById<TextView>(R.id.txtNome).text = "Nome: $nome"
        findViewById<TextView>(R.id.txtEmail).text = "E-mail: $email"
        findViewById<TextView>(R.id.txtIdade).text = "Idade: $idade"
        findViewById<TextView>(R.id.txtCurso).text = "Curso: $curso"
        findViewById<TextView>(R.id.txtEndereco).text = "Endereço: $endereco"

        findViewById<Button>(R.id.btnCorrigir).setOnClickListener {
            // Apenas encerra esta Activity, voltando para a anterior (com os dados ainda preenchidos)
            finish()
        }

        findViewById<Button>(R.id.btnConfirmar).setOnClickListener {
            val intent = Intent(this, SucessoActivity::class.java)
            startActivity(intent)
        }
    }
}