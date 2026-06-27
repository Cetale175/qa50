package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class NumberComparatorTest {

    @Test
    public void equalTest() {
        assertTrue(NumberComparator.isEqual(5,5));
    }

    @Test
    public void greaterTest() {
        assertTrue(NumberComparator.isGreater(10,5));
    }

    @Test
    public void lessTest() {
        assertTrue(NumberComparator.isLess(5,10));
    }
}