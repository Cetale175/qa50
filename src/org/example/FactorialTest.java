package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FactorialTest {

    @Test
    public void factorialFive() {
        assertEquals(Factorial.factorial(5),120);
    }

    @Test
    public void factorialZero() {
        assertEquals(Factorial.factorial(0),1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void negativeNumber() {
        Factorial.factorial(-5);
    }
}