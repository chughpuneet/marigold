package com.marigold.exercise.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringUtilTest {

    @Test
    public void shouldReturnTrueForEmptyString() {
        assertTrue(StringUtil.isNullOrEmpty(""));
    }

    @Test
    public void shouldReturnFalseForWhitespaceOnly() {
        assertFalse(StringUtil.isNullOrEmpty(" "));
    }

    @Test
    public void shouldReturnTrueForNull() {
        assertTrue(StringUtil.isNullOrEmpty(null));
    }

    @Test
    public void shouldReturnFalseForNonNullString() {
        assertFalse(StringUtil.isNullOrEmpty("ABS"));
    }

    @Test
    public void shouldReturnFalseForNullAsStringValue() {
        assertFalse(StringUtil.isNullOrEmpty("null"));
    }

    @Test
    public void shouldReturnFalseForSingleCharacter() {
        assertFalse(StringUtil.isNullOrEmpty("a"));
    }
}
