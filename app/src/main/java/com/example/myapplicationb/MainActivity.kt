package com.example.myapplicationb

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

        lateinit var barra: SeekBar
        lateinit var textoAltura: TextView
        lateinit var textoPeso: TextView
        lateinit var textoEdat: TextView
        lateinit var btnMenosPeso: Button
        lateinit var btnMasPeso: Button
        lateinit var btnMasEdat: Button
        lateinit var btnMenosEdat: Button

        lateinit var btnCalculate: Button
        var nuevaAltura: Int = 73;
        var nuevoPeso: Int = 170;
        private var selectedGender: String? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cvMale = findViewById<androidx.cardview.widget.CardView>(R.id.cvMale)
        val cvFemale = findViewById<androidx.cardview.widget.CardView>(R.id.cvFemale)
        val llFemale = findViewById<LinearLayout>(R.id.llFemale)
        val llMale = findViewById<LinearLayout>(R.id.llMale)


        cvMale.setOnClickListener {
            selectedGender = "male"
            llFemale.setBackgroundColor(resources.getColor(R.color.card, theme))
            llMale.setBackgroundColor(resources.getColor(R.color.purple, theme))
        }

        cvFemale.setOnClickListener {
            selectedGender = "female"
            llFemale.setBackgroundColor(resources.getColor(R.color.purple, theme))
            llMale.setBackgroundColor(resources.getColor(R.color.card, theme))

        }
        fun getSelectedGender(): String? {
            return selectedGender
        }


        barra = findViewById(R.id.barra)
        textoAltura = findViewById(R.id.altura)
        textoPeso = findViewById(R.id.textoPeso)
        textoEdat = findViewById(R.id.textoEdat)
        btnMenosPeso = findViewById(R.id.btnMenosPeso)
        btnMasPeso = findViewById(R.id.btnMasPeso)
        btnMasEdat = findViewById(R.id.btnMasEdat)
        btnMenosEdat = findViewById(R.id.btnMenosEdat)
        btnCalculate = findViewById(R.id.btnCalculate)

        barra.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textoAltura.text = "$progress inches"
                nuevaAltura = progress
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {

            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {

            }
        })



        btnMasPeso.setOnClickListener {
            val pesoActual = textoPeso.text.toString().toInt()
            nuevoPeso = pesoActual + 1
            textoPeso.text = nuevoPeso.toString()
        }
        btnMenosPeso.setOnClickListener {
            val pesoActual = textoPeso.text.toString().toInt()
            nuevoPeso = pesoActual - 1
            textoPeso.text = nuevoPeso.toString()
        }
        btnMasEdat.setOnClickListener {
            val edatActual = textoEdat.text.toString().toInt()
            val nuevaEdat = edatActual + 1
            textoEdat.text = nuevaEdat.toString()
        }
        btnMenosEdat.setOnClickListener {
            val edatActual = textoEdat.text.toString().toInt()
            val nuevaEdat = edatActual - 1
            textoEdat.text = nuevaEdat.toString()
        }

        btnCalculate.setOnClickListener {
            val bmi = calculaBMI()
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("BMI", bmi)
            startActivity(intent)
        }
    }

        fun calculaBMI(): Float {
            val peso = nuevoPeso
            val altura = nuevaAltura
            return peso * 703f / (altura * altura)
        }
    }
