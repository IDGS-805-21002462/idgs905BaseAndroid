package distanciaEntrePuntos

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simuladorprocesos.R
import kotlin.math.sqrt
import kotlin.math.pow

class distaciaEntrePuntos : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distacia_entre_puntos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun calcularDistancia(view: android.view.View){
        val etX1 = findViewById<EditText>(R.id.etX1)
        val etY1 = findViewById<EditText>(R.id.etY1)
        val etX2 = findViewById<EditText>(R.id.etX2)
        val etY2 = findViewById<EditText>(R.id.etY2)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        val x1 = etX1.text.toString().toDoubleOrNull() ?: 0.0
        val y1 = etY1.text.toString().toDoubleOrNull() ?: 0.0
        val x2 = etX2.text.toString().toDoubleOrNull() ?: 0.0
        val y2 = etY2.text.toString().toDoubleOrNull() ?: 0.0

        val distancia = sqrt((x2 - x1).pow(2) + (y2 - y1).pow(2))

        tvResultado.text = "Distancia: $distancia"
    }
}