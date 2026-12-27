package ru.school;

import java.util.*;

public class Task7 {
    /*
    Задача №7. Нормализовать список строк
    Условие: дан список строк.
    Необходимо удалить лишние пробелы, привести строки к нижнему регистру,
    исключить пустые значения и удалить дубликаты с сохранением порядка.
    List<String> technologies = List.of(
            " Java ",
            "PYTHON",
            "JavaScript",
            "java",
            " Python ",
            "",
            "   ",
            "SQL"
    );
    */

    public static void main(String[] args) {
        List<String> technologies = List.of(
                " Java ",
                "PYTHON",
                "JavaScript",
                "java",
                " Python ",
                "",
                "   ",
                "SQL"
        );

        // Обычное решение

        Set<String> normalizedList = new LinkedHashSet<>();

        for (String technology : technologies) {
            String normalizedTechnology = technology.trim().toLowerCase();

            if (!normalizedTechnology.isEmpty()) {
                normalizedList.add(normalizedTechnology);
            }
        }

        List<String> normalizedTechnologies = new ArrayList<>(normalizedList);
        System.out.println(normalizedTechnologies);

        // Stream API
        List<String> normalizedTechnologiesByStreamAPI = technologies.stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(t -> !t.isEmpty())
                .distinct()
                .toList();

        System.out.println(normalizedTechnologiesByStreamAPI);
    }
}
