package praktika9.vtoroe.tretie.chetvertoe.pyatoe.shestoe.dopolnitelno;

import java.util.Random;

public class SelectionSortTimer {
    public static void main(String[] args) {
        // Создаем массив случайных чисел
        int[] array = new int[100000];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1000000); // Заполняем массив случайными числами
        }

        // Создаем экземпляр секундомера
        StopWatch stopwatch = new StopWatch();

        // Запускаем секундомер
        stopwatch.start();
        System.out.println("Сортировка методом выбора...");

        // Выполняем сортировку выбором
        selectionSort(array);

        // Останавливаем секундомер
        stopwatch.stop();
        System.out.println("Сортировка завершена.");

        // Получаем и выводим прошедшее время
        long elapsedTime = stopwatch.getElapsedTime();
        System.out.println("Прошедшее время (мс): " + elapsedTime);
    }

    public static void selectionSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            // Обмен значениями
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }
}

