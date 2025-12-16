package com.marigold.exercise.util;

public class TriangleAreaFinder {
    private TriangleAreaFinder() {
    }

    public static double find(Integer firstSide, Integer secondSide, Integer thirdSide) {
        if (isInvalidSide(firstSide) || isInvalidSide(secondSide) || isInvalidSide(thirdSide)) {
            throw new InvalidTriangleException("Side length must be non-null & positive");
        }

        if (isInvalidTriangle(firstSide, secondSide, thirdSide)) {
            throw new InvalidTriangleException("Invalid triangle dimensions");
        }

        double semiPerimeter = (firstSide + secondSide + thirdSide) / 2.0;

        double area = Math.sqrt(semiPerimeter * (semiPerimeter - firstSide) * (semiPerimeter - secondSide) * (semiPerimeter - thirdSide));

        // Round to 2 decimal places
        return Math.round(area * 100.0) / 100.0;
    }

    private static boolean isInvalidTriangle(Integer firstSide, Integer secondSide, Integer thirdSide) {
        return firstSide + secondSide <= thirdSide ||
                secondSide + thirdSide <= firstSide ||
                thirdSide + firstSide <= secondSide;
    }

    private static boolean isInvalidSide(Integer side) {
        return side == null || side < 1;
    }
}
