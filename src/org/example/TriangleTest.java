package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class TriangleTest {

    @Test
    public void areaTest() {
        assertEquals(Triangle.area(10,5),25.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void invalidTriangle() {
        Triangle.area(-1,5);
    }
}