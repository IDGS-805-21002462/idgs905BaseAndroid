package ejemplo2

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simuladorprocesos.R

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        val tvPrueba = findViewById<TextView>(R.id.tvPrueba)
        val spinnerColores = findViewById<Spinner>(R.id.spinnerColores)

        val name = intent.getStringExtra("Extra_Name").orEmpty()
        tvPrueba.text = "Hola $name, esto es una prueba"

        val colores = arrayOf("Negro", "Amarillo", "Rojo", "Azul")

        val adaptador = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            colores
        )
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerColores.adapter = adaptador

        spinnerColores.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val opcion = colores[position]
                Toast.makeText(
                    this@ResultActivity,
                    "Seleccionaste: $opcion",
                    Toast.LENGTH_SHORT
                ).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
