package ua.duikt.financeanalyzer;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Задача 1.2*: обробка даних — перетворення CSV-рядків у Transaction.
 * Не залежить від того, звідки ці рядки прочитано.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public abstract class TransactionParser {

    private static final String SEPARATOR = ",";

    /** Розбирає всі рядки; заголовок і некоректні рядки пропускаються. */
    public static List<Transaction> parseAll(List<String> lines) {
        List<Transaction> transactions = new ArrayList<>();
        for (String line : lines) {
            parseLine(line).ifPresent(transactions::add);
        }
        return transactions;
    }

    /** Формат рядка: дата,сума,опис */
    public static Optional<Transaction> parseLine(String line) {
        if (line == null) {
            return Optional.empty();
        }
        String clean = line.replace("﻿", "").trim();
        if (clean.isEmpty()) {
            return Optional.empty();
        }
        String[] values = clean.split(SEPARATOR, 3);
        if (values.length < 3) {
            return Optional.empty();
        }
        try {
            double amount = Double.parseDouble(values[1].trim());
            return Optional.of(new Transaction(values[0].trim(), amount, values[2].trim()));
        } catch (NumberFormatException e) {
            // рядок-заголовок або пошкоджений рядок
            return Optional.empty();
        }
    }
}
