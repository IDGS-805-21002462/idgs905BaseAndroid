package multiplicarAxB

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.simuladorprocesos.R

class ResultadoMultiplicacion : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado_multiplicacion)

        val tvConcatenacion = findViewById<TextView>(R.id.tvConcatenacion)
        val tvResultadoFinal = findViewById<TextView>(R.id.tvResultadoFinal)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val numeroA = intent.getIntExtra("NUMERO_A", 0)
        val vecesB = intent.getIntExtra("VECES_B", 0)

        var resultado = 0
        val concatenacion = StringBuilder()

        for (i in 1..vecesB) {
            resultado += numeroA
            concatenacion.append(numeroA)
            if (i < vecesB) {
                concatenacion.append(" + ")
            }
        }

        if (vecesB == 0) {
            tvConcatenacion.text = "0"
            tvResultadoFinal.text = "= 0"
        } else {
            tvConcatenacion.text = concatenacion.toString()
            tvResultadoFinal.text = "= $resultado"
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}