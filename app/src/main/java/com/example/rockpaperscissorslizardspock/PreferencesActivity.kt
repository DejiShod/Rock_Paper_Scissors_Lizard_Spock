package com.example.rockpaperscissorslizardspock

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat

class PreferencesActivity : AppCompatActivity() {

    private lateinit var sharedPrefs: SharedPreferences
    private lateinit var switchDarkMode: SwitchCompat
    private lateinit var switchSound: SwitchCompat
    private lateinit var spinnerDifficulty: Spinner
    private lateinit var btnResetScores: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferences)

        sharedPrefs = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)

        switchDarkMode = findViewById(R.id.switchDarkMode)
        switchSound = findViewById(R.id.switchSound)
        spinnerDifficulty = findViewById(R.id.spinnerDifficulty)
        btnResetScores = findViewById(R.id.btnResetScores)
        btnBack = findViewById(R.id.btnBack)

        val darkModeEnabled = sharedPrefs.getBoolean("darkMode", false)
        val soundEnabled = sharedPrefs.getBoolean("soundEnabled", true)
        val difficulty = sharedPrefs.getString("difficulty", "Medium")

        switchDarkMode.isChecked = darkModeEnabled
        switchSound.isChecked = soundEnabled

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.difficulty_levels,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerDifficulty.adapter = adapter
        spinnerDifficulty.setSelection(adapter.getPosition(difficulty))

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("darkMode", isChecked).apply()
            if (isChecked)
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            else
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        switchSound.setOnCheckedChangeListener { _, isChecked ->
            sharedPrefs.edit().putBoolean("soundEnabled", isChecked).apply()
            Toast.makeText(this, if (isChecked) "Sound Enabled" else "Sound Disabled", Toast.LENGTH_SHORT).show()
        }

        spinnerDifficulty.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View, position: Int, id: Long) {
                val level = parent.getItemAtPosition(position).toString()
                sharedPrefs.edit().putString("difficulty", level).apply()
                Toast.makeText(applicationContext, "Difficulty set to $level", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        btnResetScores.setOnClickListener {
            val gamePrefs = getSharedPreferences("GameScores", Context.MODE_PRIVATE)
            gamePrefs.edit().clear().apply()
            Toast.makeText(this, "Scores Reset", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener { finish() }
    }
}
