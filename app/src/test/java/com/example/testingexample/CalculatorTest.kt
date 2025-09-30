package com.example.testingexample

import org.junit.Test
import org.junit.Assert.*

class CalculatorTest {

    @Test
    fun testAddition() {
        val calculator = Calculator()
        assertEquals(5, calculator.add(2, 3))
    }

    @Test
    fun testSubtraction() {
        val calculator = Calculator()
        assertEquals(1, calculator.subtract(3, 2))
    }

    @Test
    fun testMultiplication() {
        val calculator = Calculator()
        assertEquals(6, calculator.multiply(2, 3))
    }

    @Test
    fun testDivision() {
        val calculator = Calculator()
        assertEquals(2, calculator.divide(6, 3))
    }

    @Test
    fun testIsEven() {
        val calculator = Calculator()
        assertTrue(calculator.isEven(4))
        assertFalse(calculator.isEven(3))
    }
}