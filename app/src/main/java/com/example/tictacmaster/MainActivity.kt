package com.example.tictacmaster

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private lateinit var resetBtn: Button

    private lateinit var buttons: Array<Button>

    private var currentPlayer = "X"
    private var gameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        resetBtn = findViewById(R.id.resetBtn)

        buttons = arrayOf(
            findViewById(R.id.btn0),
            findViewById(R.id.btn1),
            findViewById(R.id.btn2),
            findViewById(R.id.btn3),
            findViewById(R.id.btn4),
            findViewById(R.id.btn5),
            findViewById(R.id.btn6),
            findViewById(R.id.btn7),
            findViewById(R.id.btn8)
        )

        for (button in buttons) {

            button.setOnClickListener {

                if (button.text.isNotEmpty() || !gameActive) {
                    return@setOnClickListener
                }

                button.text = currentPlayer

                if (checkWinner()) {

                    statusText.text = "Player $currentPlayer Wins!"



                    gameActive = false

                } else if (isBoardFull()) {

                    statusText.text = "It's a Draw!"

                    gameActive = false

                } else {

                    currentPlayer =
                        if (currentPlayer == "X") "O" else "X"

                    statusText.text = "Player $currentPlayer Turn"
                }
            }
        }

        resetBtn.setOnClickListener {
            resetGame()
        }
    }

    private fun checkWinner(): Boolean {

        val winPositions = arrayOf(

            intArrayOf(0,1,2),
            intArrayOf(3,4,5),
            intArrayOf(6,7,8),

            intArrayOf(0,3,6),
            intArrayOf(1,4,7),
            intArrayOf(2,5,8),

            intArrayOf(0,4,8),
            intArrayOf(2,4,6)
        )

        for (position in winPositions) {

            val a = buttons[position[0]].text.toString()
            val b = buttons[position[1]].text.toString()
            val c = buttons[position[2]].text.toString()

            if (a.isNotEmpty() && a == b && b == c) {
                return true
            }
        }

        return false
    }

    private fun isBoardFull(): Boolean {

        for (button in buttons) {

            if (button.text.isEmpty()) {
                return false
            }
        }

        return true
    }

    private fun resetGame() {

        for (button in buttons) {
            button.text = ""
        }

        currentPlayer = "X"
        gameActive = true

        statusText.text = "Player X Turn"
    }
}