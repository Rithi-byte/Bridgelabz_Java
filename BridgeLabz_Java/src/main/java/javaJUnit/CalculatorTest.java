package javaJUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
Unit Tests for Calculator
Write JUnit 5 test cases for the Calculator class.
Test addition, subtraction, multiplication and division using assertEquals,
even and odd checks using assertTrue and assertFalse,
and the exception cases of divide and factorial using assertThrows.
Use @BeforeEach to create a fresh Calculator for every test and @DisplayName for readable test names.
*/
@DisplayName("Calculator Tests")
class CalculatorTest {

    private Calculator calculator;

    // runs before every test, so each test gets a new object
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Addition of positive and negative numbers")
    void testAdd() {
        assertEquals(8, calculator.add(5, 3));
        assertEquals(-2, calculator.add(-5, 3));
    }

    @Test
    @DisplayName("Subtraction")
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
        assertEquals(-8, calculator.subtract(-5, 3));
    }

    @Test
    @DisplayName("Multiplication including zero")
    void testMultiply() {
        assertEquals(15, calculator.multiply(5, 3));
        assertEquals(0, calculator.multiply(5, 0));
    }

    @Test
    @DisplayName("Division returns a decimal result")
    void testDivide() {
        // third argument is the delta allowed for double comparison
        assertEquals(2.5, calculator.divide(5, 2), 0.0001);
    }

    @Test
    @DisplayName("Division by zero throws ArithmeticException")
    void testDivideByZero() {
        // assertThrows returns the exception so its message can be checked
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> calculator.divide(5, 0));
        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    @Test
    @DisplayName("Even and odd numbers")
    void testIsEven() {
        assertTrue(calculator.isEven(4));
        assertFalse(calculator.isEven(7));
    }

    @Test
    @DisplayName("Factorial of 0 and 5")
    void testFactorial() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(120, calculator.factorial(5));
    }

    @Test
    @DisplayName("Factorial of a negative number throws IllegalArgumentException")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-3));
    }
}