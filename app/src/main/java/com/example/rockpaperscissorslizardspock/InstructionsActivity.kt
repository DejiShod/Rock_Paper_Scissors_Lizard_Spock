package com.example.rockpaperscissorslizardspock

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InstructionsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_instructions)

        val tvInstructions = findViewById<TextView>(R.id.tvInstructions)
        val btnBackToMain = findViewById<Button>(R.id.btnBackToMainFromInstructions)

        tvInstructions.text = """
            HOW TO PLAY:
            
            • Choose one of the five options: Rock, Paper, Scissors, Lizard, or Spock.
            • The computer randomly selects its choice.
            • The winner is decided by the following rules:

              ▪ Scissors cuts Paper  
              ▪ Paper covers Rock  
              ▪ Rock crushes Lizard  
              ▪ Lizard poisons Spock  
              ▪ Spock smashes Scissors  
              ▪ Scissors decapitates Lizard  
              ▪ Lizard eats Paper  
              ▪ Paper disproves Spock  
              ▪ Spock vaporizes Rock  
              ▪ Rock crushes Scissors

            SCORING:
            • You earn 1 point for every win.
            • The computer earns 1 point for every loss.
            • Ties give no points.
        """.trimIndent()

        btnBackToMain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
        }
    }
}
