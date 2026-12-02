package ua.duikt.financeanalyzer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ua.duikt.financeanalyzer.source.FileDataSource;
import ua.duikt.financeanalyzer.source.UrlDataSource;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

class TransactionCSVReaderTest {

    private static Path testCsv() throws URISyntaxException {
        return Path.of(TransactionCSVReaderTest.class.getResource("/test_transactions.csv").toURI());
    }

    @Test
    void testReadTransactionsFromCsvFile() throws URISyntaxException {
        List<Transaction> transactions = TransactionCSVReader.readTransactions(testCsv().toString());

        Assertions.assertEquals(6, transactions.size(), "Заголовок не повинен потрапляти в дані");
        Assertions.assertEquals(new Transaction("05-12-2023", -1200.0, "Комунальні послуги"), transactions.get(0));
        Assertions.assertEquals(25000.0, transactions.get(1).getAmount());
        Assertions.assertEquals("Кава", transactions.get(4).getDescription());
    }

    @Test
    void testReadTransactionsFromDataSource() throws URISyntaxException {
        List<Transaction> transactions = TransactionCSVReader.readTransactions(new FileDataSource(testCsv()));

        Assertions.assertEquals(6, transactions.size());
        Assertions.assertEquals(17659.51, TransactionAnalyzer.calculateTotalBalance(transactions), 1e-6);
    }

    @Test
    void testMissingFileReturnsEmptyList() {
        List<Transaction> transactions = TransactionCSVReader.readTransactions("no_such_file.csv");

        Assertions.assertTrue(transactions.isEmpty());
    }

    @Test
    void testSourceIsChosenByPath() {
        Assertions.assertInstanceOf(UrlDataSource.class,
                TransactionCSVReader.createSource("https://informer.com.ua/dut/java/pr2.csv"));
        Assertions.assertInstanceOf(FileDataSource.class,
                TransactionCSVReader.createSource("data/pr2.csv"));
    }

    @Test
    void testParserSkipsInvalidLines() {
        List<Transaction> transactions = TransactionParser.parseAll(Arrays.asList(
                "date,amount,description",
                "",
                "01-01-2024,abc,Помилка",
                "01-01-2024,-10.5,Кава, з собою"));

        Assertions.assertEquals(1, transactions.size());
        Assertions.assertEquals("Кава, з собою", transactions.get(0).getDescription());
    }
}
