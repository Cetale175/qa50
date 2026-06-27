package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TriangleTest {

    @Test
    void areaTest() {
        assertEquals(50, Triangle.area(20, 5));
    }

    @Test
    void invalidTriangle() {
        assertThrows(IllegalArgumentException.class,
                () -> Triangle.area(-1,5));
    }
}