package org.example;

public class Triangle {

    public static double area(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException();
        }

        return base * height / 2;
    }
}