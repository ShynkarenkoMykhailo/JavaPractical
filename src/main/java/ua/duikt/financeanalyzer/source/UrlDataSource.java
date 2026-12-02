package ua.duikt.financeanalyzer.source;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

/** Читає рядки з мережевого ресурсу (http/https). */
@Getter
@RequiredArgsConstructor
public class UrlDataSource implements TransactionDataSource {

    private final String url;

    @Override
    public List<String> readLines() throws IOException {
        URLConnection connection = URI.create(url).toURL().openConnection();
        // деякі сервери відхиляють запити без User-Agent
        connection.setRequestProperty("User-Agent", "Mozilla/5.0");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
            return reader.lines().collect(Collectors.toList());
        }
    }
}
