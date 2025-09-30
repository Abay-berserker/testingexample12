package com.example.testingexample

class Calculator {

    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun subtract(a: Int, b: Int): Int {
        return a - b
    }

    fun multiply(a: Int, b: Int): Int {
        return a * b
    }

    fun divide(a: Int, b: Int): Int {
        if (b == 0) {
            throw IllegalArgumentException("Нельзя делить на ноль")
        }
        return a / b
    }

    fun isEven(number: Int): Boolean {
        return number % 2 == 0
    }

    fun factorial(n: Int): Int {
        if (n < 0) {
            throw IllegalArgumentException("Факториал не определен для отрицательных чисел")
        }
        return if (n == 0 || n == 1) 1 else n * factorial(n - 1)
    }
}