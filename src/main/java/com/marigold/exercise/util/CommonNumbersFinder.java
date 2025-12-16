package com.marigold.exercise.util;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class CommonNumbersFinder {

    private CommonNumbersFinder() {
    }

    public static List<Integer> findMostCommon(List<Integer> numbers) {
        if (isNullOrEmpty(numbers)) {
            throw new IllegalArgumentException("The list is null or empty");
        }

        Map<Integer, Long> numbersByFrequency = toNumbersByFrequency(numbers);

        return findNumbersWithFrequency(numbersByFrequency, Collections.max(numbersByFrequency.values()));
    }

    private static List<Integer> findNumbersWithFrequency(Map<Integer, Long> numbersByFrequency, Long frequency) {
        return numbersByFrequency
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().equals(frequency))
                .map(Map.Entry::getKey)
                .toList();
    }

    private static Map<Integer, Long> toNumbersByFrequency(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.groupingBy(number -> number, Collectors.counting()));
    }

    private static boolean isNullOrEmpty(List<Integer> numbers) {
        return numbers == null || numbers.isEmpty();
    }
}
