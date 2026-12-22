
package com.example.saboresdemitierra

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.saboresdemitierra.modelo.ItemMenu
import com.example.saboresdemitierra.modelo.ItemMesa
import com.example.saboresdemitierra.modelo.CuentaMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Platos disponibles en el restaurante.
    private val pastel = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    // Cantidades solicitadas por la mesa.
    private val pedidoPastel = ItemMesa(pastel, 0)
    private val pedidoCazuela = ItemMesa(cazuela, 0)

    // Cuenta de la mesa número 1.
    private val cuentaMesa = CuentaMesa(1)

    // Formato monetario para pesos chilenos.
    private val formatoMoneda =
        NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // Controles de la interfaz.
    private lateinit var cantidadPastel: EditText
    private lateinit var cantidadCazuela: EditText
    private lateinit var subtotalPastel: TextView
    private lateinit var subtotalCazuela: TextView
    private lateinit var totalComida: TextView
    private lateinit var montoPropina: TextView
    private lateinit var totalPagar: TextView
    private lateinit var switchPropina: SwitchCompat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ajusta la pantalla a las barras del sistema.
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Configura el formato sin decimales.
        formatoMoneda.minimumFractionDigits = 0
        formatoMoneda.maximumFractionDigits = 0

        // Vincula los controles XML con Kotlin.
        cantidadPastel = findViewById(R.id.cantidadPastel)
        cantidadCazuela = findViewById(R.id.cantidadCazuela)
        subtotalPastel = findViewById(R.id.subtotalPastel)
        subtotalCazuela = findViewById(R.id.subtotalCazuela)
        totalComida = findViewById(R.id.totalComida)
        montoPropina = findViewById(R.id.montoPropina)
        totalPagar = findViewById(R.id.totalPagar)
        switchPropina = findViewById(R.id.switchPropina)

        // Agrega los platos a la cuenta de la mesa.
        cuentaMesa.agregarItem(pedidoPastel)
        cuentaMesa.agregarItem(pedidoCazuela)

        // Actualiza los montos al cambiar las cantidades.
        cantidadPastel.doAfterTextChanged {
            actualizarMontos()
        }

        cantidadCazuela.doAfterTextChanged {
            actualizarMontos()
        }

        // Actualiza los montos al cambiar la propina.
        switchPropina.setOnCheckedChangeListener { _, _ ->
            actualizarMontos()
        }

        // Muestra los valores iniciales.
        actualizarMontos()
    }

    // Actualiza las cantidades y los montos de la pantalla.
    private fun actualizarMontos() {

        pedidoPastel.cantidad =
            cantidadPastel.text.toString().toIntOrNull() ?: 0

        pedidoCazuela.cantidad =
            cantidadCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.aceptaPropina = switchPropina.isChecked

        subtotalPastel.text = formatoMoneda.format(
            pedidoPastel.calcularSubtotal()
        )

        subtotalCazuela.text = formatoMoneda.format(
            pedidoCazuela.calcularSubtotal()
        )

        totalComida.text = formatoMoneda.format(
            cuentaMesa.calcularTotalSinPropina()
        )

        montoPropina.text = formatoMoneda.format(
            cuentaMesa.calcularPropina()
        )

        totalPagar.text = formatoMoneda.format(
            cuentaMesa.calcularTotalConPropina()
        )
    }
}
