package ru.school;

import java.util.List;

public class Task2 {
    /*
    Задача №2. Найти сумму всех чисел
    Условие: дан список целых чисел. Необходимо посчитать сумму всех элементов.
    List<Integer> numbers = List.of(10, 20, 30, 40, 50);
    */
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        // Обычный способ
        int numbersSum = 0;

        for (Integer n : numbers) {
            numbersSum += n;
        }

        System.out.println(numbersSum);

        // Stream API
        int numbersSumByStreamAPI = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(numbersSumByStreamAPI);
    }
}
