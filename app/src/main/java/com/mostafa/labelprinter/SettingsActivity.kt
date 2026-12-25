package com.mostafa.labelprinter

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs = getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE)

        val etDpi = findViewById<EditText>(R.id.etDpi)
        val etWidth = findViewById<EditText>(R.id.etWidth)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etGap = findViewById<EditText>(R.id.etGap)
        val cbRotate = findViewById<CheckBox>(R.id.cbRotate)
        val cbLightBitOne = findViewById<CheckBox>(R.id.cbLightBitOne)
        cbLightBitOne.isChecked = prefs.getBoolean(MainActivity.PREF_LIGHT_BIT_ONE, true)

        etDpi.setText(prefs.getInt(MainActivity.PREF_DPI, MainActivity.DEFAULT_DPI).toString())
        etWidth.setText(prefs.getInt(MainActivity.PREF_WIDTH_MM, MainActivity.DEFAULT_WIDTH_MM).toString())
        etHeight.setText(prefs.getInt(MainActivity.PREF_HEIGHT_MM, MainActivity.DEFAULT_HEIGHT_MM).toString())
        etGap.setText(prefs.getInt(MainActivity.PREF_GAP_MM, MainActivity.DEFAULT_GAP_MM).toString())
        cbRotate.isChecked = prefs.getBoolean(MainActivity.PREF_ROTATE, MainActivity.DEFAULT_ROTATE)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val dpi = etDpi.text.toString().toIntOrNull()
            val width = etWidth.text.toString().toIntOrNull()
            val height = etHeight.text.toString().toIntOrNull()
            val gap = etGap.text.toString().toIntOrNull()

            if (dpi == null || width == null || height == null || gap == null) {
                Toast.makeText(this, "همه‌ی مقادیر باید عدد باشن", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!TsplEncoder.validSettings(dpi, width, height, gap)) {
                Toast.makeText(this, "DPI: ۱۰۰ تا ۶۰۰، عرض: ۱۰ تا ۱۵۰، ارتفاع: ۱۰ تا ۲۰۰، گپ: ۰ تا ۳۰ میلی‌متر؛ اندازه پیکسلی حداکثر ۸ میلیون.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putInt(MainActivity.PREF_DPI, dpi)
                .putInt(MainActivity.PREF_WIDTH_MM, width)
                .putInt(MainActivity.PREF_HEIGHT_MM, height)
                .putInt(MainActivity.PREF_GAP_MM, gap)
                .putBoolean(MainActivity.PREF_ROTATE, cbRotate.isChecked)
                .putBoolean(MainActivity.PREF_LIGHT_BIT_ONE, cbLightBitOne.isChecked)
                .apply()

            Toast.makeText(this, "ذخیره شد ✓", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
