package com.example.rockpaperscissorslizardspock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val tvAbout = findViewById<TextView>(R.id.tvAbout)
        val btnBackToMain = findViewById<Button>(R.id.btnBackToMainFromAbout)

        tvAbout.text = """
            ABOUT THIS APP:
            
            Rock, Paper, Scissors, Lizard, Spock
            Version 1.0

            Developed by:
            Deji Shodunke
            © 2025 All Rights Reserved

            This app is a fun twist on the classic Rock Paper
            Scissors game, advised by Professor 
            Adam Bumgardner and inspired by 
            *The Big Bang Theory*! It uses Android Studio and
            Kotlin,and demonstrates Intents, SharedPreferences, 
            and Activity navigation.
        """.trimIndent()

        btnBackToMain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
        }
    }
}
