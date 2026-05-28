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
import ejemplo2.ejemplo2
import multiplicarAxB.MultiplicarAxB
import ExamenResistencias.ExamenResistencias

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnEjemplo1 = findViewById<Button>(R.id.btn1)
        val btnDistancia = findViewById<Button>(R.id.btn2)
        val btnEjemplo2 = findViewById<Button>(R.id.btn3)
        val btnColores = findViewById<Button>(R.id.btnColores)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnExamen = findViewById<Button>(R.id.btnExamen)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnEjemplo1.setOnClickListener { navigateToEjemplo1() }
        btnDistancia.setOnClickListener { navigateToDistancia() }
        btnEjemplo2.setOnClickListener { navigateToEjemplo2() }
        btnColores.setOnClickListener { navigateToEjemplo2() }
        btnMultiplicar.setOnClickListener { navigateToMultiplicar() }
        btnExamen.setOnClickListener { navigateToExamen() }
    }

    fun navigateToEjemplo1() {
        val intent = Intent(this, ejemplo1::class.java)
        startActivity(intent)
    }
    fun navigateToDistancia() {
        val intent = Intent(this, distaciaEntrePuntos::class.java)
        startActivity(intent)
    }
    fun navigateToEjemplo2() {
        val intent = Intent(this, ejemplo2::class.java)
        startActivity(intent)
    }
    fun navigateToMultiplicar() {
        val intent = Intent(this, MultiplicarAxB::class.java)
        startActivity(intent)
    }
    fun navigateToExamen() {
        val intent = Intent(this, ExamenResistencias::class.java)
        startActivity(intent)
    }
}
