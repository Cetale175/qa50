package Geometry;

interface GeometricFigure extends Fillable, Borderable {

    double getArea();

    default double getPerimeter() {
        return 0;
    }
    default void printCharacteristics() {
        System.out.println( getClass().getSimpleName());
        System.out.println("Периметр: " + String.format("%.2f", getPerimeter()));
        System.out.println("Площадь: " + String.format("%.2f", getArea()));
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println();
    }
}