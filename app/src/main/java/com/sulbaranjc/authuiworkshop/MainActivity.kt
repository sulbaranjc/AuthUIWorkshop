package com.sulbaranjc.authuiworkshop

import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import androidx.appcompat.app.AppCompatActivity
import com.sulbaranjc.authuiworkshop.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Aplicar colores multicolor a "Google"
        applyGoogleColors()
    }

    private fun applyGoogleColors() {
        val text = "Google"
        val colors = intArrayOf(
            Color.parseColor("#4285F4"), // G - azul
            Color.parseColor("#EA4335"), // o - rojo
            Color.parseColor("#FBBC05"), // o - amarillo
            Color.parseColor("#4285F4"), // g - azul
            Color.parseColor("#34A853"), // l - verde
            Color.parseColor("#EA4335")  // e - rojo
        )

        val spannable = SpannableString(text)
        for (i in text.indices) {
            spannable.setSpan(
                ForegroundColorSpan(colors[i]),
                i,
                i + 1,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }

        binding.btnGoogle.text = spannable
    }
}
