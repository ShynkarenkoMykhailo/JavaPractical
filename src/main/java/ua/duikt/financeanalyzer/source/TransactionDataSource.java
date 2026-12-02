package ua.duikt.financeanalyzer.source;

import java.io.IOException;
import java.util.List;

/**
 * Задача 1.2*: джерело даних, відокремлене від обробки.
 * Реалізація лише повертає рядки (з файлу, URL, пам'яті тощо),
 * а перетворенням рядків у Transaction займається TransactionParser.
 */
public interface TransactionDataSource {

    List<String> readLines() throws IOException;
}
