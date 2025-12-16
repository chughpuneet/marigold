package com.marigold.exercise.linkchecker;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class UrlValidator {

    private static final int CONNECT_TIMEOUT = 5000;
    private static final int READ_TIMEOUT = 5000;
    private static final String HTTP_METHOD_GET = "GET";

    public boolean validate(String urlString) {
        HttpURLConnection connection = null;
        try {
            URL url = new URI(normalize(urlString)).toURL();
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod(HTTP_METHOD_GET);
            connection.setConnectTimeout(CONNECT_TIMEOUT);
            connection.setReadTimeout(READ_TIMEOUT);
            connection.connect();
            return connection.getResponseCode() == HttpURLConnection.HTTP_OK;
        } catch (Exception e) {
            return false;
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private String normalize(String urlString) {
        if (urlString.startsWith("http://") || urlString.startsWith("https://")) {
            return urlString;
        }
        return "https://".concat(urlString);
    }
}
