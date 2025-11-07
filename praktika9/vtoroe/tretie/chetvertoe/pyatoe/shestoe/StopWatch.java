package praktika9.vtoroe.tretie.chetvertoe.pyatoe.shestoe;

public class StopWatch {
    // Скрытые поля для хранения времени начала и окончания
    private long startTime;
    private long endTime;

    // Безаргументный конструктор, инициализирует startTime текущим временем
    public StopWatch() {
        startTime = System.currentTimeMillis(); // Получаем текущее время в миллисекундах
        endTime = 0; // Инициализация endTime
    }

    // Метод для сброса startTime до текущего времени
    public void start() {
        startTime = System.currentTimeMillis(); // Сбрасываем startTime
    }

    // Метод для записи текущего времени в endTime
    public void stop() {
        endTime = System.currentTimeMillis(); // Устанавливаем endTime
    }

    // Метод для получения прошедшего времени в миллисекундах
    public long getElapsedTime() {
        return endTime - startTime; // Возвращаем разницу между endTime и startTime
    }

    // Геттер для startTime
    public long getStartTime() {
        return startTime;
    }

    // Геттер для endTime
    public long getEndTime() {
        return endTime;
    }
}

