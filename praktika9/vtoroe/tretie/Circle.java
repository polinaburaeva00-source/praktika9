package praktika9.vtoroe.tretie;


public class Circle {
    private double radius;

    // Конструктор класса Circle, который принимает радиус
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius; // Метод для вычисления площади круга
    }
}


