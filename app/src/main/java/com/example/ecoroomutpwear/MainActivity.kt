package com.example.ecoroomutpwear

import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity : Activity() {

    private var lucesEncendidas = false
    private var ventilacionEncendida = false
    private var modoAhorro = false
    private var puertaAbierta = false
    private var temperatura = 24

    private lateinit var txtEstado: TextView
    private lateinit var txtInfo: TextView
    private lateinit var txtTemperatura: TextView
    private lateinit var txtConsumo: TextView

    private lateinit var btnLuces: Button
    private lateinit var btnVentilacion: Button
    private lateinit var btnTemperatura: Button
    private lateinit var btnConsumo: Button
    private lateinit var btnAhorro: Button
    private lateinit var btnPuerta: Button
    private lateinit var btnReiniciar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtEstado = findViewById(R.id.txtEstado)
        txtInfo = findViewById(R.id.txtInfo)
        txtTemperatura = findViewById(R.id.txtTemperatura)
        txtConsumo = findViewById(R.id.txtConsumo)

        btnLuces = findViewById(R.id.btnLuces)
        btnVentilacion = findViewById(R.id.btnVentilacion)
        btnTemperatura = findViewById(R.id.btnTemperatura)
        btnConsumo = findViewById(R.id.btnConsumo)
        btnAhorro = findViewById(R.id.btnAhorro)
        btnPuerta = findViewById(R.id.btnPuerta)
        btnReiniciar = findViewById(R.id.btnReiniciar)

        aplicarDiseno()

        btnLuces.setOnClickListener {
            lucesEncendidas = !lucesEncendidas

            txtEstado.text = if (lucesEncendidas) {
                "Luces encendidas"
            } else {
                "Luces apagadas"
            }

            actualizarPantalla()
        }

        btnVentilacion.setOnClickListener {
            ventilacionEncendida = !ventilacionEncendida

            txtEstado.text = if (ventilacionEncendida) {
                "Ventilación activada"
            } else {
                "Ventilación apagada"
            }

            actualizarPantalla()
        }

        btnTemperatura.setOnClickListener {
            temperatura = Random.nextInt(20, 36)

            txtEstado.text = if (temperatura >= 30) {
                "Temperatura alta"
            } else {
                "Temperatura normal"
            }

            actualizarPantalla()
        }

        btnConsumo.setOnClickListener {
            val consumo = calcularConsumo()
            txtEstado.text = "Consumo actual: $consumo W"
            actualizarPantalla()
        }

        btnAhorro.setOnClickListener {
            modoAhorro = !modoAhorro

            if (modoAhorro) {
                lucesEncendidas = false
                ventilacionEncendida = false
                txtEstado.text = "Modo ahorro activo"
            } else {
                txtEstado.text = "Modo ahorro apagado"
            }

            actualizarPantalla()
        }

        btnPuerta.setOnClickListener {
            puertaAbierta = !puertaAbierta

            txtEstado.text = if (puertaAbierta) {
                "Puerta abierta"
            } else {
                "Puerta cerrada"
            }

            actualizarPantalla()
        }

        btnReiniciar.setOnClickListener {
            lucesEncendidas = false
            ventilacionEncendida = false
            modoAhorro = false
            puertaAbierta = false
            temperatura = 24

            txtEstado.text = "Aula reiniciada"
            actualizarPantalla()
        }

        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        val estadoLuces = if (lucesEncendidas) "Encendidas" else "Apagadas"
        val estadoVentilacion = if (ventilacionEncendida) "Activa" else "Apagada"
        val estadoAhorro = if (modoAhorro) "Activo" else "Inactivo"
        val estadoPuerta = if (puertaAbierta) "Abierta" else "Cerrada"
        val consumo = calcularConsumo()

        txtInfo.text =
            "Luces: $estadoLuces\n" +
                    "Ventilación: $estadoVentilacion\n" +
                    "Ahorro: $estadoAhorro\n" +
                    "Puerta: $estadoPuerta"

        txtTemperatura.text = "🌡 $temperatura°C"
        txtConsumo.text = "⚡ $consumo W"

        btnLuces.text = if (lucesEncendidas) "💡 Apagar luces" else "💡 Encender luces"
        btnVentilacion.text = if (ventilacionEncendida) "🌀 Apagar ventilador" else "🌀 Encender ventilador"
        btnAhorro.text = if (modoAhorro) "🍃 Quitar ahorro" else "🍃 Modo ahorro"
        btnPuerta.text = if (puertaAbierta) "🚪 Cerrar puerta" else "🚪 Abrir puerta"

        if (temperatura >= 30) {
            txtEstado.setTextColor(Color.parseColor("#FF5252"))
        } else {
            txtEstado.setTextColor(Color.parseColor("#00E676"))
        }
    }

    private fun calcularConsumo(): Int {
        var consumo = 10

        if (lucesEncendidas) {
            consumo += 35
        }

        if (ventilacionEncendida) {
            consumo += 45
        }

        if (puertaAbierta) {
            consumo += 5
        }

        if (modoAhorro) {
            consumo -= 5
        }

        if (consumo < 0) {
            consumo = 0
        }

        return consumo
    }

    private fun aplicarDiseno() {
        txtEstado.background = fondoRedondeado("#13283A", "#1B3F5C", 20f)
        txtInfo.background = fondoRedondeado("#0F2233", "#13283A", 18f)
        txtTemperatura.background = fondoRedondeado("#0B2638", "#123D59", 16f)
        txtConsumo.background = fondoRedondeado("#2B2107", "#4A3708", 16f)

        btnLuces.background = fondoRedondeado("#00E676", "#00C853", 18f)
        btnVentilacion.background = fondoRedondeado("#40C4FF", "#00A6D6", 18f)
        btnTemperatura.background = fondoRedondeado("#FFD740", "#FFC400", 18f)
        btnConsumo.background = fondoRedondeado("#FFAB40", "#FF9100", 18f)
        btnAhorro.background = fondoRedondeado("#7C4DFF", "#512DA8", 18f)
        btnPuerta.background = fondoRedondeado("#26A69A", "#00897B", 18f)
        btnReiniciar.background = fondoRedondeado("#FF5252", "#D32F2F", 18f)
    }

    private fun fondoRedondeado(colorInicio: String, colorFinal: String, radio: Float): GradientDrawable {
        val fondo = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            intArrayOf(
                Color.parseColor(colorInicio),
                Color.parseColor(colorFinal)
            )
        )

        fondo.cornerRadius = radio
        return fondo
    }
}