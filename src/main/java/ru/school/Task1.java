package ru.school;

import java.util.ArrayList;
import java.util.List;

public class Task1 {
    /*
    Задача №1. Найти все чётные числа
    Условие: дан список целых чисел. Необходимо создать новый список,
    содержащий только чётные числа.

    Исходные данные:
    List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    */

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Обычный способ
        List<Integer> evenNumbers = new ArrayList<>();

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                evenNumbers.add(number);
            }
        }

        System.out.println(evenNumbers);

        // Через Stream API
        List<Integer> evenNumbersByStreamApi = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println(evenNumbersByStreamApi);
    }
}
