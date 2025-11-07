package praktika9.vtoroe.tretie.chetvertoe.pyatoe.shestoe;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Создание экземпляра секундомера
        StopWatch stopwatch = new StopWatch();

        // Запуск секундомера
        stopwatch.start();
        System.out.println("Sекундомер запущен...");

        // Задержка на 5 секунд для демонстрации
        Thread.sleep(5000);

        // Остановка секундомера
        stopwatch.stop();
        System.out.println("Sекундомер остановлен.");

        // Получение и вывод прошедшего времени
        long elapsedTime = stopwatch.getElapsedTime();
        System.out.println("Прошедшее время: " + elapsedTime + " миллисекунд.");
    }
}

