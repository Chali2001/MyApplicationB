package com.example.myapplicationb

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.Button



class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val textResultatEstado = findViewById<TextView>(R.id.textResultatEstado)
        val textResultatValor = findViewById<TextView>(R.id.textResultatValor)
        val textResultatDescripcio = findViewById<TextView>(R.id.textResultatDescripcio)
        val btnRecalculate = findViewById<Button>(R.id.btnRecalculate)

        val Resultado = intent.getFloatExtra("BMI", 0.0f)
        textResultatValor.text = String.format("%.2f", Resultado)

        when {
            Resultado < 18.5 -> {
                textResultatEstado.text = "UNDERWEIGHT"
                textResultatEstado.setTextColor(resources.getColor(R.color.orange, theme))
                textResultatDescripcio.text = "You are underweight"
            }
            Resultado in 18.5..24.9 -> {
                textResultatEstado.text = "NORMAL"
                textResultatEstado.setTextColor(resources.getColor(R.color.green, theme))
                textResultatDescripcio.text = "You are normal"
            }
            Resultado in 25.0..29.9 -> {
                textResultatEstado.text = "OVERWEIGHT"
                textResultatEstado.setTextColor(resources.getColor(R.color.orange, theme))
                textResultatDescripcio.text = "You are overweight"
            }
            else -> {
                textResultatEstado.text = "OBESITY"
                textResultatEstado.setTextColor(resources.getColor(R.color.red, theme))
                textResultatDescripcio.text = "You are obese"
            }
        }


        btnRecalculate.setOnClickListener {
            finish()
        }
    }
}