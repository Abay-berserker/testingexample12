package com.example.testingexample

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var number1: EditText
    private lateinit var number2: EditText
    private lateinit var numberSingle: EditText
    private lateinit var resultText: TextView
    private lateinit var specialResultText: TextView

    private val calculator = Calculator()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupButtonListeners()
    }

    private fun initializeViews() {
        number1 = findViewById(R.id.number1)
        number2 = findViewById(R.id.number2)
        numberSingle = findViewById(R.id.numberSingle)
        resultText = findViewById(R.id.resultText)
        specialResultText = findViewById(R.id.specialResultText)
    }

    private fun setupButtonListeners() {
        // Основные операции
        findViewById<Button>(R.id.buttonAdd).setOnClickListener {
            performOperation("add")
        }

        findViewById<Button>(R.id.buttonSubtract).setOnClickListener {
            performOperation("subtract")
        }

        findViewById<Button>(R.id.buttonMultiply).setOnClickListener {
            performOperation("multiply")
        }

        findViewById<Button>(R.id.buttonDivide).setOnClickListener {
            performOperation("divide")
        }

        // Специальные функции
        findViewById<Button>(R.id.buttonEven).setOnClickListener {
            checkEven()
        }

        findViewById<Button>(R.id.buttonFactorial).setOnClickListener {
            calculateFactorial()
        }
    }

    private fun performOperation(operation: String) {
        try {
            val num1 = number1.text.toString().toIntOrNull() ?: 0
            val num2 = number2.text.toString().toIntOrNull() ?: 0

            val result = when (operation) {
                "add" -> calculator.add(num1, num2)
                "subtract" -> calculator.subtract(num1, num2)
                "multiply" -> calculator.multiply(num1, num2)
                "divide" -> calculator.divide(num1, num2)
                else -> 0
            }

            resultText.text = "Результат: $result"
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
            resultText.text = "Результат: Ошибка"
        }
    }

    private fun checkEven() {
        val number = numberSingle.text.toString().toIntOrNull() ?: 0
        val isEven = calculator.isEven(number)
        specialResultText.text = "Число $number ${if (isEven) "четное" else "нечетное"}"
    }

    private fun calculateFactorial() {
        try {
            val number = numberSingle.text.toString().toIntOrNull() ?: 0
            val factorial = calculator.factorial(number)
            specialResultText.text = "Факториал $number = $factorial"
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
            specialResultText.text = "Ошибка вычисления"
        }
    }
}