package com.marigold.exercise.util;

public class StringUtil {

    private StringUtil() {
    }

    public static boolean isNullOrEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
