package com.example.anais_palacios

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.anais_palacios.modelo.CuentaMesa
import com.example.anais_palacios.modelo.ItemMenu
import com.example.anais_palacios.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val pastelDeChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")
    private val cuentaMesa = CuentaMesa(mesa = 1)

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(
        Locale.Builder().setLanguage("es").setRegion("CL").build()
    ).apply {
        maximumFractionDigits = 0
    }

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvComidaMonto: TextView
    private lateinit var tvPropinaMonto: TextView
    private lateinit var tvTotalMonto: TextView
    private lateinit var swPropina: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvComidaMonto = findViewById(R.id.tvComidaMonto)
        tvPropinaMonto = findViewById(R.id.tvPropinaMonto)
        tvTotalMonto = findViewById(R.id.tvTotalMonto)
        swPropina = findViewById(R.id.swPropina)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                actualizarTotales()
            }
        }

        etCantPastel.addTextChangedListener(textWatcher)
        etCantCazuela.addTextChangedListener(textWatcher)

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarTotales()
        }

        actualizarTotales()
    }

    private fun actualizarTotales() {
        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        val itemPastel = ItemMesa(pastelDeChoclo, cantPastel)
        val itemCazuela = ItemMesa(cazuela, cantCazuela)

        cuentaMesa.limpiarItems()
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)
        cuentaMesa.aceptaPropina = swPropina.isChecked

        tvSubtotalPastel.text = formatoCLP.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoCLP.format(itemCazuela.calcularSubtotal())

        tvComidaMonto.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvPropinaMonto.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalMonto.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}