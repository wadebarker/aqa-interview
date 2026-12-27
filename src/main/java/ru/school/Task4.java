package ru.school;

import java.util.ArrayList;
import java.util.List;

public class Task4 {
    /*
    Задача №4. Найти числа больше среднеарифметического
    Условие: дан список целых чисел.
    Необходимо вычислить среднеарифметическое всех элементов и сформировать список чисел,
    которые строго больше среднего значения.
    List<Integer> numbers = List.of(10, 5, 15, 20, 3, 8, 25, 4);
    */

    public static void main(String[] args) throws Exception {
        List<Integer> numbers = List.of(10, 12, 5, 15, 20, 3, 8, 25, 4, 11);

        if (numbers.isEmpty()) {
            throw new Exception("Список не должен быть пустым");
        }

        // Обычное решение

        int numbersSum = 0;

        for (Integer n : numbers) {
            numbersSum += n;
        }

        double average = (double) numbersSum / numbers.size();

        List<Integer> numbersGreaterThanAvg = new ArrayList<>();

        for (Integer n : numbers) {
            if (n > average) {
                numbersGreaterThanAvg.add(n);
            }
        }

        System.out.println(numbersGreaterThanAvg);

        // Stream API

        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElseThrow(() -> new Exception("Список не должен быть пустым"));

        List<Integer> numbersGreaterThanAvgByStreamApi = numbers.stream()
                .filter(n -> n > avg)
                .toList();

        System.out.println(numbersGreaterThanAvgByStreamApi);
    }
}
