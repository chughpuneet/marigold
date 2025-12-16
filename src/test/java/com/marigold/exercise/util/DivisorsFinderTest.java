package com.marigold.exercise.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class DivisorsFinderTest {

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -5, Integer.MIN_VALUE})
    public void shouldThrowErrorForNonPositiveNumbers(int number) {
        assertThatThrownBy(() -> DivisorsFinder.find(number))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Number must be non-null and positive");
    }

    @Test
    public void shouldThrowErrorForNullInput() {
        assertThatThrownBy(() -> DivisorsFinder.find(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Number must be non-null and positive");
    }

    @Test
    public void shouldReturnOneAsDivisorForOne() {
        List<Integer> divisors = DivisorsFinder.find(1);

        assertThat(divisors)
                .hasSize(1)
                .contains(1);
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 5, 7, 11, 13, 17, 19})
    public void shouldReturnOneAndNumberItselfForPrimeNumbers(int number) {
        List<Integer> divisors = DivisorsFinder.find(number);

        assertThat(divisors)
                .hasSize(2)
                .containsExactly(1, number);

    }

    @Test
    public void shouldReturnValidDivisorsForEvenNumber() {
        List<Integer> divisors = DivisorsFinder.find(16);
        assertThat(divisors)
                .hasSize(5)
                .containsExactly(1, 2, 4, 8, 16);
    }

    @Test
    public void shouldReturnValidDivisorsForOddNumber() {
        List<Integer> divisors = DivisorsFinder.find(21);
        assertThat(divisors)
                .hasSize(4)
                .containsExactly(1, 3, 7, 21);
    }
}
