package com.example.whackamole

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var gridLayout: GridLayout
    private lateinit var scoreText: TextView
    private lateinit var timerText: TextView
    private lateinit var restartButton: Button
    private lateinit var difficultySpinner: Spinner

    private var score = 0
    private var activeButtonIndex = -1
    private var gameTimer: CountDownTimer? = null
    private var moleSpeed: Long = 1000 // default (Medium)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridLayout = findViewById(R.id.gridLayout)
        scoreText = findViewById(R.id.scoreText)
        timerText = findViewById(R.id.timerText)
        restartButton = findViewById(R.id.restartButton)
        difficultySpinner = findViewById(R.id.difficultySpinner)

        restartButton.setOnClickListener {
            startGame()
        }

        difficultySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long
            ) {
                moleSpeed = when (position) {
                    0 -> 1500L // Easy
                    1 -> 1000L // Medium
                    2 -> 500L  // Hard
                    else -> 1000L
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        setupButtons()
    }

    private fun setupButtons() {
        for (i in 0 until gridLayout.childCount) {
            val button = gridLayout.getChildAt(i) as Button
            button.setOnClickListener {
                if (i == activeButtonIndex) {
                    score++
                    scoreText.text = "Score: $score"
                }
            }
        }
    }

    private fun startGame() {
        score = 0
        scoreText.text = "Score: 0"
        timerText.text = "Time: 30"
        gameTimer?.cancel()

        gameTimer = object : CountDownTimer(30000, moleSpeed) {
            override fun onTick(millisUntilFinished: Long) {
                timerText.text = "Time: ${millisUntilFinished / 1000}"

                // Reset all buttons
                for (i in 0 until gridLayout.childCount) {
                    val button = gridLayout.getChildAt(i) as Button
                    button.text = "❌"
                }

                // Show mole at random button
                activeButtonIndex = Random.nextInt(gridLayout.childCount)
                (gridLayout.getChildAt(activeButtonIndex) as Button).text = "🐹"
            }

            override fun onFinish() {
                timerText.text = "Game Over!"
                activeButtonIndex = -1
            }
        }.start()
    }
}
