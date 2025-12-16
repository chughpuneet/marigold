package com.marigold.exercise.linkchecker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class UrlExtractorTest {

    private UrlExtractor urlExtractor;

    @BeforeEach
    void setUp() {
        urlExtractor = new UrlExtractor();
    }

    @Test
    void shouldReturnEmptyIfHtmlIsEmpty() {
        Set<String> urls = urlExtractor.extract("");
        assertThat(urls).isEmpty();
    }

    @Test
    void shouldReturnEmptySetIfNoLinksPresent() {
        String html = "<html><body><p>No links here</p></body></html>";
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).isEmpty();
    }

    @Test
    void shouldExtractSingleAnchorLink() {
        String html = "<html><body><a href='https://example.com'>Example</a></body></html>";
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).containsExactly("https://example.com");
    }

    @Test
    void shouldIgnoreDuplicateLinks() {
        String html = "<html><body><a href='https://example.com'>Example</a><a href='https://example.com'>Example</a></body></html>";
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).containsExactly("https://example.com");
    }

    @Test
    void shouldExtractMultipleAnchorLinks() {
        String html = """
                <html>
                  <body>
                    <a href='https://example1.com'>Link1</a>
                    <a href='https://example2.com'>Link2</a>
                  </body>
                </html>
                """;
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).containsExactlyInAnyOrder("https://example1.com", "https://example2.com");
    }

    @Test
    void shouldExtractLinkTag() {
        String html = "<html><head><link href='https://styles.css' rel='stylesheet'></head></html>";
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).containsExactly("https://styles.css");
    }

    @Test
    void shouldExtractAnchorAndLinkTagsTogether() {
        String html = """
                <html>
                  <head>
                    <link href='https://styles.css' rel='stylesheet'>
                  </head>
                  <body>
                    <a href='https://example.com'>Example</a>
                  </body>
                </html>
                """;
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).containsExactlyInAnyOrder("https://example.com", "https://styles.css");
    }

    @Test
    void shouldIgnoreEmptyHrefAttributes() {
        String html = "<html><body><a href=''>Empty</a><link href=''></link></body></html>";
        Set<String> urls = urlExtractor.extract(html);
        assertThat(urls).isEmpty();
    }
}
