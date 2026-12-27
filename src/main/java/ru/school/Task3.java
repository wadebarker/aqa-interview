package ru.school;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Task3 {
    /*
    Задача №3. Найти максимальное число
    Условие: дан список целых чисел. Необходимо найти максимальный элемент
    без сортировки коллекции.
    List<Integer> numbers = List.of(15, 3, 42, 8, 23, 16, 4);
    */

    public static void main(String[] args) throws Exception {
        // Обычное решение
        List<Integer> numbers = List.of(15, 3, 42, 8, 23, 16, 4);

        if (numbers.isEmpty()) {
            throw new Exception("Список не должен быть пустым");
        }

        int maxNumber = numbers.get(0);

        for (Integer n : numbers) {
            if (n > maxNumber) {
                maxNumber = n;
            }
        }

        System.out.println(maxNumber);

        //
        int maxNumberByJCF = Collections.max(numbers);
        System.out.println(maxNumberByJCF);

        // Stream API

        int maxNumberByStreamAPI = numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElseThrow(() -> new Exception("Список не должен быть пустым"));

        System.out.println(maxNumberByStreamAPI);
    }
}
