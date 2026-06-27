package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {

    @Test
    void factorialFive() {
        assertEquals(24, Factorial.factorial(4));
    }

    @Test
    void factorialZero() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    void negativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.factorial(-5));
    }
}