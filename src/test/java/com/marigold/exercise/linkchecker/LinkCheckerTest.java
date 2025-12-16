package com.marigold.exercise.linkchecker;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LinkCheckerTest {

    @Mock
    private UrlExtractor extractor;
    @Mock
    private UrlValidator validator;
    private LinkChecker checker;

    @BeforeEach
    void setUp() {
        checker = new LinkChecker(extractor, validator);
    }

    @AfterEach
    void tearDown() {
        checker.shutdown();
    }

    @Test
    void shouldReturnTrueForValidUrls() {
        String html = "<a href='https://a.com'></a>";

        when(extractor.extract(html)).thenReturn(Set.of("https://a.com"));
        when(validator.validate("https://a.com")).thenReturn(true);

        Map<String, Boolean> result = checker.checkDocumentLinks(html);

        assertThat(result).containsEntry("https://a.com", true);
    }

    @Test
    void shouldReturnFalseForInvalidUrls() {
        String html = "<a href='http://bad.com'></a>";

        when(extractor.extract(html)).thenReturn(Set.of("http://bad.com"));
        when(validator.validate("http://bad.com")).thenReturn(false);

        Map<String, Boolean> result = checker.checkDocumentLinks(html);

        assertThat(result).containsEntry("http://bad.com", false);
    }

    @Test
    void shouldReturnMixedResults() {
        String html = "dummy";

        when(extractor.extract(html)).thenReturn(Set.of(
                "https://good.com",
                "http://bad.com"
        ));
        when(validator.validate("https://good.com")).thenReturn(true);
        when(validator.validate("http://bad.com")).thenReturn(false);

        Map<String, Boolean> result = checker.checkDocumentLinks(html);

        assertThat(result).containsEntry("https://good.com", true);
        assertThat(result).containsEntry("http://bad.com", false);
    }

    @Test
    void shouldReturnEmptyMapWhenExtractorReturnsNoUrls() {
        String html = "<p>No links</p>";

        when(extractor.extract(html)).thenReturn(Set.of());

        Map<String, Boolean> result = checker.checkDocumentLinks(html);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldThrowExceptionForEmptyHtml() {
        assertThrows(IllegalArgumentException.class, () -> checker.checkDocumentLinks("")
        );
    }

    @Test
    void shouldThrowExceptionForNullHtml() {
        assertThrows(IllegalArgumentException.class, () -> checker.checkDocumentLinks(null)
        );
    }

    @Test
    void shouldExtractUniqueUrls() {
        String html = "dummy";

        when(extractor.extract(html)).thenReturn(Set.of(
                "https://a.com",
                "https://b.com"
        ));

        when(validator.validate(anyString())).thenReturn(true);

        Map<String, Boolean> result = checker.checkDocumentLinks(html);

        assertThat(result.keySet()).containsExactlyInAnyOrder("https://a.com", "https://b.com");
    }

    @Test
    void shouldShutdownExecutorGracefully() {
        String html = "dummy";

        when(extractor.extract(html)).thenReturn(Set.of(
                "https://a.com",
                "https://b.com"
        ));

        checker.shutdown();

        assertThrows(RejectedExecutionException.class, () -> checker.checkDocumentLinks(html));

    }

    @Test
    void shouldCallValidatorForNewUrlsNotInCache() {
        String html1 = "<a href='https://first.com'></a>";
        String html2 = "<a href='https://second.com'></a>";

        when(extractor.extract(html1)).thenReturn(Set.of("https://first.com"));
        when(extractor.extract(html2)).thenReturn(Set.of("https://second.com"));

        when(validator.validate("https://first.com")).thenReturn(true);
        when(validator.validate("https://second.com")).thenReturn(true);

        checker.checkDocumentLinks(html1);
        checker.checkDocumentLinks(html2);

        verify(validator, times(1)).validate("https://first.com");
        verify(validator, times(1)).validate("https://second.com");
    }

    @Test
    void shouldCacheValidatedUrls() {
        String html = "<a href='https://cached.com'></a>";

        when(extractor.extract(html)).thenReturn(Set.of("https://cached.com"));
        when(validator.validate("https://cached.com")).thenReturn(true);

        Map<String, Boolean> firstCall = checker.checkDocumentLinks(html);
        assertThat(firstCall).containsEntry("https://cached.com", true);
        verify(validator, times(1)).validate("https://cached.com");

        Map<String, Boolean> secondCall = checker.checkDocumentLinks(html);
        assertThat(secondCall).containsEntry("https://cached.com", true);
        verify(validator, times(1)).validate("https://cached.com"); // no new invocation, fetched from cache
    }

    @Test
    void shouldCacheMultipleUrlsIndependently() {
        String html = "<a href='https://a.com'></a><a href='https://b.com'></a>";

        when(extractor.extract(html)).thenReturn(Set.of("https://a.com", "https://b.com"));
        when(validator.validate("https://a.com")).thenReturn(true);
        when(validator.validate("https://b.com")).thenReturn(false);

        Map<String, Boolean> firstCall = checker.checkDocumentLinks(html);
        assertThat(firstCall)
                .containsEntry("https://a.com", true)
                .containsEntry("https://b.com", false);
        verify(validator, times(1)).validate("https://a.com");
        verify(validator, times(1)).validate("https://b.com");

        Map<String, Boolean> secondCall = checker.checkDocumentLinks(html);
        assertThat(secondCall).containsEntry("https://a.com", true)
                .containsEntry("https://b.com", false);
        verify(validator, times(1)).validate("https://a.com"); // still 1
        verify(validator, times(1)).validate("https://b.com"); // still 1
    }
}
