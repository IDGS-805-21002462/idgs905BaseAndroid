package ExamenResistencias

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simuladorprocesos.R
import java.util.Locale
import kotlin.math.pow

class ExamenResistencias : AppCompatActivity() {

    private val nombresColores = arrayOf(
        "Negro", "Café", "Rojo", "Naranja", "Amarillo",
        "Verde", "Azul", "Violeta", "Gris", "Blanco"
    )

    private val valoresHex = arrayOf(
        "#000000", "#8B4513", "#FF0000", "#FFA500", "#FFFF00",
        "#008000", "#0000FF", "#EE82EE", "#808080", "#FFFFFF"
    )

    private val multiplicadoresTexto = arrayOf(
        "x1", "x10", "x100", "x1k", "x10k", "x100k", "x1M", "x10M", "x100M", "x1G"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_examen_resistencias)

        val selectorBanda1 = findViewById<Spinner>(R.id.spinnerBanda1)
        val selectorBanda2 = findViewById<Spinner>(R.id.spinnerBanda2)
        val selectorMultiplicador = findViewById<Spinner>(R.id.spinnerMultiplicador)
        val tBanda1 = findViewById<TextView>(R.id.tvValorBanda1)
        val tBanda2 = findViewById<TextView>(R.id.tvValorBanda2)
        val tMulti = findViewById<TextView>(R.id.tvValorMultiplicador)
        val tTolerancia = findViewById<TextView>(R.id.tvColorTolerancia)
        val grupoTolerancia = findViewById<RadioGroup>(R.id.rgTolerancia)
        val botonCalcular = findViewById<Button>(R.id.btnCalcular)
        val botonReiniciar = findViewById<Button>(R.id.btnReiniciar)
        val textoOhm = findViewById<TextView>(R.id.tvValorOhm)
        val textoMax = findViewById<TextView>(R.id.tvValorMax)
        val textoMin = findViewById<TextView>(R.id.tvValorMin)
        val textoProcedimiento = findViewById<TextView>(R.id.tvProcedimiento)

        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresColores)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        selectorBanda1.adapter = adaptador
        selectorBanda2.adapter = adaptador
        selectorMultiplicador.adapter = adaptador

        selectorBanda1.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, posicion: Int, p3: Long) {
                tBanda1.setBackgroundColor(Color.parseColor(valoresHex[posicion]))
                tBanda1.text = posicion.toString()
                actualizarColorTexto(tBanda1, posicion)
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }

        selectorBanda2.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, posicion: Int, p3: Long) {
                tBanda2.setBackgroundColor(Color.parseColor(valoresHex[posicion]))
                tBanda2.text = posicion.toString()
                actualizarColorTexto(tBanda2, posicion)
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }

        selectorMultiplicador.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, posicion: Int, p3: Long) {
                tMulti.setBackgroundColor(Color.parseColor(valoresHex[posicion]))
                tMulti.text = multiplicadoresTexto[posicion]
                actualizarColorTexto(tMulti, posicion)
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {}
        }

        grupoTolerancia.setOnCheckedChangeListener { _, id ->
            when (id) {
                R.id.rbOro -> {
                    tTolerancia.setBackgroundColor(Color.parseColor("#FFD700"))
                    tTolerancia.text = "5%"
                    tTolerancia.setTextColor(Color.BLACK)
                }
                R.id.rbPlata -> {
                    tTolerancia.setBackgroundColor(Color.parseColor("#C0C0C0"))
                    tTolerancia.text = "10%"
                    tTolerancia.setTextColor(Color.BLACK)
                }
            }
        }

        botonCalcular.setOnClickListener {
            if (grupoTolerancia.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Por favor seleccione una tolerancia", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val b1 = selectorBanda1.selectedItemPosition
            val b2 = selectorBanda2.selectedItemPosition
            val m = selectorMultiplicador.selectedItemPosition
            
            val base = (b1 * 10) + b2
            val multi = 10.0.pow(m.toDouble())
            val total = base * multi
            
            val porcenVal = if (grupoTolerancia.checkedRadioButtonId == R.id.rbOro) 0.05 else 0.10
            val porcenTexto = if (grupoTolerancia.checkedRadioButtonId == R.id.rbOro) "5%" else "10%"
            
            val max = total * (1 + porcenVal)
            val min = total * (1 - porcenVal)

            textoOhm.text = String.format(Locale.US, "%,.0f Ω", total)
            textoMax.text = String.format(Locale.US, "%,.1f Ω", max)
            textoMin.text = String.format(Locale.US, "%,.1f Ω", min)

            val mTexto = String.format(Locale.US, "%,.0f", multi)
            textoProcedimiento.text = "($b1$b2) x $mTexto Ω\nTolerancia: $porcenTexto"
        }

        botonReiniciar.setOnClickListener {
            selectorBanda1.setSelection(0)
            selectorBanda2.setSelection(0)
            selectorMultiplicador.setSelection(0)
            grupoTolerancia.clearCheck()
            tTolerancia.setBackgroundColor(Color.parseColor("#ADD8E6"))
            tTolerancia.text = ""
            textoOhm.text = "---"
            textoMax.text = "---"
            textoMin.text = "---"
            textoProcedimiento.text = "---"
            tBanda1.text = "0"
            tBanda2.text = "0"
            tMulti.text = "x1"
            
            tBanda1.setBackgroundColor(Color.parseColor(valoresHex[0]))
            tBanda2.setBackgroundColor(Color.parseColor(valoresHex[0]))
            tMulti.setBackgroundColor(Color.parseColor(valoresHex[0]))
            actualizarColorTexto(tBanda1, 0)
            actualizarColorTexto(tBanda2, 0)
            actualizarColorTexto(tMulti, 0)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom)
            insets
        }
    }

    private fun actualizarColorTexto(textView: TextView, posicion: Int) {
        if (posicion == 4 || posicion == 9) {
            textView.setTextColor(Color.BLACK)
        } else {
            textView.setTextColor(Color.WHITE)
        }
    }
}
