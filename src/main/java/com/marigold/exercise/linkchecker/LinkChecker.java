package com.marigold.exercise.linkchecker;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class LinkChecker {

    private final UrlExtractor urlExtractor;
    private final UrlValidator urlValidator;
    private final ExecutorService executor;
    private final Cache<String, Boolean> cache;


    private static final int THREAD_POOL_SIZE = 10;
    private static final int CACHE_SIZE = 50;

    public LinkChecker(UrlExtractor urlExtractor, UrlValidator urlValidator) {
        this.urlExtractor = urlExtractor;
        this.urlValidator = urlValidator;
        executor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        this.cache = CacheBuilder.newBuilder()
                .maximumSize(CACHE_SIZE)
                .build();
    }

    public Map<String, Boolean> checkDocumentLinks(String html) {
        if (null == html || html.isEmpty()) {
            throw new IllegalArgumentException("html is null or empty");
        }

        Set<String> urls = urlExtractor.extract(html);

        if (urls.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, Future<Boolean>> futures = submitUrlValidations(urls);

        return collectUrlValidationResults(futures);
    }

    public void shutdown() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private Map<String, Future<Boolean>> submitUrlValidations(Set<String> urls) {
        Map<String, Future<Boolean>> urlValidationFutures = new HashMap<>();
        for (String url : urls) {
            urlValidationFutures.put(url, executor.submit(() -> validateUrl(url)));
        }
        return urlValidationFutures;
    }

    private boolean validateUrl(String url) {
        try {
            return cache.get(url, () -> urlValidator.validate(url));
        } catch (ExecutionException e) {
            return false;
        }
    }

    private Map<String, Boolean> collectUrlValidationResults(Map<String, Future<Boolean>> urlValidationFutures) {
        Map<String, Boolean> result = new HashMap<>();
        for (Map.Entry<String, Future<Boolean>> urlValidationEntry : urlValidationFutures.entrySet()) {
            try {
                result.put(urlValidationEntry.getKey(), urlValidationEntry.getValue().get());
            } catch (InterruptedException | ExecutionException e) {
                result.put(urlValidationEntry.getKey(), false);
            }
        }
        return result;
    }
}
