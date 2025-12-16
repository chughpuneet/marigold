package com.marigold.exercise.linkchecker;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.util.Set;
import java.util.stream.Collectors;

public class UrlExtractor {

    private static final String HREF_SELECTOR = "[href]";
    private static final String HREF_ATTRIBUTE = "href";

    public Set<String> extract(String html) {
        Document doc = Jsoup.parse(html);

        return doc.select(UrlExtractor.HREF_SELECTOR)
                .stream()
                .map(element -> element.attr(HREF_ATTRIBUTE))
                .filter(href -> !href.isEmpty())
                .collect(Collectors.toSet());
    }
}
