package praktika9.vtoroe.tretie.chetvertoe.pyatoe;

public class Main {
    public static void main(String[] args) {
        // Создание массива объектов Circle.
        Circle[] circles = new Circle[5];

        // Инициализация массива с различными радиусами.
        circles[0] = new Circle(2.0);
        circles[1] = new Circle(3.0);
        circles[2] = new Circle(1.5);
        circles[3] = new Circle(4.0);
        circles[4] = new Circle(2.5);

        // Переменная для хранения круга с максимальной площадью
        Circle largestCircle = circles[0]; // Предположим, что первый круг - самый большой

        // Поиск круга с самой большой площадью
        for (Circle circle : circles) {
            if (circle.getArea() > largestCircle.getArea()) {
                largestCircle = circle;
            }
        }

        // Вывод информации о круге с самой большой площадью
        System.out.println("Circle with the largest area has a radius: " + largestCircle.getArea());
        System.out.println("Its area is: " + largestCircle.getArea());
    }
}

