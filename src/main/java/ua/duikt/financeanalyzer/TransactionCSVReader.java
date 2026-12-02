package ua.duikt.financeanalyzer;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import ua.duikt.financeanalyzer.source.FileDataSource;
import ua.duikt.financeanalyzer.source.TransactionDataSource;
import ua.duikt.financeanalyzer.source.UrlDataSource;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Читання транзакцій з CSV.
 * Абстрактний клас зі статичними методами: стану не має,
 * тому створювати його екземпляри не потрібно.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class TransactionCSVReader {

    /** Читає CSV за посиланням (http/https) або з локального файлу. */
    public static List<Transaction> readTransactions(String filePath) {
        return readTransactions(createSource(filePath));
    }

    /** Читає з будь-якого джерела даних (задача 1.2*). */
    public static List<Transaction> readTransactions(TransactionDataSource source) {
        try {
            return TransactionParser.parseAll(source.readLines());
        } catch (IOException e) {
            System.err.println("Не вдалося прочитати дані: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    static TransactionDataSource createSource(String filePath) {
        if (filePath.startsWith("http://") || filePath.startsWith("https://")) {
            return new UrlDataSource(filePath);
        }
        return new FileDataSource(Path.of(filePath));
    }
}
