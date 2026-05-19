package com.example.simuladorprocesos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ejemplo1.ejemplo1
import distanciaEntrePuntos.distaciaEntrePuntos

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnEjemplo1 = findViewById<Button>(R.id.btn1)
        val btnDistancia = findViewById<Button>(R.id.btn2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnEjemplo1.setOnClickListener { navigateToEjemplo1() }
        btnDistancia.setOnClickListener { navigateToDistancia() }
    }

    fun navigateToEjemplo1() {
        val intent = Intent(this, ejemplo1::class.java)
        startActivity(intent)
    }
    fun navigateToDistancia() {
        val intent = Intent(this, distaciaEntrePuntos::class.java)
        startActivity(intent)
    }
}
