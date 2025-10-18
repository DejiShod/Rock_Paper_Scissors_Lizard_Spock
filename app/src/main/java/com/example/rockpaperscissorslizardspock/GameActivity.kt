package com.example.rockpaperscissorslizardspock

import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class GameActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private lateinit var tvWins: TextView
    private lateinit var tvLosses: TextView
    private lateinit var tvTies: TextView

    private var wins = 0
    private var losses = 0
    private var ties = 0

    private val choices = listOf("Rock", "Paper", "Scissors", "Lizard", "Spock")

    private val SCORES_PREFS = "GameScores"
    private val APP_PREFS = "AppPrefs"
    private lateinit var vibrator: Vibrator

    override fun onCreate(savedInstanceState: Bundle?) {

        val appPrefs = getSharedPreferences(APP_PREFS, Context.MODE_PRIVATE)
        val dark = appPrefs.getBoolean("darkMode", false)

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        tvResult = findViewById(R.id.tvResult)
        tvWins = findViewById(R.id.tvWins)
        tvLosses = findViewById(R.id.tvLosses)
        tvTies = findViewById(R.id.tvTies)

        // Load saved scoreboard
        val prefs = getSharedPreferences(SCORES_PREFS, Context.MODE_PRIVATE)
        wins = prefs.getInt("wins", 0)
        losses = prefs.getInt("losses", 0)
        ties = prefs.getInt("ties", 0)
        updateScoreboard()

        // Vibrator
        vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

        // Buttons
        findViewById<Button>(R.id.btnRock).setOnClickListener { playRound("Rock") }
        findViewById<Button>(R.id.btnPaper).setOnClickListener { playRound("Paper") }
        findViewById<Button>(R.id.btnScissors).setOnClickListener { playRound("Scissors") }
        findViewById<Button>(R.id.btnLizard).setOnClickListener { playRound("Lizard") }
        findViewById<Button>(R.id.btnSpock).setOnClickListener { playRound("Spock") }


        findViewById<Button?>(R.id.btnQuit)?.setOnClickListener { finish() }


        findViewById<Button?>(R.id.btnReset)?.setOnClickListener {
            wins = 0; losses = 0; ties = 0
            saveScores()
            updateScoreboard()
            Toast.makeText(this, "Scores reset", Toast.LENGTH_SHORT).show()
        }
    }

    private fun playRound(playerChoice: String) {

        val appPrefs = getSharedPreferences(APP_PREFS, Context.MODE_PRIVATE)
        val difficulty = appPrefs.getString("difficulty", "Medium")

        val computerChoice = when (difficulty) {
            "Easy" -> getLosingChoice(playerChoice)     // computer gives player an advantage
            "Hard" -> getWinningChoice(playerChoice)    // computer tries to beat player
            else -> choices[Random.nextInt(choices.size)] // Medium = random
        }

        val result = determineWinner(playerChoice, computerChoice)
        tvResult.text = "You chose $playerChoice\nComputer chose $computerChoice\n\n$result"

        when (result) {
            "You Win!" -> {
                wins++
                playSoundIfEnabled("win_sound")
                vibrateIfAvailable(120)
            }
            "You Lose!" -> {
                losses++
                playSoundIfEnabled("lose_sound")
                vibrateIfAvailable(350)
            }
            "It's a Tie!" -> {
                ties++
                playSoundIfEnabled("tie_sound")
                vibrateIfAvailable(80)
            }
        }

        saveScores()
        updateScoreboard()
    }

    private fun determineWinner(player: String, computer: String): String {
        if (player == computer) return "It's a Tie!"

        return when (player) {
            "Rock" -> if (computer == "Scissors" || computer == "Lizard") "You Win!" else "You Lose!"
            "Paper" -> if (computer == "Rock" || computer == "Spock") "You Win!" else "You Lose!"
            "Scissors" -> if (computer == "Paper" || computer == "Lizard") "You Win!" else "You Lose!"
            "Lizard" -> if (computer == "Spock" || computer == "Paper") "You Win!" else "You Lose!"
            "Spock" -> if (computer == "Scissors" || computer == "Rock") "You Win!" else "You Lose!"
            else -> "It's a Tie!"
        }
    }

    private fun getWinningChoice(player: String): String {

        return when (player) {
            "Rock" -> "Paper"
            "Paper" -> "Scissors"
            "Scissors" -> "Rock"
            "Lizard" -> "Rock"
            "Spock" -> "Lizard"
            else -> choices.random()
        }
    }

    private fun getLosingChoice(player: String): String {

        return when (player) {
            "Rock" -> "Scissors"
            "Paper" -> "Rock"
            "Scissors" -> "Paper"
            "Lizard" -> "Spock"
            "Spock" -> "Scissors"
            else -> choices.random()
        }
    }

    private fun updateScoreboard() {
        tvWins.text = "Wins: $wins"
        tvLosses.text = "Losses: $losses"
        tvTies.text = "Ties: $ties"
    }

    private fun saveScores() {
        val prefs = getSharedPreferences(SCORES_PREFS, Context.MODE_PRIVATE)
        prefs.edit().putInt("wins", wins).putInt("losses", losses).putInt("ties", ties).apply()
    }

    private fun playSoundIfEnabled(resourceName: String) {
        val appPrefs = getSharedPreferences(APP_PREFS, Context.MODE_PRIVATE)
        val soundEnabled = appPrefs.getBoolean("soundEnabled", true)
        if (!soundEnabled) return

        val resId = resources.getIdentifier(resourceName, "raw", packageName)
        if (resId == 0) return

        try {
            val mp = MediaPlayer.create(this, resId)
            mp?.setOnCompletionListener { it.release() }
            mp?.start()
        } catch (e: Exception) {

            e.printStackTrace()
        }
    }

    private fun vibrateIfAvailable(durationMs: Long) {
        try {
            if (vibrator.hasVibrator()) {
                val effect = VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
                vibrator.vibrate(effect)
            }
        } catch (e: Exception) {

        }
    }
}
