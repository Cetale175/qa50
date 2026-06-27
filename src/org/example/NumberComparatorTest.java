package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberComparatorTest {

    @Test
    void equalTest() {
        assertTrue(NumberComparator.isEqual(5,5));
    }

    @Test
    void greaterTest() {
        assertTrue(NumberComparator.isGreater(10,5));
    }

    @Test
    void lessTest() {
        assertTrue(NumberComparator.isLess(5,10));
    }
}