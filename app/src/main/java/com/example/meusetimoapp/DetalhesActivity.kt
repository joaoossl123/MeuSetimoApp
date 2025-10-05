package com.example.meusetimoapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {

    private val telefone = "+5538998540248"
    private val email = "joao.mb@estudante.iftm.edu.br"
    private val site = "https://www.linkedin.com/in/jo%C3%A3o-marcos-oliveira-84032a235/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val tvSaudacao: TextView = findViewById(R.id.tvSaudacao)
        val tvTelefone: TextView = findViewById(R.id.tvTelefone)
        val tvEmail: TextView = findViewById(R.id.tvEmail)
        val tvSite: TextView = findViewById(R.id.tvSite)
        val btnPartilhar: Button = findViewById(R.id.btnPartilhar)

        // Receber nome
        val nomeRecebido = intent.getStringExtra("extra_nome") ?: ""
        tvSaudacao.text = "Sobre $nomeRecebido"

        // Telefone
        tvTelefone.text = telefone
        tvTelefone.setOnClickListener {
            try {
                val uri = Uri.parse("tel:${telefone.filter { it.isDigit() || it == '+' }}")
                startActivity(Intent(Intent.ACTION_DIAL, uri))
            } catch (e: Exception) {
                Toast.makeText(this, "Erro ao discar", Toast.LENGTH_SHORT).show()
            }
        }

        // Email
        tvEmail.text = email
        tvEmail.setOnClickListener {
            try {
                val uri = Uri.parse("mailto:$email")
                startActivity(Intent(Intent.ACTION_SENDTO, uri))
            } catch (e: Exception) {
                Toast.makeText(this, "Erro ao abrir e-mail", Toast.LENGTH_SHORT).show()
            }
        }

        // Site
        tvSite.text = site
        tvSite.setOnClickListener {
            try {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(site)))
            } catch (e: Exception) {
                Toast.makeText(this, "Erro ao abrir navegador", Toast.LENGTH_SHORT).show()
            }
        }

        // Partilhar
        btnPartilhar.setOnClickListener {
            val resumo = "Nome: $nomeRecebido\nTelefone: $telefone\nE-mail: $email"
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Contato: $nomeRecebido")
                putExtra(Intent.EXTRA_TEXT, resumo)
            }
            startActivity(Intent.createChooser(shareIntent, "Compartilha contato via"))
        }
    }
}
