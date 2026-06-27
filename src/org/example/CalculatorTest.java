package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorTest {

    @Test
    public void addTest() {
        assertEquals(Calculator.add(3,4),7);
    }

    @Test
    public void subtractTest() {
        assertEquals(Calculator.subtract(5,3),2);
    }

    @Test
    public void multiplyTest() {
        assertEquals(Calculator.multiply(4,5),20);
    }

    @Test
    public void divideTest() {
        assertEquals(Calculator.divide(10,2),5.0);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void divideByZero() {
        Calculator.divide(10,0);
    }
}