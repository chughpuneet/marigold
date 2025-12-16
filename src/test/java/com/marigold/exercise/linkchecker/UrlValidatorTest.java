package com.marigold.exercise.linkchecker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UrlValidatorTest {

    private UrlValidator validator;

    @BeforeEach
    void setUp() {
        validator = new UrlValidator();
    }

    @Test
    void shouldReturnTrueForValidUrl() {
        boolean result = validator.validate("https://www.google.com");
        assertThat(result).isTrue();
    }

    @Test
    void shouldReturnFalseForNonExistingUrl() {
        boolean result = validator.validate("http://nonexistingdomain12345.com");
        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseForMalformedUrl() {
        boolean result = validator.validate("ht!tp://invalid-url");
        assertThat(result).isFalse();
    }

    @Test
    void shouldIgnoreMissingProtocol() {
        boolean result = validator.validate("www.google.com");
        assertThat(result).isTrue();
    }
}
