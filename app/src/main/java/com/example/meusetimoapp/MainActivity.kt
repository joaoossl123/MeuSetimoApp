package com.example.meusetimoapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvNome: TextView = findViewById(R.id.tvNome)
        val tvProfissao: TextView = findViewById(R.id.tvProfissao)
        val btnVerDetalhes: Button = findViewById(R.id.btnVerDetalhes)

        tvNome.text = "João Marcos Oliveira Barbosa"
        tvProfissao.text = "Implantação de Software"

        btnVerDetalhes.setOnClickListener {
            val nome = tvNome.text.toString()
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("extra_nome", nome) // 🔹 mesma chave usada na DetalhesActivity
            startActivity(intent)
        }
    }
}
