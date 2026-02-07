package com.example.calculator // <--- SỬA TÊN PACKAGE CỦA BẠN VÀO ĐÂY

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvDisplay: TextView
    private var firstNum = 0.0
    private var currentNum = ""
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvDisplay = findViewById(R.id.tvDisplay)
    }

    fun onDigitClick(view: View) {
        val btn = view as Button
        if (btn.text == "." && currentNum.contains(".")) return
        currentNum += btn.text
        tvDisplay.text = currentNum
    }

    fun onOperatorClick(view: View) {
        val btn = view as Button
        if (currentNum.isNotEmpty()) {
            firstNum = currentNum.toDouble()
            operator = btn.text.toString()
            currentNum = ""
        }
    }

    fun onEqualClick(view: View) {
        if (currentNum.isNotEmpty() && operator.isNotEmpty()) {
            val secondNum = currentNum.toDouble()
            var res = 0.0
            when (operator) {
                "+" -> res = firstNum + secondNum
                "-" -> res = firstNum - secondNum
                "×" -> res = firstNum * secondNum
                "÷" -> if (secondNum != 0.0) res = firstNum / secondNum
            }
            tvDisplay.text = if (res % 1 == 0.0) res.toInt().toString() else res.toString()
            currentNum = ""
            operator = ""
        }
    }

    fun onClearClick(view: View) {
        tvDisplay.text = "0"
        currentNum = ""
        firstNum = 0.0
        operator = ""
    }
}