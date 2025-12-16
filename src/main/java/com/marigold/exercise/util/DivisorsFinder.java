package com.marigold.exercise.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DivisorsFinder {

    private DivisorsFinder() {
    }

    public static List<Integer> find(Integer number) {
        if (!isValidAndPositive(number)) {
            throw new IllegalArgumentException("Number must be non-null and positive");
        }

        List<Integer> divisors = new ArrayList<>();

        for (int candidate = 1; candidate * candidate <= number; candidate++) {
            if (number % candidate == 0) {
                addDivisorPair(number, candidate, divisors);
            }
        }

        Collections.sort(divisors);
        return divisors;
    }

    private static void addDivisorPair(int number, int divisor, List<Integer> divisors) {
        divisors.add(divisor);

        int pairFactor = number / divisor;
        if (pairFactor != divisor) {
            divisors.add(pairFactor);
        }
    }

    private static boolean isValidAndPositive(Integer number) {
        return number != null && number > 0;
    }
}
