package com.example.alunos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.tela_cadastro)

        val editNome = findViewById<EditText>(R.id.editNome)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val editIdade = findViewById<EditText>(R.id.editIdade)
        val editCurso = findViewById<EditText>(R.id.editCurso)
        val editEndereco = findViewById<EditText>(R.id.editEndereco)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val nome = editNome.text.toString()
            val email = editEmail.text.toString()
            val idade = editIdade.text.toString()
            val curso = editCurso.text.toString()
            val endereco = editEndereco.text.toString()

            // Validação com Toast
            if (nome.isEmpty() || email.isEmpty() || idade.isEmpty() || curso.isEmpty() || endereco.isEmpty()) {
                Toast.makeText(this, "Todos os campos são obrigatórios!", Toast.LENGTH_SHORT).show()
            } else {
                // Navegação passando os dados
                val intent = Intent(this, ConfirmacaoActivity::class.java).apply {
                    putExtra("NOME", nome)
                    putExtra("EMAIL", email)
                    putExtra("IDADE", idade)
                    putExtra("CURSO", curso)
                    putExtra("ENDERECO", endereco)
                }
                startActivity(intent)
            }
        }
    }
}