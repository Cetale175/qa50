package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void addTest() {
        assertEquals(15, Calculator.add(10, 5));
    }

    @Test
    void subtractTest() {
        assertEquals(8, Calculator.subtract(10, 2));
    }

    @Test
    void multiplyTest() {
        assertEquals(36, Calculator.multiply(6, 6));
    }

    @Test
    void divideTest() {
        assertEquals(2.5, Calculator.divide(5, 2));
    }

    @Test
    void divideByZero() {
        assertThrows(ArithmeticException.class,
                () -> Calculator.divide(10,0));
    }
}