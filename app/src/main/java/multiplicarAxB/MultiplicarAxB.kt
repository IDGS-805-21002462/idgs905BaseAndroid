package multiplicarAxB

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simuladorprocesos.R

class MultiplicarAxB : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_multiplicar_ax_b)
        
        val etNumeroA = findViewById<EditText>(R.id.etNumeroA)
        val etVecesB = findViewById<EditText>(R.id.etVecesB)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val numStr = etNumeroA.text.toString()
            val vecesStr = etVecesB.text.toString()

            if (numStr.isNotEmpty() && vecesStr.isNotEmpty()) {
                val intent = Intent(this, ResultadoMultiplicacion::class.java)
                intent.putExtra("NUMERO_A", numStr.toInt())
                intent.putExtra("VECES_B", vecesStr.toInt())
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor llena ambos campos", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}