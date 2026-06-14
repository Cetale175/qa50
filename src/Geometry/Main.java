package Geometry;

public class Main {
    public static void main(String[] args) {
        GeometricFigure circle = new Circle(6.0, "Зеленый", "Белый");
        GeometricFigure rectangle = new Rectangle(3.0, 8.0, "Фиолетовый", "Красный");
        GeometricFigure triangle = new Triangle(3.0, 4.0, 5.0, "Синий", "Черный");

        circle.printCharacteristics();
        rectangle.printCharacteristics();
        triangle.printCharacteristics();
    }
}