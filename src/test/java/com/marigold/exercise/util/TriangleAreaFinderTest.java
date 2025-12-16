package com.marigold.exercise.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleAreaFinderTest {

    @Test
    void shouldReturnCorrectAreaFor3_4_5Triangle() {
        double area = TriangleAreaFinder.find(3, 4, 5);
        assertThat(area).isEqualTo(6.00);
    }

    @Test
    void shouldReturnCorrectAreaForEquilateralTriangle() {
        double area = TriangleAreaFinder.find(6, 6, 6);
        assertThat(area).isEqualTo(15.59);
    }

    @ParameterizedTest
    @CsvSource({
            "5, 6, 7, 14.70",
            "7, 8, 9, 26.83",
            "10, 12, 15, 59.81"
    })
    void shouldReturnCorrectAreaForVariousTriangles(int firstSide, int secondSide, int thirdSide, double expected) {
        double area = TriangleAreaFinder.find(firstSide, secondSide, thirdSide);
        assertThat(area).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 3",
            "5, 1, 1",
            "10, 2, 7"
    })
    void shouldThrowInvalidTriangleExceptionForInvalidTriangle(int firstSide, int secondSide, int thirdSide) {
        assertThrows(InvalidTriangleException.class, () -> TriangleAreaFinder.find(firstSide, secondSide, thirdSide));
    }

    @ParameterizedTest
    @CsvSource({
            "-3, 4, 5",
            "3, -4, 5",
            "3, 4, -5",
            "0, 4, 5",
            "3, 0, 5",
            "3, 4, 0"
    })
    void shouldThrowInvalidTriangleExceptionForNonPositiveSides(int firstSide, int secondSide, int thirdSide) {
        assertThrows(InvalidTriangleException.class, () -> TriangleAreaFinder.find(firstSide, secondSide, thirdSide));
    }
}
