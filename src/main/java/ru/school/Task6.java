package ru.school;

import java.util.ArrayList;
import java.util.List;

public class Task6 {
    /*
    Задача №6. Отфильтровать строки по заданному условию
    Условие: дан список имён пользователей.
    Необходимо найти имена, которые начинаются с буквы A и содержат больше трёх символов.

    List<String> names = List.of(
            "Alex", "John", "Anna", "Bob",
            "Andrew", "Mike", "Al", "Alice"
    );
    */

    public static void main(String[] args) {
        List<String> names = List.of(
                "Alex", "John", "Anna", "Bob",
                "Andrew", "Mike", "Al", "Alice"
        );

        List<String> namesByFilter = new ArrayList<>();

        for (String name : names) {
            if (name.startsWith("A") && name.length() > 3) {
                namesByFilter.add(name);
            }
        }

        System.out.println(namesByFilter);

        // Stream API

        List<String> namesByFilterByStreamAPI = names.stream()
                .filter(n -> n.startsWith("A"))
                .filter(n -> n.length() > 3)
                .toList();

        System.out.println(namesByFilterByStreamAPI);
    }
}
