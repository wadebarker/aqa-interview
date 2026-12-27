package ru.school;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Task5 {
    /*
    Задача №5. Отсортировать список чисел
    Условие: дан список чисел. Необходимо отсортировать его по возрастанию и убыванию,
    не изменяя исходную коллекцию.
    List<Integer> numbers = List.of(15, 3, 42, 8, 23, 16, 4);
    */

    public static void main(String[] args) {
        // Обычное решение
        List<Integer> numbers = List.of(15, 3, 42, 8, 23, 16, 4);

        List<Integer> ascNumbers = new ArrayList<>(numbers);
        Collections.sort(ascNumbers);
        System.out.println(ascNumbers);

        List<Integer> descNumbers = new ArrayList<>(numbers);
        descNumbers.sort(Comparator.reverseOrder());
        System.out.println(descNumbers);

        // Stream API

        List<Integer> ascNumbersByStreamAPI = numbers.stream()
                .sorted()
                .toList();

        System.out.println(ascNumbersByStreamAPI);

        List<Integer> descNumbersByStreamAPI = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(descNumbersByStreamAPI);
    }
}
