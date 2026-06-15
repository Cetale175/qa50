public class Main {
    public static void main(String[] args) {
        GeometricFigure circle = new Circle(7.0, "Зеленный", "Белый");
        GeometricFigure rectangle = new Rectangle(6.0, 10.0, "Фиолетовый", "Красный");
        GeometricFigure triangle = new Triangle(3.0, 4.0, 5.0, "Синий", "Черный");

        circle.printCharacteristics();
        rectangle.printCharacteristics();
        triangle.printCharacteristics();
    }
}