package com.marigold.exercise.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CommonNumbersFinderTest {

    @Test
    void shouldThrowExceptionForNullList() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> CommonNumbersFinder.findMostCommon(null)
        );
        assertThat(exception.getMessage()).isEqualTo("The list is null or empty");
    }

    @Test
    void shouldThrowExceptionForEmptyList() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> CommonNumbersFinder.findMostCommon(List.of())
        );
        assertThat(exception.getMessage()).isEqualTo("The list is null or empty");
    }

    @Test
    void shouldReturnSingleMostCommonNumber() {
        List<Integer> input = List.of(1, 2, 3, 4, 1, 5, 6);
        List<Integer> result = CommonNumbersFinder.findMostCommon(input);

        assertThat(result).containsExactly(1);
    }

    @Test
    void shouldReturnMultipleMostCommonNumbers() {
        List<Integer> input = List.of(5, 4, 3, 2, 4, 5, 1, 6, 1, 2, 5, 4);
        List<Integer> result = CommonNumbersFinder.findMostCommon(input);

        assertThat(result).containsExactlyInAnyOrder(5, 4);
    }

    @Test
    void shouldReturnAllNumbersWhenAllAppearOnce() {
        List<Integer> input = List.of(1, 2, 3, 4, 5, 6, 7);
        List<Integer> result = CommonNumbersFinder.findMostCommon(input);

        assertThat(result).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6, 7);
    }

    @Test
    void shouldHandleNegativeNumbers() {
        List<Integer> input = List.of(-1, -2, -1, -3, -2, -1);
        List<Integer> result = CommonNumbersFinder.findMostCommon(input);

        assertThat(result).containsExactly(-1);
    }

    @Test
    void shouldHandleSingleElementList() {
        List<Integer> input = List.of(42);
        List<Integer> result = CommonNumbersFinder.findMostCommon(input);

        assertThat(result).containsExactly(42);
    }
}
