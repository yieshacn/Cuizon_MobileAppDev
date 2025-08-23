package com.rgbcreator

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import android.text.InputFilter
import androidx.core.graphics.toColorInt

class MainActivity : AppCompatActivity() {

    private lateinit var etRed: TextInputEditText
    private lateinit var etGreen: TextInputEditText
    private lateinit var etBlue: TextInputEditText

    private lateinit var tilRed: TextInputLayout
    private lateinit var tilGreen: TextInputLayout
    private lateinit var tilBlue: TextInputLayout

    private lateinit var btnCreate: MaterialButton
    private lateinit var colorPanel: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Views
        etRed = findViewById(R.id.etRed)
        etGreen = findViewById(R.id.etGreen)
        etBlue = findViewById(R.id.etBlue)

        tilRed = findViewById(R.id.tilRed)
        tilGreen = findViewById(R.id.tilGreen)
        tilBlue = findViewById(R.id.tilBlue)

        btnCreate = findViewById(R.id.btnCreate)
        colorPanel = findViewById(R.id.colorPanel)

        // Restrict to 2 HEX chars, auto-uppercase
        val hexOnly = HexInputFilter()
        val len2 = InputFilter.LengthFilter(2)
        etRed.filters = arrayOf(len2, hexOnly)
        etGreen.filters = arrayOf(len2, hexOnly)
        etBlue.filters = arrayOf(len2, hexOnly)

        btnCreate.setOnClickListener { makeColor() }
    }

    private fun makeColor() {
        val r = etRed.text?.toString()?.trim().orEmpty()
        val g = etGreen.text?.toString()?.trim().orEmpty()
        val b = etBlue.text?.toString()?.trim().orEmpty()

        // Simple validation: exactly two HEX characters per channel
        val errMsg = "Use 2 hex chars (0-9, A-F)"
        tilRed.error = if (r.length != 2) errMsg else null
        tilGreen.error = if (g.length != 2) errMsg else null
        tilBlue.error = if (b.length != 2) errMsg else null

        if (tilRed.error != null || tilGreen.error != null || tilBlue.error != null) return

        val hex = "#$r$g$b"
        try {
            val color = hex.toColorInt()
            colorPanel.setBackgroundColor(color)
            // keep the label text as shown in the mock
            Toast.makeText(this, "Color $hex applied", Toast.LENGTH_SHORT).show()
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, "Invalid color: $hex", Toast.LENGTH_SHORT).show()
        }
    }
}