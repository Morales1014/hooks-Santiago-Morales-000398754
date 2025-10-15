package com.ejemplo.hooks

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random
import com.ejemplo.hooks.R

class MainActivity : AppCompatActivity() {

    private var randomNumber: Int = 0
    private lateinit var varTextView: TextView
    private val RANDOM_NUMBER_KEY = "random_number_key"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        varTextView = findViewById(R.id.numberTextView)
        val generateButton: Button = findViewById(R.id.generateButton)

        if (savedInstanceState != null) {
            randomNumber = savedInstanceState.getInt(RANDOM_NUMBER_KEY, 0)
        } else {
            randomNumber = Random.nextInt(100)
        }

        updateUI()

        generateButton.setOnClickListener {
            randomNumber = Random.nextInt(100)
            updateUI()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(RANDOM_NUMBER_KEY, randomNumber)
        super.onSaveInstanceState(outState)
    }

    private fun updateUI() {
        varTextView.text = "Número Aleatorio: $randomNumber"
    }
}